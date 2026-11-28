package com.mycompany.laundry;

import com.mycompany.laundry.controller.MainController;
import com.mycompany.laundry.view.MainView;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }
            MainView view = new MainView();
            new MainController(view);
            view.setVisible(true);
        });
    }
}
