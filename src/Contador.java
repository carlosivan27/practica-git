public class Contador {

    int valor = 0;

    public int sumar(int numero) {
        valor = valor + numero;
        return valor;
    }

    public void reiniciar() {
        valor = 0;
    }
}
