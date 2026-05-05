public class Pantalla implements Observador {
    private String nombre;

    public Pantalla(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(double temp) {
        System.out.println("Pantalla [" + nombre + "]: temperatura actualizada a " + temp + " grados.");
    }
}
