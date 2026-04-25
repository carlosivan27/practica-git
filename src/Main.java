public class Main {
    public static void main(String[] args) {

        Contador c = new Contador();

        System.out.println("Valor: " + c.sumar(5));
        System.out.println("Valor: " + c.sumar(3));

        c.reiniciar();
        System.out.println("Reiniciado: " + c.sumar(2));
    }
}