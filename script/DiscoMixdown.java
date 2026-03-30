/**
 * Representa un disco musical del sistema de la tienda Mixdown.
 * Esta clase pertenece al sistema original de Mixdown y no implementa
 * la interfaz Producto de RockBuster. Es el Adaptee del patron Adapter.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class DiscoMixdown {

    /** Nombre del disco. */
    private String nombre;

    /** Artista o banda del disco. */
    private String artista;

    /** Genero musical del disco. */
    private String generoMusical;

    /** Anio de estreno del disco. */
    private int anioEstreno;

    /** Precio de venta del disco. */
    private double precioVenta;

    /**
     * Constructor que inicializa todos los atributos del disco.
     *
     * @param nombre       Nombre del disco.
     * @param artista      Artista o banda.
     * @param generoMusical Genero musical.
     * @param anioEstreno  Anio de estreno.
     * @param precioVenta  Precio de venta.
     */
    public DiscoMixdown(String nombre, String artista, String generoMusical,
                        int anioEstreno, double precioVenta) {
        this.nombre = nombre;
        this.artista = artista;
        this.generoMusical = generoMusical;
        this.anioEstreno = anioEstreno;
        this.precioVenta = precioVenta;
    }

    /**
     * Retorna el nombre del disco.
     *
     * @return Nombre del disco.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Retorna el artista o banda del disco.
     *
     * @return Artista del disco.
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Retorna el genero musical del disco.
     *
     * @return Genero musical.
     */
    public String getGeneroMusical() {
        return generoMusical;
    }

    /**
     * Retorna el anio de estreno del disco.
     *
     * @return Anio de estreno.
     */
    public int getAnioEstreno() {
        return anioEstreno;
    }

    /**
     * Retorna el precio de venta del disco.
     *
     * @return Precio de venta.
     */
    public double getPrecioVenta() {
        return precioVenta;
    }
}
