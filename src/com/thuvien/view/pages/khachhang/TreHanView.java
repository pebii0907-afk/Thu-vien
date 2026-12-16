package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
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
import java.util.List;

public class TreHanView extends Application {

    public static class BorrowRow {
        private final String customerCode;
        private final String bookCode;
        private final String bookName;
        private final int quantity;
        private final String status;

        public BorrowRow(String customerCode, String bookCode, String bookName, int quantity, String status) {
            this.customerCode = customerCode;
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.quantity = quantity;
            this.status = status;
        }

        public String getCustomerCode() { return customerCode; }
        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public int getQuantity() { return quantity; }
        public String getStatus() { return status; }
    }

    private final ObservableList<BorrowRow> masterData = FXCollections.observableArrayList(
        new BorrowRow("KH01", "S01", "Tin học đại cương", 10, "Trễ hạn"),
        new BorrowRow("",     "S02", "Lập trình C++", 20, "Trễ hạn"),
        new BorrowRow("KH02", "S03", "Giải tích 1", 10, "Trễ hạn"),
        new BorrowRow("",     "S04", "Giải tích 2", 15, "Trễ hạn")
    );

    private final List<javafx.scene.Node> dynamicRowNodes = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1465, 920);
        primaryStage.setTitle("Quản lý mượn / Trễ hạn - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 920);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 1: Khung nền lớn
        Rectangle rect1 = createRect(7, -3, 1451, 915, 16, "#D9D9D9", 1.0);

        // "Thư viện"
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(361);
        lblLibrary.setLayoutY(112);
        lblLibrary.setPrefSize(210, 55);
        lblLibrary.setAlignment(Pos.CENTER);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblLibrary.setUnderline(true);

        // "Trang chủ /"
        Label lblHome = new Label("Trang chủ /");
        lblHome.setLayoutX(317);
        lblHome.setLayoutY(167);
        lblHome.setPrefSize(160, 24);
        lblHome.setAlignment(Pos.CENTER_LEFT);
        lblHome.setTextFill(Color.web("#9A9393"));
        lblHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblHome.setUnderline(true);

        // "Quản lý mượn"
        Label lblBorrowMgmt = new Label("Quản lý mượn");
        lblBorrowMgmt.setLayoutX(407);
        lblBorrowMgmt.setLayoutY(160);
        lblBorrowMgmt.setPrefSize(239, 28);
        lblBorrowMgmt.setAlignment(Pos.CENTER_LEFT);
        lblBorrowMgmt.setTextFill(Color.web("#1B4ECE"));
        lblBorrowMgmt.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Rectangle 7 + Nút "+ Thêm phiếu"
        Rectangle rect7 = createRect(1185, 143, 235, 67, 8, "#EAEAEA", 1.0);
        rect7.setStroke(Color.web("#0E65C8"));
        rect7.setStrokeWidth(1);

        Button btnAddSlip = new Button("+ Thêm phiếu");
        btnAddSlip.setLayoutX(1185);
        btnAddSlip.setLayoutY(143);
        btnAddSlip.setPrefSize(235, 67);
        btnAddSlip.setAlignment(Pos.CENTER);
        btnAddSlip.setTextFill(Color.BLACK);
        btnAddSlip.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
        btnAddSlip.setUnderline(true);
        btnAddSlip.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnAddSlip.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thêm phiếu mượn");
            alert.setHeaderText(null);
            alert.setContentText("Mở form tạo phiếu mượn mới.");
            alert.showAndWait();
        });

        // Rectangle 8: Khung danh sách chính
        Rectangle rect8 = createRect(338, 215, 1079, 686, 8, "#F5F5F5", 1.0);

        // "Danh sách"
        Label lblListTitle = new Label("Danh sách");
        lblListTitle.setLayoutX(361);
        lblListTitle.setLayoutY(233);
        lblListTitle.setPrefSize(236, 65);
        lblListTitle.setAlignment(Pos.CENTER_LEFT);
        lblListTitle.setTextFill(Color.BLACK);
        lblListTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 28));
        lblListTitle.setUnderline(true);

        // Rectangle 9 + Ô tìm kiếm
        Rectangle rect9 = createRect(897, 245, 458, 45, 8, "#D9D9D9", 1.0);
        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm");
        txtSearch.setLayoutX(897);
        txtSearch.setLayoutY(245);
        txtSearch.setPrefSize(458, 45);
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #9A9393;" +
            "-fx-padding: 0 12 0 12;"
        );

        // Đường kẻ phân cách ngang dưới thanh tìm kiếm
        Line topDivider = createHLine(338, 309, 1079, "#9A9393", 1.5);

        // Tiêu đề các cột bảng
        Label colCustomer = createHeaderLabel("Mã khách", 375, 343, 127);
        Label colBookCode = createHeaderLabel("Mã sách", 484, 343, 193);
        Label colBookName = createHeaderLabel("Tên sách", 750, 343, 240);
        Label colQuantity = createHeaderLabel("Số lượng", 1014, 343, 159);
        Label colStatus   = createHeaderLabel("Trạng thái", 1207, 343, 159);

        // Các đường kẻ ngang (Line 1 -> Line 6 và Line 8)
        Line line1 = createHLine(376, 388, 1024, "#D9D9D9", 1.5);
        Line line2 = createHLine(376, 444, 1024, "#D9D9D9", 1.5);
        Line line3 = createHLine(375, 507, 1024, "#D9D9D9", 1.5);
        Line line4 = createHLine(376, 570, 1024, "#D9D9D9", 1.5);
        Line line5 = createHLine(376, 633, 1024, "#D9D9D9", 1.5);
        Line line6 = createHLine(376, 696, 1024, "#D9D9D9", 1.5);
        Line line8 = createHLine(376, 822, 1024, "#D9D9D9", 1.5);

        // Các đường kẻ dọc phân cách cột (Line 9 -> Line 12)
        Line line9  = createVLine(509,  347, 566, "#D9D9D9", 1.5);
        Line line10 = createVLine(692,  345, 566, "#D9D9D9", 1.5);
        Line line11 = createVLine(995,  345, 566, "#D9D9D9", 1.5);
        Line line12 = createVLine(1190, 345, 566, "#D9D9D9", 1.5);

        FilteredList<BorrowRow> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredData.setPredicate(row -> {
                if (keyword.isEmpty()) {
                    return true;
                }
                return row.getCustomerCode().toLowerCase().contains(keyword)
                        || row.getBookCode().toLowerCase().contains(keyword)
                        || row.getBookName().toLowerCase().contains(keyword)
                        || row.getStatus().toLowerCase().contains(keyword);
            });
            renderRows(root, filteredData);
        });

        root.getChildren().addAll(
            rect1, lblLibrary, lblHome, lblBorrowMgmt, rect7, btnAddSlip,
            rect8, lblListTitle, rect9, txtSearch, topDivider,
            colCustomer, colBookCode, colBookName, colQuantity, colStatus,
            line1, line2, line3, line4, line5, line6, line8,
            line9, line10, line11, line12
        );

        renderRows(root, filteredData);

        return root;
    }

    private void renderRows(Pane root, ObservableList<BorrowRow> rows) {
        root.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        for (int i = 0; i < rows.size(); i++) {
            BorrowRow row = rows.get(i);
            double rowY = 388 + i * 60;

            Label lblCustomer = createCellLabel(row.getCustomerCode(), 376, rowY, 133, 56, Pos.CENTER);
            Label lblBookCode = createCellLabel(row.getBookCode(), 509, rowY, 183, 56, Pos.CENTER);
            Label lblBookName = createCellLabel(row.getBookName(), 692, rowY, 303, 56, Pos.CENTER_LEFT);
            Label lblQty      = createCellLabel(String.valueOf(row.getQuantity()), 995, rowY, 195, 56, Pos.CENTER);
            Label lblStatus   = createCellLabel(row.getStatus(), 1190, rowY, 210, 56, Pos.CENTER);

            dynamicRowNodes.add(lblCustomer);
            dynamicRowNodes.add(lblBookCode);
            dynamicRowNodes.add(lblBookName);
            dynamicRowNodes.add(lblQty);
            dynamicRowNodes.add(lblStatus);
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

    private Label createHeaderLabel(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 35);
        lbl.setAlignment(Pos.CENTER);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        return lbl;
    }

    private Label createCellLabel(String text, double x, double y, double width, double height, Pos alignment) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x + 8);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width - 16, height);
        lbl.setAlignment(alignment);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.NORMAL, 18));
        return lbl;
    }

    private Line createHLine(double x, double y, double width, String hexColor, double strokeWidth) {
        Line line = new Line(x, y, x + width, y);
        line.setStroke(Color.web(hexColor));
        line.setStrokeWidth(strokeWidth);
        return line;
    }

    private Line createVLine(double x, double y, double height, String hexColor, double strokeWidth) {
        Line line = new Line(x, y, x, y + height);
        line.setStroke(Color.web(hexColor));
        line.setStrokeWidth(strokeWidth);
        return line;
    }

    public static void main(String[] args) {
        launch(args);
    }
}