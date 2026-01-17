package constante;

public class PracticaConstante {
    public static void main(String[] args) {
        final double TAX_RATE= 0.10;
        final double ANNUAL_INTEREST_RATE = 0.05;
        int grossSalary = 3000;
        double netSalary= grossSalary * (1 - TAX_RATE);
        System.out.println("netSalay =" + netSalary);
    }
}

