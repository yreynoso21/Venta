import java.time.LocalDateTime;

public class Venta {
    Producto producto;
    int cantidadVendida;
    LocalDateTime fechaHora;
    double total;

    public Venta(Producto producto, int cantidadVendida) {
        this.producto = producto;
        this.cantidadVendida = cantidadVendida;
        this.fechaHora = LocalDateTime.now();
        this.total = cantidadVendida * producto.precio;
    }
}
