import java.util.List;

/**
 * Clase de prueba para verificar el funcionamiento de la logica.
 * El nombre de la clase coincide exactamente con el archivo.
 */
public class GestionJuguetesTest {

    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBAS UNITARIAS ---");
        testAgregarYContar();
        testEliminarJuguete();
        System.out.println("--- PRUEBAS FINALIZADAS ---");
    }

    public static void testAgregarYContar() {
        GestionJuguetes g = new GestionJuguetes();
        int inicial = g.obtenerTodos().size();
        
        // Creamos un juguete de prueba con ID 999
        g.agregarJuguete(new Juguete(999, "Test", "Marca", 10.0, 5, "Cat"));
        
        if (g.obtenerTodos().size() == inicial + 1) {
            System.out.println("OK: Test Agregar PASADO");
        } else {
            System.out.println("ERROR: Test Agregar FALLADO");
        }
    }

    public static void testEliminarJuguete() {
        GestionJuguetes g = new GestionJuguetes();
        // Intentamos borrar el juguete de prueba que creamos arriba
        boolean borrado = g.eliminarJuguete(999);
        
        if (borrado) {
            System.out.println("OK: Test Eliminar PASADO");
        } else {
            System.out.println("ERROR: Test Eliminar FALLADO (ID no encontrado)");
        }
    }
}