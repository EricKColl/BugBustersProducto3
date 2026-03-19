package bugbusters.modelo;

import java.time.LocalDateTime;

public class Pedido {

    private int idPedido;
    private Cliente cliente;
    private Articulo articulo;
    private int cantidad;
    private LocalDateTime fechaHora;
    private String estado;

    public Pedido() {
    }

    public Pedido(int idPedido, Cliente cliente, Articulo articulo, int cantidad, LocalDateTime fechaHora) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.fechaHora = fechaHora;
        this.estado = "PENDIENTE";
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double calcularTotal() {
        return (articulo.getPrecioVenta() * cantidad) + cliente.calcularEnvio(articulo.getGastosEnvio());
    }

    public boolean puedeCancelar() {
        return !estaEnviado();
    }

    public boolean estaEnviado() {
        return "ENVIADO".equalsIgnoreCase(estado);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", cliente=" + cliente.getEmail() +
                ", articulo=" + articulo.getCodigo() +
                ", cantidad=" + cantidad +
                ", estado=" + estado +
                ", fechaHora=" + fechaHora +
                '}';
    }
}