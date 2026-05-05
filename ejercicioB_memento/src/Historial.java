import java.util.ArrayList;
import java.util.List;

public class Historial {

    private List<Estado> estados = new ArrayList<>();

    public void agregar(Estado e) {
        estados.add(e);
    }

    public Estado obtener(int i) {
        return estados.get(i);
    }
}
