package com.thuvien.view.auth;

import com.thuvien.dao.KhachHangDAO;
import com.thuvien.model.KhachHang;
import java.io.File;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RegisterView extends Pane {

    public RegisterView(Stage stage) {
        this.setPrefSize(1440, 900);
        this.setBackground(createBackground("#E4EFF7", 0));

        // ==================== CỘT TRÁI (BANNER & SLOGAN) ====================
        StackPane imageContainer = new StackPane();
        imageContainer.setLayoutX(48);
        imageContainer.setLayoutY(95);
        imageContainer.setPrefSize(690, 548);
        imageContainer.setBackground(createBackground("#CBDCEB", 8));

        ImageView imageView = new ImageView();
        imageView.setFitWidth(690);
        imageView.setFitHeight(548);
        imageView.setPreserveRatio(false);

        Rectangle clip = new Rectangle(690, 548);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        imageView.setClip(clip);

        loadBannerImage(imageView);
        imageContainer.getChildren().add(imageView);

        StackPane sloganBox = new StackPane();
        sloganBox.setLayoutX(48);
        sloganBox.setLayoutY(680);
        sloganBox.setPrefSize(690, 76);
        sloganBox.setPadding(new Insets(0, 16, 0, 16));
        sloganBox.setBackground(createBackground("#FFFFFF", 16));

        Label lblSlogan = new Label("Quản lý thông minh – Kết nối tri thức");
        lblSlogan.setAlignment(Pos.CENTER);
        lblSlogan.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 28));
        lblSlogan.setTextFill(Color.web("#0A3887"));
        sloganBox.getChildren().add(lblSlogan);

        // ==================== CỘT PHẢI (FORM ĐĂNG KÝ) ====================
        Pane registerCard = new Pane();
        registerCard.setLayoutX(757);
        registerCard.setLayoutY(94);
        registerCard.setPrefSize(602, 707);
        registerCard.setBackground(createBackground("#FFFFFF", 16));

        Label lblTitle = new Label("Quản lý thư viện");
        lblTitle.setLayoutX(849);
        lblTitle.setLayoutY(136);
        lblTitle.setPrefSize(419, 60);
        lblTitle.setAlignment(Pos.CENTER);
        lblTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 32));
        lblTitle.setTextFill(Color.web("#4787F5"));

        Label lblSubtitle = new Label("Chào mừng bạn đã đến với thư viện !");
        lblSubtitle.setLayoutX(875);
        lblSubtitle.setLayoutY(208);
        lblSubtitle.setPrefSize(366, 28);
        lblSubtitle.setAlignment(Pos.CENTER);
        lblSubtitle.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        lblSubtitle.setTextFill(Color.web("#706C6C"));

        // --- Trường 1: Tài khoản ---
        Label lblUsername = new Label("Tài khoản");
        lblUsername.setLayoutX(780);
        lblUsername.setLayoutY(255);
        lblUsername.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        lblUsername.setTextFill(Color.web("#2159B9"));

        Label lblStarUser = new Label("*");
        lblStarUser.setLayoutX(876);
        lblStarUser.setLayoutY(251);
        lblStarUser.setFont(Font.font("Inter", FontWeight.NORMAL, 24));
        lblStarUser.setTextFill(Color.web("#E81313"));

        TextField txtUsername = new TextField();
        txtUsername.setPromptText("Hãy tạo tên tài khoản");
        txtUsername.setLayoutX(780);
        txtUsername.setLayoutY(295);
        txtUsername.setPrefSize(556, 61.5);
        txtUsername.setPadding(new Insets(0, 20, 0, 24));
        txtUsername.setBackground(createBackground("#D9D9D9", 16));
        txtUsername.setFont(Font.font("Inter", FontWeight.NORMAL, 20));

        // --- Trường 2: Mật khẩu ---
        Label lblPassword = new Label("Mật khẩu");
        lblPassword.setLayoutX(780);
        lblPassword.setLayoutY(375);
        lblPassword.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        lblPassword.setTextFill(Color.web("#2159B9"));

        Label lblStarPass = new Label("*");
        lblStarPass.setLayoutX(872);
        lblStarPass.setLayoutY(371);
        lblStarPass.setFont(Font.font("Inter", FontWeight.NORMAL, 24));
        lblStarPass.setTextFill(Color.web("#E81313"));

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Hãy tạo mật khẩu");
        txtPassword.setLayoutX(780);
        txtPassword.setLayoutY(416);
        txtPassword.setPrefSize(556, 61);
        txtPassword.setPadding(new Insets(0, 20, 0, 24));
        txtPassword.setBackground(createBackground("#D9D9D9", 16));
        txtPassword.setFont(Font.font("Inter", FontWeight.NORMAL, 20));

        // --- Trường 3: Nhập lại mật khẩu ---
        Label lblConfirm = new Label("Nhập lại mật khẩu");
        lblConfirm.setLayoutX(780);
        lblConfirm.setLayoutY(496);
        lblConfirm.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        lblConfirm.setTextFill(Color.web("#2159B9"));

        Label lblStarConfirm = new Label("*");
        lblStarConfirm.setLayoutX(952);
        lblStarConfirm.setLayoutY(492);
        lblStarConfirm.setFont(Font.font("Inter", FontWeight.NORMAL, 24));
        lblStarConfirm.setTextFill(Color.web("#E81313"));

        PasswordField txtConfirm = new PasswordField();
        txtConfirm.setPromptText("Hãy nhập lại mật khẩu");
        txtConfirm.setLayoutX(780);
        txtConfirm.setLayoutY(534);
        txtConfirm.setPrefSize(556, 56);
        txtConfirm.setPadding(new Insets(0, 20, 0, 24));
        txtConfirm.setBackground(createBackground("#D9D9D9", 16));
        txtConfirm.setFont(Font.font("Inter", FontWeight.NORMAL, 20));

        // --- Thông báo kiểm tra ---
        Label lblMessage = new Label();
        lblMessage.setLayoutX(780);
        lblMessage.setLayoutY(595);
        lblMessage.setPrefWidth(556);
        lblMessage.setWrapText(true);
        lblMessage.setFont(Font.font("Inter", FontWeight.NORMAL, 14));
        lblMessage.setTextFill(Color.web("#E81313"));

        // --- Nút Đăng Ký ---
        Button btnRegister = new Button("Đăng Ký");
        btnRegister.setLayoutX(780);
        btnRegister.setLayoutY(620);
        btnRegister.setPrefSize(556, 64);
        btnRegister.setBackground(createBackground("#3765EF", 16));
        btnRegister.setFont(Font.font("Inter", FontWeight.BOLD, 32));
        btnRegister.setTextFill(Color.web("#FFFFFF"));
        btnRegister.setCursor(Cursor.HAND);

        KhachHangDAO khachHangDAO = new KhachHangDAO();
        btnRegister.setOnAction(e -> {
            String user = txtUsername.getText().trim();
            String pass = txtPassword.getText().trim();
            String confirm = txtConfirm.getText().trim();

            if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                lblMessage.setTextFill(Color.web("#E81313"));
                lblMessage.setText("Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            // KIỂM TRA ĐỊNH DẠNG MẬT KHẨU (tối thiểu 8 ký tự, 1 chữ hoa, 1 ký tự đặc biệt)
            String passRegex = "^(?=.*[A-Z])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$";
            if (!pass.matches(passRegex)) {
                lblMessage.setTextFill(Color.web("#E81313"));
                lblMessage.setText("Mật khẩu phải từ 8 ký tự, gồm ít nhất 1 chữ hoa và 1 ký tự đặc biệt!");
                return;
            }

            if (!pass.equals(confirm)) {
                lblMessage.setTextFill(Color.web("#E81313"));
                lblMessage.setText("Mật khẩu nhập lại không khớp!");
                return;
            }

            if (khachHangDAO.getById(user) != null) {
                lblMessage.setTextFill(Color.web("#E81313"));
                lblMessage.setText("Tài khoản đã tồn tại!");
                return;
            }

            String maKh = khachHangDAO.generateNextMaKh();
            String email = user.contains("@") ? user : null;
            KhachHang kh = new KhachHang(maKh, user, null, "0000000000", null, email, null, pass);
            if (khachHangDAO.insert(kh)) {
                Alert ok = new Alert(Alert.AlertType.INFORMATION);
                ok.setTitle("Đăng ký thành công");
                ok.setHeaderText(null);
                ok.setContentText("Tạo tài khoản thành công! Mã khách hàng: " + maKh);
                ok.showAndWait();
                stage.setTitle("Hệ Thống Quản Lý Thư Viện - Đăng Nhập");
                stage.setScene(new Scene(new LoginView(stage), 1440, 900));
            } else {
                lblMessage.setTextFill(Color.web("#E81313"));
                lblMessage.setText("Không thể lưu tài khoản vào database THUVIEN!");
            }
        });

        // --- Chân form ---
        Label lblHasAccount = new Label("Đã có tài khoản ?");
        lblHasAccount.setLayoutX(878);
        lblHasAccount.setLayoutY(697);
        lblHasAccount.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        lblHasAccount.setTextFill(Color.web("#6E6868"));

        Hyperlink linkLogin = new Hyperlink("Đăng nhập ngay");
        linkLogin.setLayoutX(1064);
        linkLogin.setLayoutY(693);
        linkLogin.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        linkLogin.setTextFill(Color.web("#2159B9"));
        linkLogin.setBorder(Border.EMPTY);
        linkLogin.setOnAction(e -> stage.setScene(new Scene(new LoginView(stage), 1440, 900)));

        this.getChildren().addAll(
                imageContainer, sloganBox, registerCard, lblTitle, lblSubtitle,
                lblUsername, lblStarUser, txtUsername,
                lblPassword, lblStarPass, txtPassword,
                lblConfirm, lblStarConfirm, txtConfirm,
                lblMessage, btnRegister, lblHasAccount, linkLogin);
    }

    private Background createBackground(String hexColor, double radius) {
        return new Background(new BackgroundFill(
                Color.web(hexColor),
                radius > 0 ? new CornerRadii(radius) : CornerRadii.EMPTY,
                Insets.EMPTY));
    }

    private void loadBannerImage(ImageView imageView) {
        try {
            var s1 = getClass().getResourceAsStream("/com/thuvien/resources/banner.png");
            var s2 = getClass().getResourceAsStream("/resources/banner.png");
            File f1 = new File("src/com/thuvien/resources/banner.png");
            File f2 = new File("src/resources/banner.png");

            if (s1 != null) {
                imageView.setImage(new Image(s1));
            } else if (s2 != null) {
                imageView.setImage(new Image(s2));
            } else if (f1.exists()) {
                imageView.setImage(new Image(f1.toURI().toString()));
            } else if (f2.exists()) {
                imageView.setImage(new Image(f2.toURI().toString()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
