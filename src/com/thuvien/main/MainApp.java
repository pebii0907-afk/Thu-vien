package com.thuvien.main;

import com.thuvien.view.MainView;
import com.thuvien.view.pages.TrangChuView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * MainApp - Điểm khởi chạy (Entry Point) của ứng dụng JavaFX (100% Java thuần,
 * không CSS)
 * Nạp MainView (Single-Window Dashboard) lên Stage
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Khởi tạo khung giao diện chính MainView (chứa Sidebar, Header, Center)
        MainView mainView = new MainView();

        // 2. Nạp trang chủ mặc định vào vùng nội dung giữa ngay khi mở app
        mainView.setView(new TrangChuView());

        // 3. Thiết lập Scene với kích thước chuẩn 1440x900
        Scene scene = new Scene(mainView, 1440, 900);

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