public class ContadorBidireccional {

    private int valor = 0;

    public int sumar(int numero) {
        valor = valor + numero;
        return valor;
    }

    public int restar(int numero) {
        valor = valor - numero;
        return valor;
    }

    public int getValor() {
        return valor;
    }

    public void reiniciar() {
        valor = 0;
    }

    public boolean esPositivo() {
        return valor > 0;
    }

    public boolean esNegativo() {
        return valor < 0;
    }
}