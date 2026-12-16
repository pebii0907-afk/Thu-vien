package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class XacNhanMuaSachView extends Application {

    private String bookTitle = "Tin học đại cương";
    private String authorName = "Nguyễn Văn A";
    private int soldCount = 10;
    private long unitPrice = 100_000L;
    private int quantity = 1;

    private Label lblQuantityValue;
    private Label lblSubtotalValue;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1440, 900);
        primaryStage.setTitle("Chi tiết mua sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1440, 900);
        root.setStyle("-fx-background-color: #D9D9D9;");

        // ================= SIDEBAR (Frame 2 / Rectangle 2) =================
        Rectangle rectSidebar = createRect(0, -71, 312, 900, 16, "#0E65C8", 1.0);

        Button btnBack = createSidebarButton("< Quay lại", 23, 21, 133, 31, 22, FontWeight.MEDIUM, "#0E65C8");
        btnBack.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-padding: 0;");
        btnBack.setOnAction(e -> showInfo("Quay lại", "Đã nhấn nút Quay lại."));

        Label lblSidebarTitle = createSidebarLabel("Quản lý thư viện", 48, 93, 210, 31, 26, FontWeight.EXTRA_BOLD, "#F5F5F5");
        Label lblSidebarDividerTop = createSidebarLabel("_______________________", 0, 111, 312, 31, 26, FontWeight.MEDIUM, "#F5F5F5");

        Button btnHome = createSidebarButton("▦ Trang chủ", 29, 183, 201, 37, 22, FontWeight.MEDIUM, "#F5F5F5");
        Button btnBuyBook = createSidebarButton("🛒 Mua sách", 48, 284, 172, 31, 22, FontWeight.MEDIUM, "#F5F5F5");
        Button btnBorrowBook = createSidebarButton("Mượn sách", 85, 450, 117, 27, 22, FontWeight.MEDIUM, "#FFFFFF");
        Button btnReturnBook = createSidebarButton("☑ Trả sách", 11, 474, 279, 54, 22, FontWeight.MEDIUM, "#F5F5F5");
        Button btnExtend = createSidebarButton("◷ Gia hạn", 31, 596, 223, 49, 22, FontWeight.MEDIUM, "#F5F5F5");

        Label lblSidebarDividerBottom = createSidebarLabel("_______________________", 16, 713, 295, 56, 24, FontWeight.BOLD, "#F5F5F5");
        lblSidebarDividerBottom.setScaleY(-1);

        Button btnLogout = createSidebarButton("⇥ Đăng xuất", 34, 748, 201, 42, 22, FontWeight.MEDIUM, "#F5F5F5");

        // Khối tài khoản cuối Sidebar (Rectangle 12)
        Rectangle rectUserBox = createRect(0, 820, 312, 77, 8, "#2952BA", 1.0);

        Label lblAvatarIcon = new Label("👤");
        lblAvatarIcon.setLayoutX(29);
        lblAvatarIcon.setLayoutY(830);
        lblAvatarIcon.setPrefSize(64, 64);
        lblAvatarIcon.setAlignment(Pos.CENTER);
        lblAvatarIcon.setTextFill(Color.web("#F5F5F5"));
        lblAvatarIcon.setFont(Font.font("Inter", FontWeight.NORMAL, 32));

        Button btnUser = createSidebarButton("User 1234", 73, 842, 173, 30, 24, FontWeight.MEDIUM, "#F5F5F5");

        // ================= HEADER (Rectangle 5 & 6) =================
        Rectangle rectHeader = createRect(-7, -10, 1453, 84, 2, "#EAEAEA", 1.0);
        rectHeader.setStroke(Color.web("#0E65C8"));
        rectHeader.setStrokeWidth(1.0);

        Rectangle rectSearchBg = createRect(389, 23, 778, 43, 16, "#D9D9D9", 1.0);

        Label lblSearchLabel = new Label("Tìm kiếm");
        lblSearchLabel.setLayoutX(353);
        lblSearchLabel.setLayoutY(34);
        lblSearchLabel.setPrefSize(279, 21);
        lblSearchLabel.setAlignment(Pos.CENTER_LEFT);
        lblSearchLabel.setTextFill(Color.web("#9A9393"));
        lblSearchLabel.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));
        lblSearchLabel.setUnderline(true);
        lblSearchLabel.setMouseTransparent(true);

        TextField txtSearch = new TextField();
        txtSearch.setLayoutX(389);
        txtSearch.setLayoutY(23);
        txtSearch.setPrefSize(778, 43);
        txtSearch.setPromptText("Tìm kiếm sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 18));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 16 0 16;"
        );

        Label lblBrandStar = new Label("✦");
        lblBrandStar.setLayoutX(1275);
        lblBrandStar.setLayoutY(-23);
        lblBrandStar.setPrefSize(101, 97);
        lblBrandStar.setAlignment(Pos.CENTER);
        lblBrandStar.setTextFill(Color.web("#0E65C8"));
        lblBrandStar.setFont(Font.font("Inter", FontWeight.BOLD, 36));

        Label lblHeaderBrand = new Label("Quản lý thư viện");
        lblHeaderBrand.setLayoutX(1225);
        lblHeaderBrand.setLayoutY(45);
        lblHeaderBrand.setPrefSize(201, 20);
        lblHeaderBrand.setAlignment(Pos.CENTER);
        lblHeaderBrand.setTextFill(Color.web("#241C1C"));
        lblHeaderBrand.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 24));
        lblHeaderBrand.setUnderline(true);

        // ================= TIÊU ĐỀ TRANG & NÚT MUA SÁCH =================
        Label lblPageTitle = new Label("Thư viện");
        lblPageTitle.setLayoutX(390);
        lblPageTitle.setLayoutY(94);
        lblPageTitle.setPrefSize(210, 55);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblPageTitle.setUnderline(true);

        Label lblBreadcrumb = new Label("Mua sách");
        lblBreadcrumb.setLayoutX(446);
        lblBreadcrumb.setLayoutY(145);
        lblBreadcrumb.setPrefSize(94, 24);
        lblBreadcrumb.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumb.setTextFill(Color.web("#1B4ECE"));
        lblBreadcrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblBreadcrumb.setUnderline(true);

        Rectangle rectTopBuy = createRect(1016, 109, 235, 67, 8, "#EAEAEA", 1.0);
        rectTopBuy.setStroke(Color.web("#0E65C8"));
        rectTopBuy.setStrokeWidth(1.0);

        Button btnTopBuy = new Button("Mua sách");
        btnTopBuy.setLayoutX(1016);
        btnTopBuy.setLayoutY(109);
        btnTopBuy.setPrefSize(235, 67);
        btnTopBuy.setAlignment(Pos.CENTER);
        btnTopBuy.setTextFill(Color.BLACK);
        btnTopBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
        btnTopBuy.setUnderline(true);
        btnTopBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnTopBuy.setOnAction(e -> showInfo("Mua sách", "Đang ở trang chi tiết mua sách."));

        // ================= KHUNG NỘI DUNG CHÍNH (Rectangle 8) =================
        Rectangle rectMainCard = createRect(320, 206, 1112, 686, 8, "#F5F5F5", 1.0);

        // Rectangle 33: Khung ảnh & mô tả sản phẩm bên trái
        Rectangle rectProductBox = createRect(435, 345, 303, 408, 0, "#FFFFFF", 1.0);

        Label lblProductDesc = new Label("Mô tả sản phẩm");
        lblProductDesc.setLayoutX(470);
        lblProductDesc.setLayoutY(583);
        lblProductDesc.setPrefSize(220, 28);
        lblProductDesc.setAlignment(Pos.CENTER_LEFT);
        lblProductDesc.setTextFill(Color.BLACK);
        lblProductDesc.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        // Rectangle 34: Khung thông tin sách bên phải trên
        Rectangle rectBookInfoBox = createRect(905, 324, 421, 193, 0, "#FFFFFF", 1.0);

        Label lblBookName = new Label("Sách: " + bookTitle);
        lblBookName.setLayoutX(941);
        lblBookName.setLayoutY(346);
        lblBookName.setPrefSize(360, 26);
        lblBookName.setAlignment(Pos.CENTER_LEFT);
        lblBookName.setTextFill(Color.BLACK);
        lblBookName.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        Label lblAuthor = new Label("Tác giả: " + authorName);
        lblAuthor.setLayoutX(941);
        lblAuthor.setLayoutY(379);
        lblAuthor.setPrefSize(360, 26);
        lblAuthor.setAlignment(Pos.CENTER_LEFT);
        lblAuthor.setTextFill(Color.BLACK);
        lblAuthor.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Label lblSold = new Label("Đã bán: " + soldCount);
        lblSold.setLayoutX(944);
        lblSold.setLayoutY(417);
        lblSold.setPrefSize(200, 26);
        lblSold.setAlignment(Pos.CENTER_LEFT);
        lblSold.setTextFill(Color.BLACK);
        lblSold.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Label lblUnitPrice = new Label(formatCurrency(unitPrice));
        lblUnitPrice.setLayoutX(941);
        lblUnitPrice.setLayoutY(450);
        lblUnitPrice.setPrefSize(220, 26);
        lblUnitPrice.setAlignment(Pos.CENTER_LEFT);
        lblUnitPrice.setTextFill(Color.web("#D42222"));
        lblUnitPrice.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Rectangle 35: Khung số lượng & tạm tính bên phải dưới
        Rectangle rectOrderBox = createRect(905, 539, 421, 193, 0, "#FFFFFF", 1.0);

        Label lblQuantityTitle = new Label("Số lượng:");
        lblQuantityTitle.setLayoutX(941);
        lblQuantityTitle.setLayoutY(550);
        lblQuantityTitle.setPrefSize(150, 26);
        lblQuantityTitle.setAlignment(Pos.CENTER_LEFT);
        lblQuantityTitle.setTextFill(Color.BLACK);
        lblQuantityTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Nút giảm (-), ô số lượng, nút tăng (+)
        Button btnMinus = new Button("-");
        btnMinus.setLayoutX(927);
        btnMinus.setLayoutY(583);
        btnMinus.setPrefSize(41, 37);
        btnMinus.setAlignment(Pos.CENTER);
        btnMinus.setTextFill(Color.BLACK);
        btnMinus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnMinus.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 0; -fx-cursor: hand; -fx-padding: 0;");

        lblQuantityValue = new Label(String.valueOf(quantity));
        lblQuantityValue.setLayoutX(984);
        lblQuantityValue.setLayoutY(583);
        lblQuantityValue.setPrefSize(41, 37);
        lblQuantityValue.setAlignment(Pos.CENTER);
        lblQuantityValue.setTextFill(Color.BLACK);
        lblQuantityValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblQuantityValue.setStyle("-fx-background-color: rgba(217, 217, 217, 0.67);");

        Button btnPlus = new Button("+");
        btnPlus.setLayoutX(1040);
        btnPlus.setLayoutY(583);
        btnPlus.setPrefSize(40, 37);
        btnPlus.setAlignment(Pos.CENTER);
        btnPlus.setTextFill(Color.BLACK);
        btnPlus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnPlus.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 0; -fx-cursor: hand; -fx-padding: 0;");

        btnMinus.setOnAction(e -> {
            if (quantity > 1) {
                quantity--;
                updateQuantityAndSubtotal();
            }
        });

        btnPlus.setOnAction(e -> {
            quantity++;
            updateQuantityAndSubtotal();
        });

        Label lblSubtotalTitle = new Label("Tạm tính");
        lblSubtotalTitle.setLayoutX(923);
        lblSubtotalTitle.setLayoutY(636);
        lblSubtotalTitle.setPrefSize(100, 26);
        lblSubtotalTitle.setAlignment(Pos.CENTER_LEFT);
        lblSubtotalTitle.setTextFill(Color.BLACK);
        lblSubtotalTitle.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        lblSubtotalValue = new Label(formatCurrency(unitPrice * quantity));
        lblSubtotalValue.setLayoutX(1026);
        lblSubtotalValue.setLayoutY(636);
        lblSubtotalValue.setPrefSize(220, 26);
        lblSubtotalValue.setAlignment(Pos.CENTER_LEFT);
        lblSubtotalValue.setTextFill(Color.web("#D42222"));
        lblSubtotalValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Rectangle 39 & Nút "Thêm vào giỏ hàng"
        Rectangle rectAddCart = createRect(746, 769, 264, 70, 0, "#D9D9D9", 0.67);

        Button btnAddCart = new Button("Thêm vào giỏ hàng");
        btnAddCart.setLayoutX(746);
        btnAddCart.setLayoutY(769);
        btnAddCart.setPrefSize(264, 70);
        btnAddCart.setAlignment(Pos.CENTER);
        btnAddCart.setTextFill(Color.BLACK);
        btnAddCart.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
        btnAddCart.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnAddCart.setOnAction(e -> showInfo(
            "Giỏ hàng",
            "Đã thêm " + quantity + " quyển \"" + bookTitle + "\" (" + formatCurrency(unitPrice * quantity) + ") vào giỏ hàng."
        ));

        // Rectangle 40 & Nút "Mua ngay"
        Rectangle rectBuyNow = createRect(1053, 769, 264, 70, 0, "#EC0D0D", 0.85);

        Button btnBuyNow = new Button("Mua ngay");
        btnBuyNow.setLayoutX(1053);
        btnBuyNow.setLayoutY(769);
        btnBuyNow.setPrefSize(264, 70);
        btnBuyNow.setAlignment(Pos.CENTER);
        btnBuyNow.setTextFill(Color.BLACK);
        btnBuyNow.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
        btnBuyNow.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnBuyNow.setOnAction(e -> showInfo(
            "Mua ngay",
            "Xác nhận mua " + quantity + " quyển \"" + bookTitle + "\" - Tổng tiền: " + formatCurrency(unitPrice * quantity) + "."
        ));

        root.getChildren().addAll(
            rectSidebar, btnBack, lblSidebarTitle, lblSidebarDividerTop,
            btnHome, btnBuyBook, btnBorrowBook, btnReturnBook, btnExtend,
            lblSidebarDividerBottom, btnLogout,
            rectUserBox, lblAvatarIcon, btnUser,
            rectHeader, rectSearchBg, lblSearchLabel, txtSearch, lblBrandStar, lblHeaderBrand,
            lblPageTitle, lblBreadcrumb, rectTopBuy, btnTopBuy,
            rectMainCard,
            rectProductBox, lblProductDesc,
            rectBookInfoBox, lblBookName, lblAuthor, lblSold, lblUnitPrice,
            rectOrderBox, lblQuantityTitle, btnMinus, lblQuantityValue, btnPlus, lblSubtotalTitle, lblSubtotalValue,
            rectAddCart, btnAddCart,
            rectBuyNow, btnBuyNow
        );

        return root;
    }

    private void updateQuantityAndSubtotal() {
        lblQuantityValue.setText(String.valueOf(quantity));
        lblSubtotalValue.setText(formatCurrency(unitPrice * quantity));
    }

    private String formatCurrency(long amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        DecimalFormat formatter = new DecimalFormat("#,###", symbols);
        return formatter.format(amount) + " đ";
    }

    private Rectangle createRect(double x, double y, double w, double h, double radius, String hexColor, double opacity) {
        Rectangle r = new Rectangle(w, h);
        r.setLayoutX(x);
        r.setLayoutY(y);
        r.setArcWidth(radius * 2);
        r.setArcHeight(radius * 2);
        r.setFill(Color.web(hexColor));
        r.setOpacity(opacity);
        return r;
    }

    private Label createSidebarLabel(String text, double x, double y, double w, double h, double size, FontWeight weight, String colorHex) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(w, h);
        lbl.setAlignment(Pos.CENTER);
        lbl.setTextFill(Color.web(colorHex));
        lbl.setFont(Font.font("Inter", weight, size));
        lbl.setUnderline(true);
        return lbl;
    }

    private Button createSidebarButton(String text, double x, double y, double w, double h, double size, FontWeight weight, String colorHex) {
        Button btn = new Button(text);
        btn.setLayoutX(x);
        btn.setLayoutY(y);
        btn.setPrefSize(w, h);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setTextFill(Color.web(colorHex));
        btn.setFont(Font.font("Inter", weight, size));
        btn.setUnderline(true);
        btn.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-padding: 0 0 0 6;");
        return btn;
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}