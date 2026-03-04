package classes;
import java.util.ArrayList;

public class Producto {
    String codigo;
    String nombre;
    double precio;
    ArrayList<String> caracteristicas;
    
    public Producto(String codigo, String nombre, double precio, ArrayList<String> caracteristicas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.caracteristicas = caracteristicas;
    }

    public double getPrecio(){
        return precio;
    }

    public void setCaracteristicas(String caracteristicas){
        this.caracteristicas.add(caracteristicas);
    }
}