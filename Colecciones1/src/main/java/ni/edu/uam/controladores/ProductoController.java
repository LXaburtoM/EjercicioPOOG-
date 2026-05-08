package ni.edu.uam.controladores;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.CRUDInterface;

import java.util.ArrayList;
import java.util.List;

public class ProductoController implements CRUDInterface {

    private List<Producto> productos = new ArrayList<>();

    // Dejé solo un método guardar y corregí "Object" con mayúscula
    @Override
    public void guardar(Object objeto) {
        productos.add((Producto) objeto);
    }

    @Override
    public List obtenerTodo() {
        // En lugar de List.of() (lista vacía), devolvemos la lista real
        return productos;
    }

    @Override
    public void actualizar(long id, Object objeto) {
        // Corregido a "Producto" con mayúscula y añadido el casting (Producto)
        Producto producto = (Producto) buscarId(id);

        if (producto != null) {
            // Corregido getSNombre() a getNombre() (asumiendo que así se llama en tu modelo)
            producto.setNombre(((Producto) objeto).getNombre());
        } // <- Faltaba esta llave para cerrar el 'if'
    }     // <- Faltaba esta llave para cerrar el método 'actualizar'

    @Override
    public void eliminar(long id) {
        // 1. Añadimos (Producto) para que Java sepa qué tipo de objeto es
        Producto producto = (Producto) buscarId(id);

        if (producto != null) {
            // 2. En lugar de "return", usamos "remove" en tu lista global de productos
            productos.remove(producto);
        }
    }

    @Override
    public Object buscarId(long id) {
        // Aquí irá la lógica para buscar
        return null;
    }
}
