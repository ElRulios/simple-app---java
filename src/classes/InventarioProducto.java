package classes;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import classes.Producto;

public class InventarioProducto {
    HashMap<String, Producto> inventario = new HashMap<String, Producto>();

    public InventarioProducto(){}

    public void agregarProducto(String codigo, 
        String nombre, 
        double precio, 
        ArrayList<String> caracteristicas 
    ) {
        Producto producto = new Producto(codigo, nombre, precio, caracteristicas);
        this.inventario.put(codigo, producto);
    }

    public Producto buscaProducto(String codigo){
        return inventario.getOrDefault(codigo, null);
    }

    public ArrayList<Producto> productosEnRangoPrecio(double min, double max){
        ArrayList<Producto> productosEnRango = new ArrayList<Producto>();
        for (Producto producto : this.inventario.values()){
            
            double precio = producto.getPrecio();
            if ( precio > min && precio < max){
                productosEnRango.add(producto);
            }
        }

        return productosEnRango;
    }

    public void agregarCaracteristica(String codigo, String caracteristica){
        Producto producto = inventario.get(codigo);
        producto.setCaracteristicas(caracteristica);

    }

    public String obtenerProductoMasCaro(){
            double highestPrice = 0;
            String highestCode = "";
        for (Map.Entry<String, Producto> entry : inventario.entrySet()){
            if (entry.getValue().precio > highestPrice){
                highestPrice = entry.getValue().precio;
                highestCode = entry.getKey();
            }
        }

        return highestCode;
    }

}
