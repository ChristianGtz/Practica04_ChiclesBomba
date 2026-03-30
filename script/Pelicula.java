/**
 * Representa una pelicula individual disponible para renta en RockBuster.
 * Es el elemento hoja del patron Composite.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class Pelicula implements Producto {

    /** Nombre de la pelicula. */
    private String nombre;

    /** Nombre del director de la pelicula. */
    private String director;

    /** Duracion de la pelicula en minutos. */
    private int duracion;

    /** Genero de la pelicula. */
    private String genero;

    /** Sinopsis de la pelicula. */
    private String sinopsis;

    /** Precio de renta de la pelicula. */
    private double precio;

    /**
     * Constructor que inicializa todos los atributos de la pelicula.
     *
     * @param nombre   Nombre de la pelicula.
     * @param director Director de la pelicula.
     * @param duracion Duracion en minutos.
     * @param genero   Genero de la pelicula.
     * @param sinopsis Breve descripcion del argumento.
     * @param precio   Precio de renta.
     */
    public Pelicula(String nombre, String director, int duracion,
                    String genero, String sinopsis, double precio) {
        this.nombre = nombre;
        this.director = director;
        this.duracion = duracion;
        this.genero = genero;
        this.sinopsis = sinopsis;
        this.precio = precio;
    }

    /**
     * Retorna el nombre de la pelicula.
     *
     * @return Nombre de la pelicula.
     */
    @Override
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna el precio de renta de la pelicula.
     *
     * @return Precio de renta.
     */
    @Override
    public double getPrecio() {
        return precio;
    }

    /**
     * Retorna el genero de la pelicula.
     *
     * @return Genero de la pelicula.
     */
    @Override
    public String getGenero() {
        return genero;
    }

    /**
     * Retorna la duracion de la pelicula en minutos.
     *
     * @return Duracion en minutos.
     */
    public int getDuracion() {
        return duracion;
    }

    /**
     * Muestra en consola el nombre y precio de la pelicula.
     */
    @Override
    public void mostrarResumen() {
        System.out.printf("  [Pelicula] %s - $%.2f%n", nombre, precio);
    }

    /**
     * Muestra en consola la informacion completa de la pelicula.
     */
    @Override
    public void mostrarInfo() {
        System.out.println("==========================================");
        System.out.println("PELICULA: " + nombre);
        System.out.println("Director: " + director);
        System.out.println("Genero:   " + genero);
        System.out.printf("Duracion: %d min%n", duracion);
        System.out.printf("Precio:   $%.2f%n", precio);
        System.out.println("Sinopsis: " + sinopsis);
        System.out.println("==========================================");
    }
}
