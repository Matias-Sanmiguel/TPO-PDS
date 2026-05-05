public interface Observable {
    void registrar(Observador o);
    void eliminar(Observador o);
    void notificar();
}
