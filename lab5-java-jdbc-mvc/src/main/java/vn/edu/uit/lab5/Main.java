package vn.edu.uit.lab5;

import javax.swing.SwingUtilities;
import vn.edu.uit.lab5.controller.MainMenuController;
import vn.edu.uit.lab5.view.MainMenuView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainMenuView view = new MainMenuView();
            MainMenuController controller = new MainMenuController(view);
            controller.show();
        });
    }
}
