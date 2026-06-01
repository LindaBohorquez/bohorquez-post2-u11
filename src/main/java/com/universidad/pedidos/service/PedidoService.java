package com.universidad.pedidos.service;

import com.universidad.pedidos.domain.CodigoDescuento;
import com.universidad.pedidos.domain.DatosCliente;
import com.universidad.pedidos.domain.LineaPedido;
import com.universidad.pedidos.domain.MetodoPago;
import com.universidad.pedidos.domain.Pedido;
import com.universidad.pedidos.domain.Producto;
import com.universidad.pedidos.repository.PedidoRepository;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final NotificacionService notificacionService;

    public PedidoService(PedidoRepository repo, NotificacionService notificacionService) {
        this.repo = repo;
        this.notificacionService = notificacionService;
    }

    public String procesarPedido(Long clienteId, DatosCliente cliente, List<LineaPedido> lineas,
            MetodoPago metodoPago, boolean esUrgente, CodigoDescuento descuento) {
        validarClienteId(clienteId);
        double total = calcularTotal(lineas);
        double totalConAjustes = aplicarAjustes(total, metodoPago, esUrgente, descuento);
        notificacionService.notificarPedido(cliente, esUrgente);
        return persistirPedido(clienteId, cliente, totalConAjustes);
    }

    public LineaPedido crearLinea(Long productoId, Integer cantidad) {
        Producto producto = obtenerProducto(productoId);
        return new LineaPedido(producto.getId(), producto.getNombre(), producto.getPrecio(), cantidad);
    }

    private void validarClienteId(Long clienteId) {
        if (clienteId == null) {
            throw new IllegalArgumentException("Cliente requerido");
        }
    }

    private double calcularTotal(List<LineaPedido> lineas) {
        validarLineas(lineas);
        return lineas.stream()
                .mapToDouble(LineaPedido::subtotal)
                .sum();
    }

    private void validarLineas(List<LineaPedido> lineas) {
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener lineas");
        }
    }

    private double aplicarAjustes(double total, MetodoPago metodoPago,
            boolean esUrgente, CodigoDescuento descuento) {
        double totalConPago = Objects.requireNonNull(metodoPago, "Metodo de pago requerido")
                .aplicarAjuste(total);
        double totalConUrgencia = esUrgente ? totalConPago + 10000 : totalConPago;
        return Objects.requireNonNullElse(descuento, CodigoDescuento.sinDescuento())
                .aplicar(totalConUrgencia);
    }

    private String persistirPedido(Long clienteId, DatosCliente cliente, double total) {
        Pedido pedido = new Pedido(clienteId, cliente.getNombre(), total);
        return "OK_" + repo.save(pedido).getId();
    }

    private Producto obtenerProducto(Long productoId) {
        Producto producto = repo.findProductoById(productoId);
        if (producto == null) {
            throw new IllegalArgumentException("Producto no encontrado");
        }
        return producto;
    }
}
