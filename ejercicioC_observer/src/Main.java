public class Main {

    public static void main(String[] args) {
        Estacion estacion = new Estacion();

        Pantalla p1 = new Pantalla("Hall principal");
        Pantalla p2 = new Pantalla("Sala de espera");
        Pantalla p3 = new Pantalla("Exterior");

        estacion.registrar(p1);
        estacion.registrar(p2);
        estacion.registrar(p3);

        System.out.println("Cambio 1: 22.5 grados");
        estacion.set_temp(22.5);

        System.out.println("Cambio 2: 18.0 grados");
        estacion.set_temp(18.0);

        System.out.println("Eliminando pantalla: Exterior");
        estacion.eliminar(p3);

        System.out.println("Cambio 3: 25.3 grados");
        estacion.set_temp(25.3);
    }
}
