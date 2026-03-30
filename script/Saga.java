import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Representa una saga de peliculas en RockBuster.
 * Es el elemento compuesto del patron Composite: puede contener
 * peliculas individuales y/o otras sagas de forma recursiva.
 * El precio total aplica un 5% de descuento sobre la suma de sus componentes.
 * La duracion total es la suma de la duracion de todos sus componentes.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class Saga implements Producto {

    /** Nombre de la saga. */
    private String nombre;

    /** Lista de componentes (peliculas y/o sagas) que conforman la saga. */
    private List<Producto> componentes;

    /**
     * Constructor que inicializa la saga con un nombre y lista vacia de componentes.
     *
     * @param nombre Nombre de la saga.
     */
    public Saga(String nombre) {
        this.nombre = nombre;
        this.componentes = new ArrayList<>();
    }

    /**
     * Agrega un producto (pelicula o saga) a la saga.
     *
     * @param producto Producto a agregar.
     */
    public void agregar(Producto producto) {
        componentes.add(producto);
    }

    /**
     * Elimina un producto de la saga.
     *
     * @param producto Producto a eliminar.
     */
    public void eliminar(Producto producto) {
        componentes.remove(producto);
    }

    /**
     * Retorna la lista de componentes de la saga.
     *
     * @return Lista de componentes.
     */
    public List<Producto> getComponentes() {
        return componentes;
    }

    /**
     * Retorna el nombre de la saga.
     *
     * @return Nombre de la saga.
     */
    @Override
    public String getNombre() {
        return nombre;
    }

    /**
     * Calcula el precio total de la saga aplicando un 5% de descuento
     * sobre la suma de precios de sus componentes.
     *
     * @return Precio total con descuento.
     */
    @Override
    public double getPrecio() {
        double suma = 0;
        for (Producto p : componentes) {
            suma += p.getPrecio();
        }
        return suma * 0.95;
    }

    /**
     * Calcula la duracion total de la saga sumando la duracion de todos
     * sus componentes de forma recursiva.
     *
     * @return Duracion total en minutos.
     */
    public int getDuracion() {
        int total = 0;
        for (Producto p : componentes) {
            if (p instanceof Pelicula) {
                total += ((Pelicula) p).getDuracion();
            } else if (p instanceof Saga) {
                total += ((Saga) p).getDuracion();
            }
        }
        return total;
    }

    /**
     * Retorna los generos unicos de todos los componentes de la saga,
     * concatenados como una sola cadena separada por comas.
     *
     * @return Generos unicos de la saga.
     */
    @Override
    public String getGenero() {
        Set<String> generos = new LinkedHashSet<>();
        recolectarGeneros(this, generos);
        return String.join(", ", generos);
    }

    /**
     * Recolecta recursivamente los generos de todos los componentes.
     *
     * @param saga    Saga de la que se recolectan los generos.
     * @param generos Conjunto donde se acumulan los generos unicos.
     */
    private void recolectarGeneros(Saga saga, Set<String> generos) {
        for (Producto p : saga.getComponentes()) {
            if (p instanceof Saga) {
                recolectarGeneros((Saga) p, generos);
            } else {
                generos.add(p.getGenero());
            }
        }
    }

    /**
     * Muestra en consola el nombre y precio total (con descuento) de la saga.
     */
    @Override
    public void mostrarResumen() {
        System.out.printf("  [Saga]    %s - $%.2f (incluye 5%% desc.)%n", nombre, getPrecio());
    }

    /**
     * Muestra en consola la informacion completa de la saga, incluyendo
     * su precio, duracion total, generos y la lista de sus componentes.
     */
    @Override
    public void mostrarInfo() {
        System.out.println("==========================================");
        System.out.println("SAGA: " + nombre);
        System.out.printf("Precio:   $%.2f (5%% desc. aplicado)%n", getPrecio());
        System.out.printf("Duracion: %d min en total%n", getDuracion());
        System.out.println("Generos:  " + getGenero());
        System.out.println("Contenido:");
        mostrarContenido(componentes, 1);
        System.out.println("==========================================");
    }

    /**
     * Muestra recursivamente el contenido de la saga con indentacion
     * para representar la jerarquia de componentes.
     *
     * @param lista  Lista de componentes a mostrar.
     * @param nivel  Nivel de profundidad para la indentacion.
     */
    private void mostrarContenido(List<Producto> lista, int nivel) {
        String indent = "  ".repeat(nivel);
        for (Producto p : lista) {
            if (p instanceof Saga) {
                System.out.println(indent + "- [Saga] " + p.getNombre()
                        + String.format(" ($%.2f)", p.getPrecio()));
                mostrarContenido(((Saga) p).getComponentes(), nivel + 1);
            } else {
                System.out.printf("%s- %s ($%.2f)%n", indent, p.getNombre(), p.getPrecio());
            }
        }
    }
}
