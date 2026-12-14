package com.mycompany.laundry;

import com.mycompany.laundry.controller.MainController;
import com.mycompany.laundry.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        MainView view = new MainView();
        new MainController(view);
        Scene scene = new Scene(view.getRoot(), 950, 780);
        stage.setTitle("Sistem Manajemen Laundry");
        stage.setScene(scene);
        stage.setMinWidth(760);
        stage.setMinHeight(650);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
