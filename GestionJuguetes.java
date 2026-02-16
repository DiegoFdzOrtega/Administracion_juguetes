import java.util.ArrayList;
import java.util.List;

public class GestionJuguetes {
    private List<Juguete> inventario;

    public GestionJuguetes() {
        this.inventario = new ArrayList<>();
        // Añadimos algunos de prueba para que el panel no esté vacío
        inventario.add(new Juguete(1, "Lego Star Wars", "LEGO", 49.99, 15, "Construcción"));
        inventario.add(new Juguete(2, "Barbie Malibú", "Mattel", 25.50, 8, "Muñecas"));
    }

    public void agregarJuguete(Juguete j) {
        inventario.add(j);
    }

    public List<Juguete> obtenerTodos() {
        return inventario;
    }

    public boolean eliminarJuguete(int id) {
        return inventario.removeIf(j -> j.getId() == id);
    }
}