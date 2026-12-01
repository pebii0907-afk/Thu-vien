package com.thuvien.main;

/**
 * Launcher - Lớp trung gian chạy ứng dụng
 * Giúp tránh lỗi "JavaFX runtime components are missing" trên JDK 11+
 */
public class Launcher {

    public static void main(String[] args) {
        MainApp.main(args);
    }
}
