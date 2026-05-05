import java.util.ArrayList;
import java.util.List;

public class Estado {

    private final String nombre;
    private final int nivel;
    private final int vidas;
    private final String posicion;
    private final List<String> inventario;

    public Estado(
        String nombre,
        int nivel,
        int vidas,
        String posicion,
        List<String> inventario
    ) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.vidas = vidas;
        this.posicion = posicion;
        this.inventario = new ArrayList<>(inventario);
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVidas() {
        return vidas;
    }

    public String getPosicion() {
        return posicion;
    }

    public List<String> getInventario() {
        return new ArrayList<>(inventario);
    }
}
