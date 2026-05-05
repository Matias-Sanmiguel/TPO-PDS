public class Avion {

    private String nombre;
    private Mediador mediador;

    public Avion(String nombre, Mediador mediador) {
        this.nombre = nombre;
        this.mediador = mediador;
    }

    public String getNombre() {
        return nombre;
    }

    public void pedir_aterrizaje() {
        System.out.println(nombre + ": solicitando permiso de aterrizaje.");
        mediador.solicitar("aterrizaje", this);
    }

    public void pedir_despegue() {
        System.out.println(nombre + ": solicitando permiso de despegue.");
        mediador.solicitar("despegue", this);
    }

    public void liberar_pista() {
        mediador.solicitar("libre", this);
    }
}
