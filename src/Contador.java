public class Contador {

    int valor1 = 0;

    public int sumar(int numero) {
        valor1 = valor1 + numero;
        return valor1;
    }

    public void reiniciar() {
        valor1 = 0;
    }
}
