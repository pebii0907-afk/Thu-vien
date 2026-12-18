package com.thuvien.main;

import com.thuvien.view.auth.LoginView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        LoginView root = new LoginView(primaryStage);
        Scene scene = new Scene(root, 1440, 900);

        primaryStage.setTitle("Hệ Thống Quản Lý Thư Viện - Đăng Nhập");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
