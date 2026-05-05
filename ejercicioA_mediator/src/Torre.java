public class Torre implements Mediador {

    private boolean pistaLibre = true;

    @Override
    public void solicitar(String tipo, Avion avion) {
        if (tipo.equals("aterrizaje")) {
            if (pistaLibre) {
                pistaLibre = false;
                System.out.println(
                    "Torre: " +
                        avion.getNombre() +
                        " autorizado para aterrizar."
                );
            } else {
                System.out.println(
                    "Torre: " +
                        avion.getNombre() +
                        " rechazado, pista ocupada. Espere."
                );
            }
        } else if (tipo.equals("despegue")) {
            if (pistaLibre) {
                pistaLibre = false;
                System.out.println(
                    "Torre: " + avion.getNombre() + " autorizado para despegar."
                );
            } else {
                System.out.println(
                    "Torre: " +
                        avion.getNombre() +
                        " rechazado, pista ocupada. Espere."
                );
            }
        } else if (tipo.equals("libre")) {
            pistaLibre = true;
            System.out.println(
                "Torre: pista liberada por " + avion.getNombre() + "."
            );
        }
    }
}
