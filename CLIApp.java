package CLI;

public class CLIApp {
    private MenuHandler handler;

    public CLIApp() {
        handler = new MenuHandler();
    }

    public void run() {
        System.out.println("==============================");
        System.out.println("     SELAMAT DATANG DI CLI     ");
        System.out.println("==============================");
        while (true) {
            handler.showMainMenu();
        }
    }
}
