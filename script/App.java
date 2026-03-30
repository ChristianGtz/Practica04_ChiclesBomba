import java.util.List;
import java.util.Scanner;

/**
 * Clase principal de RockBuster. Carga el catalogo de productos e implementa
 * un menu interactivo para que los clientes puedan consultar peliculas,
 * sagas y discos musicales.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class App {

    /**
     * Punto de entrada del programa. Inicializa el catalogo y lanza el menu.
     *
     * @param args Argumentos de linea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
        cargarProductos(catalogo);

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        System.out.println("Bienvenido a RockBuster - Catalogo de productos");

        while (opcion != 5) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Ver catalogo completo");
            System.out.println("2. Filtrar por genero");
            System.out.println("3. Filtrar por precio maximo");
            System.out.println("4. Ver detalle de un producto");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = leerEntero(scanner, 1, 5);

            switch (opcion) {
                case 1:
                    catalogo.mostrarCatalogo();
                    break;
                case 2:
                    System.out.print("Ingresa el genero a buscar: ");
                    String genero = scanner.nextLine().trim();
                    List<Producto> porGenero = catalogo.filtrarPorGenero(genero);
                    mostrarLista(porGenero, "Resultados para genero: " + genero);
                    break;
                case 3:
                    System.out.print("Ingresa el precio maximo: $");
                    double max = leerDouble(scanner);
                    List<Producto> porPrecio = catalogo.filtrarPorPrecioMaximo(max);
                    mostrarLista(porPrecio, "Productos con precio <= $" + String.format("%.2f", max));
                    break;
                case 4:
                    catalogo.mostrarCatalogo();
                    System.out.print("Selecciona el numero del producto: ");
                    int idx = leerEntero(scanner, 1, catalogo.size()) - 1;
                    Producto seleccionado = catalogo.getProducto(idx);
                    if (seleccionado != null) {
                        seleccionado.mostrarInfo();
                    }
                    break;
                case 5:
                    System.out.println("Gracias por visitar RockBuster. Hasta pronto.");
                    break;
                default:
                    break;
            }
        }

        scanner.close();
    }

    /**
     * Carga todos los productos en el catalogo: peliculas individuales,
     * sagas compuestas y discos musicales adaptados de Mixdown.
     *
     * @param catalogo Catalogo donde se agregan los productos.
     */
    private static void cargarProductos(Catalogo catalogo) {

        // --- Peliculas individuales ---
        Pelicula sw4 = new Pelicula(
            "Star Wars Ep. IV: Una Nueva Esperanza",
            "George Lucas", 121, "Sci-Fi",
            "Luke Skywalker se une a la Resistencia para combatir al Imperio Galactico.", 50.0);

        Pelicula sw5 = new Pelicula(
            "Star Wars Ep. V: El Imperio Contraataca",
            "Irvin Kershner", 124, "Sci-Fi",
            "El Imperio lanza un contraataque devastador contra la Alianza Rebelde.", 50.0);

        Pelicula sw6 = new Pelicula(
            "Star Wars Ep. VI: El Retorno del Jedi",
            "Richard Marquand", 131, "Sci-Fi",
            "Los Rebeldes planean un ataque final contra la nueva Estrella de la Muerte.", 50.0);

        Pelicula sw1 = new Pelicula(
            "Star Wars Ep. I: La Amenaza Fantasma",
            "George Lucas", 136, "Sci-Fi",
            "Dos Caballeros Jedi descubren a un joven con un extraordinario poder en la Fuerza.", 45.0);

        Pelicula sw2 = new Pelicula(
            "Star Wars Ep. II: El Ataque de los Clones",
            "George Lucas", 142, "Sci-Fi",
            "La Republica enfrenta su primera gran batalla contra el Ejercito Separatista.", 45.0);

        Pelicula sw3 = new Pelicula(
            "Star Wars Ep. III: La Venganza de los Sith",
            "George Lucas", 140, "Sci-Fi",
            "Anakin Skywalker cae ante el lado oscuro y se convierte en Darth Vader.", 45.0);

        Pelicula sw7 = new Pelicula(
            "Star Wars Ep. VII: El Despertar de la Fuerza",
            "J.J. Abrams", 135, "Sci-Fi",
            "Una nueva generacion de heroes emerge para enfrentar a la Primera Orden.", 55.0);

        Pelicula sw8 = new Pelicula(
            "Star Wars Ep. VIII: Los Ultimos Jedi",
            "Rian Johnson", 152, "Sci-Fi",
            "Rey busca al legendario Luke Skywalker mientras la Resistencia lucha por sobrevivir.", 55.0);

        Pelicula sw9 = new Pelicula(
            "Star Wars Ep. IX: El Ascenso de Skywalker",
            "J.J. Abrams", 141, "Sci-Fi",
            "El enfrentamiento final entre la Resistencia y el renacido Imperio.", 55.0);

        Pelicula rogueOne = new Pelicula(
            "Rogue One: Una Historia de Star Wars",
            "Gareth Edwards", 133, "Sci-Fi",
            "Un grupo de rebeldes roba los planos de la Estrella de la Muerte.", 45.0);

        Pelicula padrino = new Pelicula(
            "El Padrino",
            "Francis Ford Coppola", 175, "Drama",
            "La historia de la familia Corleone, una de las mas poderosas de la mafia.", 40.0);

        // --- Sagas ---
        Saga trilogiaOriginal = new Saga("Saga: Trilogia Original");
        trilogiaOriginal.agregar(sw4);
        trilogiaOriginal.agregar(sw5);
        trilogiaOriginal.agregar(sw6);

        Saga trilogiaPrecuelas = new Saga("Saga: Trilogia de Precuelas");
        trilogiaPrecuelas.agregar(sw1);
        trilogiaPrecuelas.agregar(sw2);
        trilogiaPrecuelas.agregar(sw3);

        Saga trilogiaSecuelas = new Saga("Saga: Trilogia de Secuelas");
        trilogiaSecuelas.agregar(sw7);
        trilogiaSecuelas.agregar(sw8);
        trilogiaSecuelas.agregar(sw9);

        Saga sagaCompleta = new Saga("Saga: Star Wars Completa");
        sagaCompleta.agregar(trilogiaPrecuelas);
        sagaCompleta.agregar(rogueOne);
        sagaCompleta.agregar(trilogiaOriginal);
        sagaCompleta.agregar(trilogiaSecuelas);

        // --- Discos de Mixdown adaptados ---
        DiscoAdapter darkSide = new DiscoAdapter(
            new DiscoMixdown("The Dark Side of the Moon",
                "Pink Floyd", "Rock", 1973, 30.0));

        DiscoAdapter thriller = new DiscoAdapter(
            new DiscoMixdown("Thriller",
                "Michael Jackson", "Pop", 1982, 35.0));

        DiscoAdapter kindOfBlue = new DiscoAdapter(
            new DiscoMixdown("Kind of Blue",
                "Miles Davis", "Jazz", 1959, 28.0));

        // --- Agregar al catalogo ---
        catalogo.agregar(sw4);
        catalogo.agregar(rogueOne);
        catalogo.agregar(padrino);
        catalogo.agregar(trilogiaOriginal);
        catalogo.agregar(trilogiaPrecuelas);
        catalogo.agregar(sagaCompleta);
        catalogo.agregar(darkSide);
        catalogo.agregar(thriller);
        catalogo.agregar(kindOfBlue);
    }

    /**
     * Muestra en consola una lista de productos con un encabezado.
     *
     * @param lista    Lista de productos a mostrar.
     * @param encabezado Titulo de la lista.
     */
    private static void mostrarLista(List<Producto> lista, String encabezado) {
        System.out.println("\n===== " + encabezado + " =====");
        if (lista.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            for (Producto p : lista) {
                p.mostrarResumen();
            }
        }
        System.out.println("=================================");
    }

    /**
     * Lee un entero del scanner validando que este dentro del rango [min, max].
     *
     * @param scanner Scanner de entrada.
     * @param min     Valor minimo aceptado.
     * @param max     Valor maximo aceptado.
     * @return Entero valido ingresado por el usuario.
     */
    private static int leerEntero(Scanner scanner, int min, int max) {
        int valor = -1;
        while (valor < min || valor > max) {
            try {
                valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor < min || valor > max) {
                    System.out.printf("Valor fuera de rango (%d-%d). Intenta de nuevo: ", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.printf("Entrada invalida. Ingresa un numero entre %d y %d: ", min, max);
            }
        }
        return valor;
    }

    /**
     * Lee un numero decimal del scanner.
     *
     * @param scanner Scanner de entrada.
     * @return Valor double ingresado por el usuario.
     */
    private static double leerDouble(Scanner scanner) {
        double valor = -1;
        while (valor < 0) {
            try {
                valor = Double.parseDouble(scanner.nextLine().trim());
                if (valor < 0) {
                    System.out.print("Ingresa un valor positivo: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrada invalida. Ingresa un numero: ");
            }
        }
        return valor;
    }
}
