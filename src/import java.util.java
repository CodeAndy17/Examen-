import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GestorEnvios gestor = new GestorEnvios();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========= SISTEMA DE ENVÍOS =========");
            System.out.println("1. Agregar envío");
            System.out.println("2. Retirar envío");
            System.out.println("3. Listar envíos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.print("Nombre del cliente: ");
                    String cliente = sc.nextLine();

                    System.out.print("Código del envío: ");
                    String codigo = sc.nextLine();

                    System.out.print("Peso (kg): ");
                    double peso = sc.nextDouble();

                    System.out.print("Distancia (km): ");
                    double distancia = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Tipo de envío: 1) Terrestre 2) Aéreo 3) Marítimo");
                    int tipo = sc.nextInt();

                    Envio envio = switch (tipo) {
                        case 1 -> new EnvioTerrestre(cliente, codigo, peso, distancia);
                        case 2 -> new EnvioAereo(cliente, codigo, peso, distancia);
                        case 3 -> new EnvioMaritimo(cliente, codigo, peso, distancia);
                        default -> null;
                    };

                    if (envio != null) {
                        gestor.agregarEnvio(envio);
                        System.out.println("→ Envío agregado correctamente.");
                    } else {
                        System.out.println("Tipo inválido.");
                    }
                }

                case 2 -> {
                    System.out.print("Ingrese el código del envío a retirar: ");
                    String cod = sc.nextLine();

                    if (gestor.retirarEnvio(cod)) {
                        System.out.println("→ Envío retirado.");
                    } else {
                        System.out.println("→ No se encontró el envío.");
                    }
                }

                case 3 -> {
                    System.out.println("\n===== LISTADO DE ENVÍOS =====");
                    if (gestor.listarEnvios().isEmpty()) {
                        System.out.println("No hay envíos registrados.");
                    } else {
                        gestor.listarEnvios().forEach(System.out::println);
                    }
                }

                case 4 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
