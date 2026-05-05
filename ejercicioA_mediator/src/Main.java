public class Main {

    public static void main(String[] args) {
        Torre torre = new Torre();

        Avion a1 = new Avion("AR101", torre);
        Avion a2 = new Avion("LA202", torre);
        Avion a3 = new Avion("IB303", torre);

        a1.pedir_aterrizaje();
        a2.pedir_aterrizaje();
        a1.liberar_pista();
        a2.pedir_aterrizaje();
        a3.pedir_despegue();
        a2.liberar_pista();
        a3.pedir_despegue();
        a3.liberar_pista();
    }
}
