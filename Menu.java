package CLI;

import java.util.Scanner;

public abstract class Menu implements MenuItem {
    protected Scanner scanner = new Scanner(System.in);

    public void runMenu() {
        display();
        System.out.print("Pilih menu: ");
        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid!");
            return;
        }
        handleInput(choice);
    }
}
