package methodStatic;

// Clase de utilidad para demostrar el uso de métodos estáticos y de instancia


public class MathExampleMain {

    static final int PRICE_DOLLAR_COL;

    // Bloque estático para inicializar la constante PRICE_DOLLAR_COL
    static {
        PRICE_DOLLAR_COL = 3700;
        System.out.println("Static block executed. PRICE_DOLLAR_COL set to " + PRICE_DOLLAR_COL);
    }

    public static void main(String[] args) {
        int result = MathExample.add(5, 10);
        System.out.println("The result of adding is: " + result * PRICE_DOLLAR_COL);

        MathExample subtractExample = new MathExample();
        int subtractResult = subtractExample.subtract(10, 5);
        System.out.println("The result of subtracting is: " + subtractResult * PRICE_DOLLAR_COL );
    }
}
