package easy;

public class Producto {
    private String nombre;
    private String imagen;
    public Producto(String nombre, String imagen) {
        this.nombre = nombre;
        this.imagen = imagen;
    }
    public String getNombre() {
        return nombre;
    }
    public String getImagen() {
        return imagen;
    }
}
