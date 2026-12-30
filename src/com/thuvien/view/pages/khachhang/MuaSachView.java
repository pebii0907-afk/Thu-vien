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
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class MuaSachView extends Application {

    public static class BookPurchaseItem {
        private final String bookCode;
        private final String bookName;
        private final String priceText;
        private String authorName = "Chưa cập nhật";
        private int soldCount = 0;
        private long unitPrice = 0L;

        public BookPurchaseItem(String bookCode, String bookName, String priceText) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.priceText = priceText;
        }

        public BookPurchaseItem(String bookCode, String bookName, String priceText,
                                String authorName, int soldCount, long unitPrice) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.priceText = priceText;
            this.authorName = authorName;
            this.soldCount = soldCount;
            this.unitPrice = unitPrice;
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

        public String getAuthorName() {
            return authorName;
        }

        public int getSoldCount() {
            return soldCount;
        }

        public long getUnitPrice() {
            return unitPrice;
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
    private Consumer<XacNhanMuaSachView> onSelectBookToBuy;
    private Runnable onOpenLichSuMua;

    public void setOnSelectBookToBuy(Consumer<XacNhanMuaSachView> onSelectBookToBuy) {
        this.onSelectBookToBuy = onSelectBookToBuy;
    }

    public void setOnOpenLichSuMua(Runnable onOpenLichSuMua) {
        this.onOpenLichSuMua = onOpenLichSuMua;
    }

    public void setBooks(List<BookPurchaseItem> books) {
        if (books != null) {
            masterBooks.setAll(books);
        } else {
            masterBooks.clear();
        }
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Mua sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // ================= TIÊU ĐỀ TRANG, TÌM KIẾM & NÚT LỊCH SỬ MUA =================
        Label lblPageTitle = new Label("Thư viện");
        lblPageTitle.setLayoutX(24);
        lblPageTitle.setLayoutY(10);
        lblPageTitle.setPrefSize(210, 44);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblPageTitle.setUnderline(true);

        Text txtHomeCrumb = new Text("Trang chủ / ");
        txtHomeCrumb.setFill(Color.web("#9A9393"));
        txtHomeCrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        Text txtBuyCrumb = new Text("Mua sách");
        txtBuyCrumb.setFill(Color.web("#1B4ECE"));
        txtBuyCrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        txtBuyCrumb.setUnderline(true);

        TextFlow breadcrumbFlow = new TextFlow(txtHomeCrumb, txtBuyCrumb);
        breadcrumbFlow.setLayoutX(24);
        breadcrumbFlow.setLayoutY(54);
        breadcrumbFlow.setPrefSize(260, 26);

        Rectangle rectSearchBg = createRect(360, 24, 420, 44, 10, "#E5E7EB", 1.0);

        txtSearch = new TextField();
        txtSearch.setLayoutX(360);
        txtSearch.setLayoutY(24);
        txtSearch.setPrefSize(420, 44);
        txtSearch.setPromptText("Tìm kiếm theo mã hoặc tên sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 16));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #6B7280;" +
            "-fx-padding: 0 14 0 14;"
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

        Rectangle rectAddBuy = createRect(816, 18, 200, 54, 8, "#EAEAEA", 1.0);
        rectAddBuy.setStroke(Color.web("#0E65C8"));
        rectAddBuy.setStrokeWidth(1.0);

        Button btnHistoryBuy = new Button("Lịch sử mua");
        btnHistoryBuy.setLayoutX(816);
        btnHistoryBuy.setLayoutY(18);
        btnHistoryBuy.setPrefSize(200, 54);
        btnHistoryBuy.setAlignment(Pos.CENTER);
        btnHistoryBuy.setTextFill(Color.BLACK);
        btnHistoryBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnHistoryBuy.setUnderline(true);
        btnHistoryBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnHistoryBuy.setOnAction(e -> {
            if (onOpenLichSuMua != null) {
                onOpenLichSuMua.run();
            } else {
                showInfo("Lịch sử mua", "Mở màn hình lịch sử mua sách.");
            }
        });

        // ================= KHUNG BẢNG NỘI DUNG =================
        Rectangle rectContentPanel = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // Các đường kẻ dọc
        Line line21 = createLine(200, 110, 200, 646, "#9A9393", 1.0);
        Line line22 = createLine(740, 110, 740, 646, "#9A9393", 1.0);

        // Các đường kẻ ngang
        Line line24 = createLine(28, 170, 1012, 170, "#9A9393", 1.0);
        Line line25 = createLine(28, 238, 1012, 238, "#9A9393", 1.0);
        Line line26 = createLine(28, 306, 1012, 306, "#9A9393", 1.0);
        Line line28 = createLine(28, 374, 1012, 374, "#9A9393", 1.0);
        Line line27 = createLine(28, 442, 1012, 442, "#9A9393", 1.0);
        Line line29 = createLine(28, 510, 1012, 510, "#9A9393", 1.0);
        Line line30 = createLine(28, 578, 1012, 578, "#9A9393", 1.0);
        Line line31 = createLine(28, 646, 1012, 646, "#9A9393", 1.0);

        // Tiêu đề cột
        Label colCode = createHeaderLabel("Mã sách", 36, 122, 156, 32);
        Label colName = createHeaderLabel("Tên sách", 216, 122, 508, 32);
        Label colPrice = createHeaderLabel("Giá tiền(đ)", 756, 122, 248, 32);

        root.getChildren().addAll(
            lblPageTitle, breadcrumbFlow, rectSearchBg, txtSearch, rectAddBuy, btnHistoryBuy,
            rectContentPanel,
            line21, line22,
            line24, line25, line26, line28, line27, line29, line30, line31,
            colCode, colName, colPrice
        );

        renderBookRows(root);
        return root;
    }

    private void renderBookRows(Pane root) {
        root.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        double[] rowTops = {184, 252, 320, 388, 456, 524, 592};
        int limit = Math.min(filteredBooks.size(), rowTops.length);

        for (int i = 0; i < limit; i++) {
            BookPurchaseItem item = filteredBooks.get(i);
            double y = rowTops[i];

            Label lblCode = new Label(item.getBookCode());
            lblCode.setLayoutX(36);
            lblCode.setLayoutY(y);
            lblCode.setPrefSize(156, 38);
            lblCode.setAlignment(Pos.CENTER);
            lblCode.setTextFill(Color.BLACK);
            lblCode.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
            lblCode.setUnderline(true);

            Label lblName = new Label(item.getBookName());
            lblName.setLayoutX(216);
            lblName.setLayoutY(y);
            lblName.setPrefSize(508, 38);
            lblName.setAlignment(Pos.CENTER);
            lblName.setTextFill(Color.web("#0E65C8"));
            lblName.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
            lblName.setUnderline(true);
            lblName.setStyle("-fx-cursor: hand;");

            lblName.setOnMouseEntered(e -> lblName.setTextFill(Color.web("#1B4ECE")));
            lblName.setOnMouseExited(e -> lblName.setTextFill(Color.web("#0E65C8")));
            lblName.setOnMouseClicked(e -> openXacNhanMua(item, root));

            Label lblPrice = new Label(item.getPriceText());
            lblPrice.setLayoutX(756);
            lblPrice.setLayoutY(y);
            lblPrice.setPrefSize(248, 38);
            lblPrice.setAlignment(Pos.CENTER);
            lblPrice.setTextFill(Color.web("#E81313"));
            lblPrice.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

            Collections.addAll(dynamicRowNodes, lblCode, lblName, lblPrice);
        }

        root.getChildren().addAll(dynamicRowNodes);
    }

    private void openXacNhanMua(BookPurchaseItem item, Pane currentRoot) {
        XacNhanMuaSachView confirmView = new XacNhanMuaSachView(
                item.getBookCode(),
                item.getBookName(),
                item.getAuthorName(),
                item.getSoldCount(),
                item.getUnitPrice()
        );

        if (onSelectBookToBuy != null) {
            onSelectBookToBuy.accept(confirmView);
        } else if (currentRoot.getScene() != null && currentRoot.getScene().getRoot() instanceof Pane rootPane) {
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == currentRoot) {
                rootPane.getChildren().setAll(confirmView.createContent());
                return;
            }
            currentRoot.getChildren().setAll(confirmView.createContent());
        } else {
            showInfo("Xác nhận mua sách", "Mở màn hình xác nhận cho: " + item.getBookName());
        }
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