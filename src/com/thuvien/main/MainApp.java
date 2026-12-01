package com.thuvien.main;

import com.thuvien.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

/**
 * MainApp - Điểm khởi chạy (Entry Point) của ứng dụng JavaFX
 * Nạp MainView (Single-Window Dashboard) lên Stage
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Khởi tạo khung giao diện chính MainView (chứa Sidebar, Header, Center)
        MainView mainView = new MainView();

        // Thiết lập Scene với kích thước chuẩn 1440x900 từ thiết kế Figma
        Scene scene = new Scene(mainView, 1440, 900);

        // Nạp file CSS vào Scene
        URL cssUrl = getClass().getResource("/com/thuvien/resources/style.css");
        if (cssUrl == null) {
            cssUrl = getClass().getResource("/resources/style.css");
        }
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.err.println("Không tìm thấy file style.css!");
        }

        primaryStage.setTitle("Hệ Thống Quản Lý Thư Viện - Dashboard");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(1100);
        primaryStage.setMinHeight(720);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
