package com.thuvien.view.auth;

import com.thuvien.view.MainKhachView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LoginView extends Pane {

    public LoginView(Stage stage) {
        this.setPrefSize(1440, 900);
        this.setStyle("-fx-background-color: #E4EFF7;");

        // ==================== CỘT TRÁI (BANNER & SLOGAN) ====================
        StackPane imageContainer = new StackPane();
        imageContainer.setLayoutX(48);
        imageContainer.setLayoutY(95);
        imageContainer.setPrefSize(690, 548);
        imageContainer.setStyle("-fx-background-color: #CBDCEB; -fx-background-radius: 8px;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(690);
        imageView.setFitHeight(548);
        imageView.setPreserveRatio(false);

        Rectangle clip = new Rectangle(690, 548);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        imageView.setClip(clip);

        Image img = null;
        try {
            var s1 = getClass().getResourceAsStream("/com/thuvien/resources/banner.png");
            var s2 = getClass().getResourceAsStream("/resources/banner.png");
            java.io.File f1 = new java.io.File("src/com/thuvien/resources/banner.png");
            java.io.File f2 = new java.io.File("src/resources/banner.png");

            if (s1 != null) {
                img = new Image(s1);
            } else if (s2 != null) {
                img = new Image(s2);
            } else if (f1.exists()) {
                img = new Image(f1.toURI().toString());
            } else if (f2.exists()) {
                img = new Image(f2.toURI().toString());
            } else {
                System.out.println("LỖI ĐƯỜNG DẪN: Không tìm thấy banner.png ở bất kỳ thư mục nào!");
            }

            if (img != null) {
                if (img.isError()) {
                    System.out.println("LỖI FILE ẢNH HỎNG: " + img.getException());
                } else {
                    imageView.setImage(img);
                    System.out.println("ĐÃ TẢI ẢNH THÀNH CÔNG: " + img.getWidth() + "x" + img.getHeight());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        imageContainer.getChildren().add(imageView);

        StackPane sloganBox = new StackPane();
        sloganBox.setLayoutX(48);
        sloganBox.setLayoutY(680);
        sloganBox.setPrefSize(690, 76);
        sloganBox.setPadding(new Insets(0, 16, 0, 16));
        sloganBox.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16px;");

        Label lblSlogan = new Label("Quản lý thông minh – Kết nối tri thức");
        lblSlogan.setAlignment(Pos.CENTER);
        lblSlogan.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 28px;" +
                        "-fx-text-fill: #0A3887;");
        sloganBox.getChildren().add(lblSlogan);

        // ==================== CỘT PHẢI (FORM ĐĂNG NHẬP) ====================
        Pane loginCard = new Pane();
        loginCard.setLayoutX(757);
        loginCard.setLayoutY(96);
        loginCard.setPrefSize(602, 707);
        loginCard.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16px;");

        Label lblTitle = new Label("Quản lý thư viện");
        lblTitle.setLayoutX(849);
        lblTitle.setLayoutY(136);
        lblTitle.setPrefSize(419, 60);
        lblTitle.setAlignment(Pos.CENTER);
        lblTitle.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-text-fill: #4787F5;");

        Label lblSubtitle = new Label("Chào mừng bạn đã quay trở lại !");
        lblSubtitle.setLayoutX(875);
        lblSubtitle.setLayoutY(208);
        lblSubtitle.setPrefSize(366, 28);
        lblSubtitle.setAlignment(Pos.CENTER);
        lblSubtitle.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #706C6C;");

        Label lblUsername = new Label("Tài khoản");
        lblUsername.setLayoutX(780);
        lblUsername.setLayoutY(307);
        lblUsername.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #2159B9;");

        Label lblStarUser = new Label("*");
        lblStarUser.setLayoutX(876);
        lblStarUser.setLayoutY(304);
        lblStarUser.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 24px;" +
                        "-fx-text-fill: #E81313;");

        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Hãy nhập tài khoản");
        txtUsername.setLayoutX(780);
        txtUsername.setLayoutY(352);
        txtUsername.setPrefSize(556, 61.5);
        txtUsername.setPadding(new Insets(0, 20, 0, 24));
        txtUsername.setStyle(
                "-fx-background-color: #D9D9D9;" +
                        "-fx-background-radius: 16px;" +
                        "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #1E1E1E;" +
                        "-fx-prompt-text-fill: #4E4A4A;");

        Label lblPassword = new Label("Mật khẩu");
        lblPassword.setLayoutX(780);
        lblPassword.setLayoutY(441);
        lblPassword.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #2159B9;");

        Label lblStarPass = new Label("*");
        lblStarPass.setLayoutX(872);
        lblStarPass.setLayoutY(438);
        lblStarPass.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 24px;" +
                        "-fx-text-fill: #E81313;");

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Hãy nhập mật khẩu");
        txtPassword.setLayoutX(780);
        txtPassword.setLayoutY(480);
        txtPassword.setPrefSize(556, 61);
        txtPassword.setPadding(new Insets(0, 20, 0, 24));
        txtPassword.setStyle(
                "-fx-background-color: #D9D9D9;" +
                        "-fx-background-radius: 16px;" +
                        "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #1E1E1E;" +
                        "-fx-prompt-text-fill: #4E4A4A;");

        Label lblError = new Label("");
        lblError.setLayoutX(780);
        lblError.setLayoutY(562);
        lblError.setPrefWidth(360);
        lblError.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 16px;" +
                        "-fx-text-fill: #E81313;");

        Hyperlink linkForgot = new Hyperlink("Quên mật khẩu ?");
        linkForgot.setLayoutX(1150);
        linkForgot.setLayoutY(562);
        linkForgot.setPrefWidth(186);
        linkForgot.setAlignment(Pos.CENTER_RIGHT);
        linkForgot.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #3765EF;" +
                        "-fx-border-color: transparent;");

        Button btnLogin = new Button("Đăng nhập");
        btnLogin.setLayoutX(780);
        btnLogin.setLayoutY(616);
        btnLogin.setPrefSize(556, 64);
        btnLogin.setStyle(
                "-fx-background-color: #3765EF;" +
                        "-fx-background-radius: 16px;" +
                        "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 32px;" +
                        "-fx-text-fill: #FFFFFF;" +
                        "-fx-cursor: hand;");

        // SỰ KIỆN ĐĂNG NHẬP: PHÂN NHÁNH KHÁCH HÀNG / ADMIN
        btnLogin.setOnAction(e -> {
            String user = txtUsername.getText().trim();
            String pass = txtPassword.getText().trim();
            Stage targetStage = (stage != null) ? stage : (Stage) btnLogin.getScene().getWindow();

            if (user.isEmpty() || pass.isEmpty()) {
                lblError.setText("Vui lòng nhập đầy đủ tài khoản và mật khẩu!");
                return;
            }

            // 1. Tài khoản khách hàng -> mở giao diện khách hàng
            if (user.equals("khach") && pass.equals("123")) {
                lblError.setText("");
                MainKhachView mainView = new MainKhachView();
                targetStage.setScene(new Scene(mainView, 1440, 900));
                return;
            }

            // 2. Tài khoản admin -> giữ chỗ để nối màn hình của bạn làm phần admin
            if (user.equals("admin") && pass.equals("123")) {
                // TODO: Khi gộp/nối màn hình admin, mở màn hình admin của bạn kia tại đây, ví dụ:
                // AdminMainView adminView = new AdminMainView();
                // targetStage.setScene(new Scene(adminView, 1440, 900));
                lblError.setText("Nhánh admin đang chờ nối màn hình của bạn phụ trách admin!");
                return;
            }

            lblError.setText("Sai tài khoản hoặc mật khẩu! (Khách: khach / 123)");
        });

        Label lblNoAccount = new Label("Chưa có tài khoản ?");
        lblNoAccount.setLayoutX(878);
        lblNoAccount.setLayoutY(705);
        lblNoAccount.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #6E6868;");

        Hyperlink linkRegister = new Hyperlink("Đăng ký ngay");
        linkRegister.setLayoutX(1070);
        linkRegister.setLayoutY(701);
        linkRegister.setStyle(
                "-fx-font-family: 'Inter', 'Segoe UI', sans-serif;" +
                        "-fx-font-size: 20px;" +
                        "-fx-text-fill: #2159B9;" +
                        "-fx-border-color: transparent;");

        this.getChildren().addAll(
                imageContainer, sloganBox, loginCard, lblTitle, lblSubtitle,
                lblUsername, lblStarUser, txtUsername, lblPassword, lblStarPass,
                txtPassword, lblError, linkForgot, btnLogin, lblNoAccount, linkRegister);
    }
}