/**
 * Interfaz que define el contrato del componente en el patron Composite.
 * Representa cualquier producto del catalogo de RockBuster, ya sea una
 * pelicula individual, una saga o un disco musical adaptado.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public interface Producto {

    /**
     * Retorna el nombre del producto.
     *
     * @return Nombre del producto.
     */
    String getNombre();

    /**
     * Retorna el precio del producto.
     * En el caso de sagas incluye el descuento del 5%.
     *
     * @return Precio del producto.
     */
    double getPrecio();

    /**
     * Retorna el genero o generos del producto.
     * En el caso de sagas retorna los generos unicos de sus componentes.
     *
     * @return Genero(s) del producto.
     */
    String getGenero();

    /**
     * Muestra en consola el nombre y precio del producto.
     * Usado para la vista de catalogo general.
     */
    void mostrarResumen();

    /**
     * Muestra en consola la informacion completa del producto.
     */
    void mostrarInfo();
}
