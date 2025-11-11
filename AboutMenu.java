package CLI;

public class AboutMenu extends Menu {
    private MenuHandler handler;

    public AboutMenu(MenuHandler handler) {
        this.handler = handler;
    }

    @Override
    public void display() {
        System.out.println("\n=== TENTANG APLIKASI ===");
        System.out.println("Aplikasi CLI ini dibuat menggunakan konsep OOP:");
        System.out.println("- Abstract Class (Menu)");
        System.out.println("- Interface (MenuItem)");
        System.out.println("- Composition (MenuHandler)");
        System.out.println("\n1. Kembali ke Menu Utama");
    }

    @Override
    public void handleInput(int choice) {
        if (choice == 1) {
            handler.showMainMenu();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }
}
