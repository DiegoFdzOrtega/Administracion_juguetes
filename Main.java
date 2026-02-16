import java.util.Scanner;

public class Main {
    private static GestionJuguetes sistema = new GestionJuguetes();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            System.out.println("\n========================================");
            System.out.println("   ADMIN-TOYS v1.0 - PANEL DE CONTROL   ");
            System.out.println("========================================");
            System.out.println("1. Listar Inventario");
            System.out.println("2. Registrar Nuevo Juguete");
            System.out.println("3. Eliminar Juguete por ID");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        listar();
                        break;
                    case 2:
                        crear();
                        break;
                    case 3:
                        borrar();
                        break;
                    case 4:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("Error: Introduce un numero valido.");
            }
        } while (opcion != 4);
    }

    private static void listar() {
        java.util.List<Juguete> lista = sistema.obtenerTodos();
        if (lista.isEmpty()) {
            System.out.println("\nEl inventario esta vacio.");
        } else {
            System.out.println("\n--- INVENTARIO ACTUAL ---");
            for (Juguete j : lista) {
                System.out.println(j);
            }
        }
    }

    private static void crear() {
        try {
            System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre: "); String nom = sc.nextLine();
            System.out.print("Marca: "); String marca = sc.nextLine();
            System.out.print("Precio: "); double precio = Double.parseDouble(sc.nextLine());
            System.out.print("Stock: "); int stock = Integer.parseInt(sc.nextLine());
            System.out.print("Categoria: "); String cat = sc.nextLine();

            sistema.agregarJuguete(new Juguete(id, nom, marca, precio, stock, cat));
            System.out.println("Juguete guardado correctamente.");
        } catch (Exception e) {
            System.out.println("Datos incorrectos. No se pudo guardar.");
        }
    }

    private static void borrar() {
        try {
            System.out.print("ID del juguete a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());
            if (sistema.eliminarJuguete(id)) {
                System.out.println("Juguete eliminado.");
            } else {
                System.out.println("ID no encontrado.");
            }
        } catch (Exception e) {
            System.out.println("Error en el ID.");
        }
    }
}