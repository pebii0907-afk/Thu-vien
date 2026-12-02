package com.thuvien.main;

import com.thuvien.view.auth.RegisterView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        RegisterView root = new RegisterView(primaryStage);
        Scene scene = new Scene(root, 1440, 900);

        primaryStage.setTitle("Hệ Thống Quản Lý Thư Viện - Đăng Ký");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}