import config.AppConfig;
import ui.ShopTerminal;

public class Main {

    public static void main(String[] args) {
        ShopTerminal terminal = AppConfig.createTerminal();
        terminal.start();
    }
}