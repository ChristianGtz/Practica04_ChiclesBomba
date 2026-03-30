import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona el catalogo unico de productos de RockBuster.
 * Contiene una lista de Producto que puede incluir peliculas individuales,
 * sagas y discos musicales adaptados de Mixdown.
 *
 * @author ChiclesBomba
 * @version 1.0
 */
public class Catalogo {

    /** Lista unica de todos los productos del catalogo. */
    private List<Producto> productos;

    /**
     * Constructor que inicializa el catalogo vacio.
     */
    public Catalogo() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto al catalogo.
     *
     * @param producto Producto a agregar.
     */
    public void agregar(Producto producto) {
        productos.add(producto);
    }

    /**
     * Muestra en consola el catalogo completo con nombre y precio de cada producto.
     */
    public void mostrarCatalogo() {
        if (productos.isEmpty()) {
            System.out.println("El catalogo esta vacio.");
            return;
        }
        System.out.println("\n===== CATALOGO ROCKBUSTER =====");
        for (int i = 0; i < productos.size(); i++) {
            System.out.printf("[%d]", i + 1);
            productos.get(i).mostrarResumen();
        }
        System.out.println("================================");
    }

    /**
     * Filtra el catalogo por genero. Para sagas, se incluye si alguno de sus
     * componentes (de forma recursiva) coincide con el genero buscado.
     *
     * @param genero Genero a buscar (no distingue mayusculas/minusculas).
     * @return Lista de productos que coinciden con el genero.
     */
    public List<Producto> filtrarPorGenero(String genero) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (contieneGenero(p, genero)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Verifica recursivamente si un producto contiene el genero indicado.
     *
     * @param producto Producto a verificar.
     * @param genero   Genero a buscar.
     * @return true si el producto o alguno de sus componentes tiene el genero.
     */
    private boolean contieneGenero(Producto producto, String genero) {
        if (producto instanceof Saga) {
            for (Producto comp : ((Saga) producto).getComponentes()) {
                if (contieneGenero(comp, genero)) {
                    return true;
                }
            }
            return false;
        }
        return producto.getGenero().equalsIgnoreCase(genero);
    }

    /**
     * Filtra el catalogo por precio maximo.
     *
     * @param max Precio maximo permitido.
     * @return Lista de productos cuyo precio es menor o igual al maximo.
     */
    public List<Producto> filtrarPorPrecioMaximo(double max) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() <= max) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Retorna el producto en la posicion indicada (base 0).
     *
     * @param indice Indice del producto en la lista.
     * @return Producto en esa posicion, o null si el indice es invalido.
     */
    public Producto getProducto(int indice) {
        if (indice < 0 || indice >= productos.size()) {
            return null;
        }
        return productos.get(indice);
    }

    /**
     * Retorna el numero de productos en el catalogo.
     *
     * @return Cantidad de productos.
     */
    public int size() {
        return productos.size();
    }
}
