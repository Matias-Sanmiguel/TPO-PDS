import java.util.ArrayList;
import java.util.List;

public class Estacion implements Observable {

    private double temp;
    private List<Observador> observadores = new ArrayList<>();

    @Override
    public void registrar(Observador o) {
        observadores.add(o);
    }

    @Override
    public void eliminar(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar() {
        for (Observador o : observadores) {
            o.actualizar(temp);
        }
    }

    public void set_temp(double t) {
        this.temp = t;
        notificar();
    }
}
