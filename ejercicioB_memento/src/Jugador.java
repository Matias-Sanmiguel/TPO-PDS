import java.util.ArrayList;
import java.util.List;

public class Jugador {

    private String nombre;
    private int nivel;
    private int vidas;
    private String posicion;
    private List<String> inventario;

    public Jugador(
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

    public Estado guardar() {
        return new Estado(nombre, nivel, vidas, posicion, inventario);
    }

    public void restaurar(Estado e) {
        this.nombre = e.getNombre();
        this.nivel = e.getNivel();
        this.vidas = e.getVidas();
        this.posicion = e.getPosicion();
        this.inventario = e.getInventario();
    }

    public void mostrar() {
        System.out.println(
            "Jugador: " +
                nombre +
                " | Nivel: " +
                nivel +
                " | Vidas: " +
                vidas +
                " | Posicion: " +
                posicion +
                " | Inventario: " +
                inventario
        );
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void agregarItem(String item) {
        this.inventario.add(item);
    }
}
