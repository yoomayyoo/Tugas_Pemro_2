package CLI;

// Komposisi: MenuHandler memiliki berbagai menu dan data user
public class MenuHandler {
    private MainMenu mainMenu;
    private AboutMenu aboutMenu;
    private InputMenu inputMenu;
    private User user;

    public MenuHandler() {
        this.mainMenu = new MainMenu(this);
        this.aboutMenu = new AboutMenu(this);
        this.inputMenu = new InputMenu(this);
    }

    public void showMainMenu() {
        mainMenu.runMenu();
    }

    public void showAboutMenu() {
        aboutMenu.runMenu();
    }

    public void showInputMenu() {
        inputMenu.runMenu();
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
