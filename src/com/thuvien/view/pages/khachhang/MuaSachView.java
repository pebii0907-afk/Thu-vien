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
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MuaSachView extends Application {

    public static class BookPurchaseItem {
        private final String bookCode;
        private final String bookName;
        private final String priceText;

        public BookPurchaseItem(String bookCode, String bookName, String priceText) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.priceText = priceText;
        }

        public String getBookCode() {
            return bookCode;
        }

        public String getBookName() {
            return bookName;
        }

        public String getPriceText() {
            return priceText;
        }
    }

    private final ObservableList<BookPurchaseItem> masterBooks = FXCollections.observableArrayList(
        new BookPurchaseItem("S01", "Tin học đại cương", "100.000"),
        new BookPurchaseItem("S02", "Lập trình C++", "60.000"),
        new BookPurchaseItem("S03", "Giải tích 1", "80.000"),
        new BookPurchaseItem("S04", "Giải tích 2", "75.000"),
        new BookPurchaseItem("S05", "Triết học", "40.000"),
        new BookPurchaseItem("S06", "Vật lý 1", "65.000"),
        new BookPurchaseItem("S07", "Vật lý 2", "60.000")
    );

    private final FilteredList<BookPurchaseItem> filteredBooks = new FilteredList<>(masterBooks, p -> true);
    private final List<Node> dynamicRowNodes = new ArrayList<>();

    private TextField txtSearch;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1440, 900);
        primaryStage.setTitle("Mua sách - JavaFX");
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

        Label lblSearchIcon = new Label("Tìm kiếm");
        lblSearchIcon.setLayoutX(353);
        lblSearchIcon.setLayoutY(34);
        lblSearchIcon.setPrefSize(279, 21);
        lblSearchIcon.setAlignment(Pos.CENTER_LEFT);
        lblSearchIcon.setTextFill(Color.web("#9A9393"));
        lblSearchIcon.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));
        lblSearchIcon.setUnderline(true);
        lblSearchIcon.setMouseTransparent(true);

        txtSearch = new TextField();
        txtSearch.setLayoutX(389);
        txtSearch.setLayoutY(23);
        txtSearch.setPrefSize(778, 43);
        txtSearch.setPromptText("Tìm kiếm theo mã hoặc tên sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 18));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 16 0 16;"
        );
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredBooks.setPredicate(item -> {
                if (keyword.isEmpty()) {
                    return true;
                }
                return item.getBookCode().toLowerCase().contains(keyword)
                    || item.getBookName().toLowerCase().contains(keyword);
            });
            renderBookRows(root);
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

        // ================= TIÊU ĐỀ TRANG & NÚT + MUA SÁCH =================
        Label lblPageTitle = new Label("Thư viện");
        lblPageTitle.setLayoutX(370);
        lblPageTitle.setLayoutY(87);
        lblPageTitle.setPrefSize(210, 55);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblPageTitle.setUnderline(true);

        Label lblBreadcrumb = new Label("Mua sách");
        lblBreadcrumb.setLayoutX(437);
        lblBreadcrumb.setLayoutY(141);
        lblBreadcrumb.setPrefSize(94, 24);
        lblBreadcrumb.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumb.setTextFill(Color.web("#1B4ECE"));
        lblBreadcrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblBreadcrumb.setUnderline(true);

        Rectangle rectAddBuy = createRect(1126, 102, 235, 67, 8, "#EAEAEA", 1.0);
        rectAddBuy.setStroke(Color.web("#0E65C8"));
        rectAddBuy.setStrokeWidth(1.0);

        Button btnAddBuy = new Button("+ Mua sách");
        btnAddBuy.setLayoutX(1126);
        btnAddBuy.setLayoutY(102);
        btnAddBuy.setPrefSize(235, 67);
        btnAddBuy.setAlignment(Pos.CENTER);
        btnAddBuy.setTextFill(Color.BLACK);
        btnAddBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
        btnAddBuy.setUnderline(true);
        btnAddBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnAddBuy.setOnAction(e -> {
            int nextIndex = masterBooks.size() + 1;
            masterBooks.add(new BookPurchaseItem(
                String.format("S%02d", nextIndex),
                "Sách mới " + nextIndex,
                "50.000"
            ));
            renderBookRows(root);
        });

        // ================= KHUNG BẢNG NỘI DUNG (Rectangle 8 & Lines 21-31) =================
        Rectangle rectContentPanel = createRect(320, 206, 1112, 686, 8, "#F5F5F5", 1.0);

        // Các đường kẻ dọc (Line 21, Line 22, Line 23)
        Line line21 = createLine(416, 210, 412, 720, "#9A9393", 1.0);
        Line line22 = createLine(720, 210, 720, 720, "#9A9393", 1.0);
        Line line23 = createLine(1140, 215, 1146, 720, "#9A9393", 1.0);

        // Các đường kẻ ngang (Line 24 -> Line 31)
        Line line24 = createLine(317, 300, 1432, 300, "#9A9393", 1.0);
        Line line25 = createLine(311, 360, 1426, 360, "#9A9393", 1.0);
        Line line26 = createLine(318, 420, 1433, 420, "#9A9393", 1.0);
        Line line28 = createLine(317, 480, 1432, 480, "#9A9393", 1.0);
        Line line27 = createLine(317, 540, 1432, 540, "#9A9393", 1.0);
        Line line29 = createLine(318, 600, 1433, 600, "#9A9393", 1.0);
        Line line30 = createLine(320, 660, 1435, 660, "#9A9393", 1.0);
        Line line31 = createLine(320, 720, 1435, 720, "#9A9393", 1.0);

        // Tiêu đề cột
        Label colCode = createHeaderLabel("Mã sách", 490, 249, 98, 29);
        Label colName = createHeaderLabel("Tên sách", 852, 249, 105, 29);
        Label colPrice = createHeaderLabel("Giá tiền(đ)", 1228, 249, 123, 29);

        root.getChildren().addAll(
            rectSidebar, btnBack, lblSidebarTitle, lblSidebarDividerTop,
            btnHome, btnBuyBook, btnBorrowBook, btnReturnBook, btnExtend,
            lblSidebarDividerBottom, btnLogout,
            rectUserBox, lblAvatarIcon, btnUser,
            rectHeader, rectSearchBg, lblSearchIcon, txtSearch, lblBrandStar, lblHeaderBrand,
            lblPageTitle, lblBreadcrumb, rectAddBuy, btnAddBuy,
            rectContentPanel,
            line21, line22, line23,
            line24, line25, line26, line28, line27, line29, line30, line31,
            colCode, colName, colPrice
        );

        renderBookRows(root);
        return root;
    }

    private void renderBookRows(Pane root) {
        root.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        double[] rowTops = {310, 370, 430, 490, 550, 610, 670};
        int limit = Math.min(filteredBooks.size(), rowTops.length);

        for (int i = 0; i < limit; i++) {
            BookPurchaseItem item = filteredBooks.get(i);
            double y = rowTops[i];

            Label lblCode = new Label(item.getBookCode());
            lblCode.setLayoutX(475);
            lblCode.setLayoutY(y);
            lblCode.setPrefSize(132, 32);
            lblCode.setAlignment(Pos.CENTER);
            lblCode.setTextFill(Color.BLACK);
            lblCode.setFont(Font.font("Inter", FontWeight.MEDIUM, 24));
            lblCode.setUnderline(true);

            Label lblName = new Label(item.getBookName());
            lblName.setLayoutX(774);
            lblName.setLayoutY(y);
            lblName.setPrefSize(232, 36);
            lblName.setAlignment(Pos.CENTER);
            lblName.setTextFill(Color.BLACK);
            lblName.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));
            lblName.setUnderline(true);

            Label lblPrice = new Label(item.getPriceText());
            lblPrice.setLayoutX(1240);
            lblPrice.setLayoutY(y);
            lblPrice.setPrefSize(85, 27);
            lblPrice.setAlignment(Pos.CENTER);
            lblPrice.setTextFill(Color.web("#E81313"));
            lblPrice.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));

            Collections.addAll(dynamicRowNodes, lblCode, lblName, lblPrice);
        }

        root.getChildren().addAll(dynamicRowNodes);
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

    private Line createLine(double startX, double startY, double endX, double endY, String hexColor, double strokeWidth) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.web(hexColor));
        line.setStrokeWidth(strokeWidth);
        return line;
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

    private Label createHeaderLabel(String text, double x, double y, double w, double h) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(w, h);
        lbl.setAlignment(Pos.CENTER);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
        return lbl;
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