import java.io.Serializable;

/**
 * Clase que representa un Juguete. 
 * Implementa Serializable para poder guardarse en archivos.
 */
public class Juguete implements Serializable {
    private int id;
    private String nombre;
    private String marca;
    private double precio;
    private int stock;
    private String categoria;

    public Juguete(int id, String nombre, String marca, double precio, int stock, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getMarca() { return marca; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return String.format("ID: %d | %-15s | %-10s | %.2f€ | Stock: %d | %s", 
                id, nombre, marca, precio, stock, categoria);
    }
}   