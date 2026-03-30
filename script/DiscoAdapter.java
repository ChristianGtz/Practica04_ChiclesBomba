/**
 * Adaptador que permite tratar un DiscoMixdown como un Producto del catalogo
 * de RockBuster. Implementa el patron Adapter, traduciendo la interfaz de
 * DiscoMixdown a la interfaz Producto que el sistema de RockBuster espera.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class DiscoAdapter implements Producto {

    /** Disco del sistema Mixdown que se adapta. */
    private DiscoMixdown disco;

    /**
     * Constructor que recibe el disco a adaptar.
     *
     * @param disco Instancia de DiscoMixdown a adaptar.
     */
    public DiscoAdapter(DiscoMixdown disco) {
        this.disco = disco;
    }

    /**
     * Retorna el nombre del disco adaptado desde el sistema Mixdown.
     *
     * @return Nombre del disco.
     */
    @Override
    public String getNombre() {
        return disco.getNombre();
    }

    /**
     * Retorna el precio del disco adaptado desde el precio de venta de Mixdown.
     *
     * @return Precio de venta del disco.
     */
    @Override
    public double getPrecio() {
        return disco.getPrecioVenta();
    }

    /**
     * Retorna el genero musical del disco adaptado desde el sistema Mixdown.
     *
     * @return Genero musical del disco.
     */
    @Override
    public String getGenero() {
        return disco.getGeneroMusical();
    }

    /**
     * Muestra en consola el nombre y precio del disco.
     * El formato es identico al de cualquier otro Producto del catalogo.
     */
    @Override
    public void mostrarResumen() {
        System.out.printf("  [Disco]   %s - $%.2f%n", disco.getNombre(), disco.getPrecioVenta());
    }

    /**
     * Muestra en consola la informacion completa del disco proveniente
     * del sistema Mixdown, incluyendo artista, genero, anio y precio.
     */
    @Override
    public void mostrarInfo() {
        System.out.println("==========================================");
        System.out.println("DISCO: " + disco.getNombre());
        System.out.println("Artista:  " + disco.getArtista());
        System.out.println("Genero:   " + disco.getGeneroMusical());
        System.out.println("Estreno:  " + disco.getAnioEstreno());
        System.out.printf("Precio:   $%.2f%n", disco.getPrecioVenta());
        System.out.println("==========================================");
    }
}
