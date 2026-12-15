package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.Node;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LichSuMuaView extends Application {

    public static class PurchaseHistoryItem {
        private final String bookTitle;
        private final String authorName;
        private final String priceText;
        private final double bookY;
        private final double authorY;
        private final double priceY;
        private final double buttonX;
        private final double buttonY;

        public PurchaseHistoryItem(
            String bookTitle,
            String authorName,
            String priceText,
            double bookY,
            double authorY,
            double priceY,
            double buttonX,
            double buttonY
        ) {
            this.bookTitle = bookTitle;
            this.authorName = authorName;
            this.priceText = priceText;
            this.bookY = bookY;
            this.authorY = authorY;
            this.priceY = priceY;
            this.buttonX = buttonX;
            this.buttonY = buttonY;
        }

        public String getBookTitle() {
            return bookTitle;
        }

        public String getAuthorName() {
            return authorName;
        }

        public String getPriceText() {
            return priceText;
        }

        public double getBookY() {
            return bookY;
        }

        public double getAuthorY() {
            return authorY;
        }

        public double getPriceY() {
            return priceY;
        }

        public double getButtonX() {
            return buttonX;
        }

        public double getButtonY() {
            return buttonY;
        }
    }

    private final ObservableList<PurchaseHistoryItem> masterHistory = FXCollections.observableArrayList(
        new PurchaseHistoryItem("Tin học đại cương", "Nguyễn Văn A", "100.000 đ", 252, 286, 313, 421, 345),
        new PurchaseHistoryItem("Lập trình C++", "Trần Thị B", "100.000 đ", 419, 450, 482, 415, 522),
        new PurchaseHistoryItem("Giải tích 1", "Lê Văn C", "100.000 đ", 621, 653, 685, 415, 730)
    );

    private final FilteredList<PurchaseHistoryItem> filteredHistory = new FilteredList<>(masterHistory, item -> true);
    private final List<Node> dynamicItemNodes = new ArrayList<>();

    private TextField txtSearch;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1440, 900);
        primaryStage.setTitle("Lịch sử mua sách - JavaFX");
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

        txtSearch = new TextField();
        txtSearch.setLayoutX(389);
        txtSearch.setLayoutY(23);
        txtSearch.setPrefSize(778, 43);
        txtSearch.setPromptText("Tìm kiếm lịch sử mua sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 18));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 16 0 16;"
        );
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredHistory.setPredicate(item -> {
                if (keyword.isEmpty()) {
                    return true;
                }
                return item.getBookTitle().toLowerCase().contains(keyword)
                    || item.getAuthorName().toLowerCase().contains(keyword)
                    || item.getPriceText().toLowerCase().contains(keyword);
            });
            renderHistoryItems(root);
        });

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
        lblPageTitle.setLayoutX(384);
        lblPageTitle.setLayoutY(100);
        lblPageTitle.setPrefSize(210, 55);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblPageTitle.setUnderline(true);

        Label lblBreadcrumbParent = new Label("Mua sách /");
        lblBreadcrumbParent.setLayoutX(371);
        lblBreadcrumbParent.setLayoutY(156);
        lblBreadcrumbParent.setPrefSize(111, 24);
        lblBreadcrumbParent.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumbParent.setTextFill(Color.web("#9A9393"));
        lblBreadcrumbParent.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblBreadcrumbParent.setUnderline(true);

        Label lblBreadcrumbCurrent = new Label("Lịch sử mua sách");
        lblBreadcrumbCurrent.setLayoutX(504);
        lblBreadcrumbCurrent.setLayoutY(163);
        lblBreadcrumbCurrent.setPrefSize(168, 24);
        lblBreadcrumbCurrent.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumbCurrent.setTextFill(Color.web("#2952BA"));
        lblBreadcrumbCurrent.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Rectangle rectTopBuy = createRect(1136, 107, 235, 67, 8, "#EAEAEA", 1.0);
        rectTopBuy.setStroke(Color.web("#0E65C8"));
        rectTopBuy.setStrokeWidth(1.0);

        Button btnTopBuy = new Button("Mua sách");
        btnTopBuy.setLayoutX(1136);
        btnTopBuy.setLayoutY(107);
        btnTopBuy.setPrefSize(235, 67);
        btnTopBuy.setAlignment(Pos.CENTER);
        btnTopBuy.setTextFill(Color.BLACK);
        btnTopBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
        btnTopBuy.setUnderline(true);
        btnTopBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnTopBuy.setOnAction(e -> showInfo("Mua sách", "Chuyển sang trang Mua sách."));

        // ================= KHUNG NỘI DUNG CHÍNH (Rectangle 8) =================
        Rectangle rectMainCard = createRect(320, 206, 1112, 686, 8, "#F5F5F5", 1.0);

        root.getChildren().addAll(
            rectSidebar, btnBack, lblSidebarTitle, lblSidebarDividerTop,
            btnHome, btnBuyBook, btnBorrowBook, btnReturnBook, btnExtend,
            lblSidebarDividerBottom, btnLogout,
            rectUserBox, lblAvatarIcon, btnUser,
            rectHeader, rectSearchBg, lblSearchLabel, txtSearch, lblBrandStar, lblHeaderBrand,
            lblPageTitle, lblBreadcrumbParent, lblBreadcrumbCurrent, rectTopBuy, btnTopBuy,
            rectMainCard
        );

        renderHistoryItems(root);
        return root;
    }

    private void renderHistoryItems(Pane root) {
        root.getChildren().removeAll(dynamicItemNodes);
        dynamicItemNodes.clear();

        for (PurchaseHistoryItem item : filteredHistory) {
            Label lblBook = new Label("Sách: " + item.getBookTitle());
            lblBook.setLayoutX(426);
            lblBook.setLayoutY(item.getBookY());
            lblBook.setPrefSize(360, 26);
            lblBook.setAlignment(Pos.CENTER_LEFT);
            lblBook.setTextFill(Color.BLACK);
            lblBook.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

            Label lblAuthor = new Label("Tác giả: " + item.getAuthorName());
            lblAuthor.setLayoutX(423);
            lblAuthor.setLayoutY(item.getAuthorY());
            lblAuthor.setPrefSize(360, 26);
            lblAuthor.setAlignment(Pos.CENTER_LEFT);
            lblAuthor.setTextFill(Color.BLACK);
            lblAuthor.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

            Label lblPrice = new Label(item.getPriceText());
            lblPrice.setLayoutX(426);
            lblPrice.setLayoutY(item.getPriceY());
            lblPrice.setPrefSize(220, 26);
            lblPrice.setAlignment(Pos.CENTER_LEFT);
            lblPrice.setTextFill(Color.web("#D42222"));
            lblPrice.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

            Button btnRebuy = new Button("Mua lại");
            btnRebuy.setLayoutX(item.getButtonX());
            btnRebuy.setLayoutY(item.getButtonY());
            btnRebuy.setPrefSize(177, 51);
            btnRebuy.setAlignment(Pos.CENTER);
            btnRebuy.setTextFill(Color.BLACK);
            btnRebuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
            btnRebuy.setStyle("-fx-background-color: #F4C050; -fx-background-radius: 0; -fx-cursor: hand;");
            btnRebuy.setOnAction(e -> showInfo(
                "Mua lại sách",
                "Đã chọn mua lại \"" + item.getBookTitle() + "\" (" + item.getPriceText() + ")."
            ));

            Collections.addAll(dynamicItemNodes, lblBook, lblAuthor, lblPrice, btnRebuy);
        }

        root.getChildren().addAll(dynamicItemNodes);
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