package projectBank;

public class BankMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456", 1000.0);
        BankApp app = new BankApp(account);
        app.start();
    }
}
