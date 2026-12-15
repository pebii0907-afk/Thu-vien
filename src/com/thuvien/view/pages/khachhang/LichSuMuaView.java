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

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Lịch sử mua sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // ================= TIÊU ĐỀ TRANG, TÌM KIẾM & NÚT MUA SÁCH =================
        Label lblPageTitle = new Label("Thư viện");
        lblPageTitle.setLayoutX(24);
        lblPageTitle.setLayoutY(10);
        lblPageTitle.setPrefSize(210, 44);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblPageTitle.setUnderline(true);

        Label lblBreadcrumbParent = new Label("Mua sách /");
        lblBreadcrumbParent.setLayoutX(24);
        lblBreadcrumbParent.setLayoutY(54);
        lblBreadcrumbParent.setPrefSize(115, 26);
        lblBreadcrumbParent.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumbParent.setTextFill(Color.web("#9A9393"));
        lblBreadcrumbParent.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        lblBreadcrumbParent.setUnderline(true);

        Label lblBreadcrumbCurrent = new Label("Lịch sử mua sách");
        lblBreadcrumbCurrent.setLayoutX(138);
        lblBreadcrumbCurrent.setLayoutY(54);
        lblBreadcrumbCurrent.setPrefSize(220, 26);
        lblBreadcrumbCurrent.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumbCurrent.setTextFill(Color.web("#2952BA"));
        lblBreadcrumbCurrent.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        Rectangle rectSearchBg = createRect(360, 24, 420, 44, 10, "#E5E7EB", 1.0);

        txtSearch = new TextField();
        txtSearch.setLayoutX(360);
        txtSearch.setLayoutY(24);
        txtSearch.setPrefSize(420, 44);
        txtSearch.setPromptText("Tìm kiếm lịch sử mua sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 16));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #6B7280;" +
            "-fx-padding: 0 14 0 14;"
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

        Rectangle rectTopBuy = createRect(816, 18, 200, 54, 8, "#EAEAEA", 1.0);
        rectTopBuy.setStroke(Color.web("#0E65C8"));
        rectTopBuy.setStrokeWidth(1.0);

        Button btnTopBuy = new Button("Mua sách");
        btnTopBuy.setLayoutX(816);
        btnTopBuy.setLayoutY(18);
        btnTopBuy.setPrefSize(200, 54);
        btnTopBuy.setAlignment(Pos.CENTER);
        btnTopBuy.setTextFill(Color.BLACK);
        btnTopBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnTopBuy.setUnderline(true);
        btnTopBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnTopBuy.setOnAction(e -> showInfo("Mua sách", "Chuyển sang trang Mua sách."));

        // ================= KHUNG NỘI DUNG CHÍNH =================
        Rectangle rectMainCard = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        root.getChildren().addAll(
            lblPageTitle, lblBreadcrumbParent, lblBreadcrumbCurrent,
            rectSearchBg, txtSearch, rectTopBuy, btnTopBuy,
            rectMainCard
        );

        renderHistoryItems(root);
        return root;
    }

    private void renderHistoryItems(Pane root) {
        root.getChildren().removeAll(dynamicItemNodes);
        dynamicItemNodes.clear();

        int limit = Math.min(filteredHistory.size(), 3);
        for (int i = 0; i < limit; i++) {
            PurchaseHistoryItem item = filteredHistory.get(i);
            double baseY = 124 + i * 192;

            Label lblBook = new Label("Sách: " + item.getBookTitle());
            lblBook.setLayoutX(56);
            lblBook.setLayoutY(baseY);
            lblBook.setPrefSize(620, 28);
            lblBook.setAlignment(Pos.CENTER_LEFT);
            lblBook.setTextFill(Color.BLACK);
            lblBook.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

            Label lblAuthor = new Label("Tác giả: " + item.getAuthorName());
            lblAuthor.setLayoutX(56);
            lblAuthor.setLayoutY(baseY + 34);
            lblAuthor.setPrefSize(620, 28);
            lblAuthor.setAlignment(Pos.CENTER_LEFT);
            lblAuthor.setTextFill(Color.BLACK);
            lblAuthor.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

            Label lblPrice = new Label(item.getPriceText());
            lblPrice.setLayoutX(56);
            lblPrice.setLayoutY(baseY + 68);
            lblPrice.setPrefSize(260, 28);
            lblPrice.setAlignment(Pos.CENTER_LEFT);
            lblPrice.setTextFill(Color.web("#D42222"));
            lblPrice.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

            Button btnRebuy = new Button("Mua lại");
            btnRebuy.setLayoutX(56);
            btnRebuy.setLayoutY(baseY + 106);
            btnRebuy.setPrefSize(177, 46);
            btnRebuy.setAlignment(Pos.CENTER);
            btnRebuy.setTextFill(Color.BLACK);
            btnRebuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
            btnRebuy.setStyle("-fx-background-color: #F4C050; -fx-background-radius: 6; -fx-cursor: hand;");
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