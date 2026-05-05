import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Jugador jugador = new Jugador(
            "Carlos",
            1,
            3,
            "inicio",
            Arrays.asList("espada")
        );
        Historial historial = new Historial();

        System.out.println("Estado inicial");
        jugador.mostrar();
        historial.agregar(jugador.guardar());

        jugador.setNivel(2);
        jugador.setVidas(2);
        jugador.setPosicion("castillo");
        jugador.agregarItem("escudo");
        System.out.println("Despues de avanzar");
        jugador.mostrar();
        historial.agregar(jugador.guardar());

        jugador.setNivel(3);
        jugador.setVidas(1);
        jugador.setPosicion("jefe_final");
        jugador.agregarItem("pocion");
        System.out.println("Antes del jefe");
        jugador.mostrar();

        System.out.println("Restaurando guardado 1");
        jugador.restaurar(historial.obtener(1));
        jugador.mostrar();

        System.out.println("Restaurando guardado 0");
        jugador.restaurar(historial.obtener(0));
        jugador.mostrar();
    }
}
