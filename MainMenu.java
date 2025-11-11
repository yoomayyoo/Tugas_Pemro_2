package CLI;

public class MainMenu extends Menu {
    private MenuHandler handler;

    public MainMenu(MenuHandler handler) {
        this.handler = handler;
    }

    @Override
    public void display() {
        System.out.println("\n==============================");
        System.out.println("         MENU UTAMA           ");
        System.out.println("==============================");
        if (handler.getUser() != null) {
            System.out.println("Halo, " + handler.getUser().getName() + "!");
        }
        System.out.println("1. Tentang Aplikasi");
        System.out.println("2. Input Nama Pengguna");
        System.out.println("3. Keluar");
    }

    @Override
    public void handleInput(int choice) {
        switch (choice) {
            case 1:
                handler.showAboutMenu();
                break;
            case 2:
                handler.showInputMenu();
                break;
            case 3:
                System.out.println("Terima kasih telah menggunakan aplikasi CLI!");
                System.exit(0);
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
    }
}
