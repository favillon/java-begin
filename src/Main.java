public class Main {
    public static void main(String[] args) {

        System.out.printf("Hello and welcome! \n");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        Main mainApp = new Main();
        mainApp.greetUser("UserMaster");

        Main.greeNewtUser("UserMasterSuper");
    }

    public void greetUser(String name) {
        System.out.printf("Hello, %s! Welcome to the program.\n", name);
    }

    public static void greeNewtUser(String name) {
        System.out.printf("Hello, %s! Welcome to the program.\n", name);
    }
}