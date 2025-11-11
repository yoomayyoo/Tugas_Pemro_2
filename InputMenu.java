package CLI;

public class InputMenu extends Menu {
    private MenuHandler handler;

    public InputMenu(MenuHandler handler) {
        this.handler = handler;
    }

    @Override
    public void display() {
        System.out.println("\n=== INPUT PENGGUNA ===");
        System.out.print("Masukkan nama Anda: ");
        String nama = scanner.nextLine();
        handler.setUser(new User(nama));
        System.out.println("Halo, " + nama + "! Data berhasil disimpan.");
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
