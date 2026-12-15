package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import java.util.List;

public class ChiTietTreHanView extends Application {

    public static class BorrowedBookItem {
        private final String bookCode;
        private final String bookName;
        private final int quantity;
        private final String statusText;

        public BorrowedBookItem(String bookCode, String bookName, int quantity, String statusText) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.quantity = quantity;
            this.statusText = statusText;
        }

        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public int getQuantity() { return quantity; }
        public String getStatusText() { return statusText; }
    }

    private final ObservableList<BorrowedBookItem> borrowedBooks = FXCollections.observableArrayList(
        new BorrowedBookItem("S01", "Tin học đại cương", 3, "Trễ hạn 3 ngày"),
        new BorrowedBookItem("S02", "Lập trình C++", 4, "Trễ hạn 3 ngày")
    );

    private final List<Node> dynamicBookNodes = new ArrayList<>();

    private TextField txtSlipCode;
    private TextField txtStaff;
    private TextField txtBorrowDate;
    private TextField txtDueDate;
    private TextField txtCustomerName;
    private TextField txtCustomerCode;
    private TextField txtCustomerPhone;
    private TextField txtCustomerIdCard;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Chi tiết trễ hạn - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề "Chi tiết trễ hạn"
        Label lblTitle = new Label("Chi tiết trễ hạn");
        lblTitle.setLayoutX(24);
        lblTitle.setLayoutY(10);
        lblTitle.setPrefSize(380, 42);
        lblTitle.setAlignment(Pos.CENTER_LEFT);
        lblTitle.setTextFill(Color.web("#2952BA"));
        lblTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));

        // Khung nền nội dung
        Rectangle rect16 = createRect(16, 62, 1008, 654, 8, "#F5F5F5", 1.0);

        // "Thông tin trễ hạn"
        Label lblSectionOverdue = new Label("Thông tin trễ hạn");
        lblSectionOverdue.setLayoutX(36);
        lblSectionOverdue.setLayoutY(74);
        lblSectionOverdue.setPrefSize(300, 36);
        lblSectionOverdue.setAlignment(Pos.CENTER_LEFT);
        lblSectionOverdue.setTextFill(Color.BLACK);
        lblSectionOverdue.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 22));

        // ================= CỘT TRÁI (PHIẾU & THỜI GIAN) =================
        Label lblSlipCode = createFieldLabel("Mã phiếu mượn", 36, 120, 220);
        Rectangle rect17 = createRect(36, 152, 430, 34, 8, "#D9D9D9", 1.0);
        txtSlipCode = createInputField(36, 152, 430, 34, "PM001");

        Label lblStaff = createFieldLabel("Nhân viên lập phiếu", 36, 192, 240);
        Rectangle rect18 = createRect(36, 224, 430, 34, 8, "#D9D9D9", 1.0);
        txtStaff = createInputField(36, 224, 430, 34, "Tên nhân viên");

        Label lblBorrowDate = createFieldLabel("Ngày mượn", 36, 264, 200);
        Rectangle rect19 = createRect(36, 296, 430, 34, 8, "#D9D9D9", 1.0);
        txtBorrowDate = createInputField(36, 296, 430, 34, "dd/MM/yyyy");

        Label lblDueDate = createFieldLabel("Hạn trả", 36, 336, 200);
        Rectangle rect20 = createRect(36, 368, 430, 34, 8, "#D9D9D9", 1.0);
        txtDueDate = createInputField(36, 368, 430, 34, "dd/MM/yyyy");

        // ================= CỘT PHẢI (KHÁCH HÀNG) =================
        Label lblCustomerName = createFieldLabel("Tên khách hàng", 554, 120, 240);
        Rectangle rect21 = createRect(554, 152, 430, 34, 8, "#D9D9D9", 1.0);
        txtCustomerName = createInputField(554, 152, 430, 34, "Nhập tên khách hàng");

        Label lblCustomerCode = createFieldLabel("Mã KH", 554, 192, 200);
        Rectangle rect47 = createRect(554, 224, 430, 34, 8, "#D9D9D9", 1.0);
        txtCustomerCode = createInputField(554, 224, 430, 34, "KH01");

        Label lblCustomerPhone = createFieldLabel("SĐT KH", 554, 264, 200);
        Rectangle rect22 = createRect(554, 296, 430, 34, 8, "#D9D9D9", 0.8);
        txtCustomerPhone = createInputField(554, 296, 430, 34, "09********");

        Label lblCustomerIdCard = createFieldLabel("CCCD KH", 554, 336, 200);
        Rectangle rect23 = createRect(554, 368, 430, 34, 8, "#D9D9D9", 1.0);
        txtCustomerIdCard = createInputField(554, 368, 430, 34, "Số CCCD");

        // ================= DANH SÁCH SÁCH MƯỢN =================
        Label lblBookListTitle = new Label("Danh sách sách mượn");
        lblBookListTitle.setLayoutX(36);
        lblBookListTitle.setLayoutY(416);
        lblBookListTitle.setPrefSize(320, 36);
        lblBookListTitle.setAlignment(Pos.CENTER_LEFT);
        lblBookListTitle.setTextFill(Color.BLACK);
        lblBookListTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 22));

        Button btnAddBook = new Button("+ Thêm sách");
        btnAddBook.setLayoutX(784);
        btnAddBook.setLayoutY(418);
        btnAddBook.setPrefSize(200, 32);
        btnAddBook.setAlignment(Pos.CENTER_RIGHT);
        btnAddBook.setTextFill(Color.web("#2952BA"));
        btnAddBook.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnAddBook.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-padding: 0;");
        btnAddBook.setOnAction(e -> {
            int nextIdx = borrowedBooks.size() + 1;
            borrowedBooks.add(new BorrowedBookItem(
                String.format("S%02d", nextIdx),
                "Sách bổ sung " + nextIdx,
                1,
                "Trễ hạn 1 ngày"
            ));
            renderBorrowedBooks(root);
        });

        // Tiêu đề các cột bảng sách mượn
        Label colBookCode = createTableHeader("Mã sách",  36,  458, 160);
        Label colBookName = createTableHeader("Tên sách", 196, 458, 420);
        Label colQuantity = createTableHeader("Số lượng", 616, 458, 160);
        Label colStatus   = createTableHeader("TT",       776, 458, 208);

        // Các đường kẻ ngang (Line 1 -> Line 3)
        Line line1 = createHLine(36, 496, 948, "#000000", 1.2);
        Line line2 = createHLine(36, 548, 948, "#000000", 1.2);
        Line line3 = createHLine(36, 600, 948, "#000000", 1.2);

        // Các đường kẻ dọc (Line 4, Line 5, Line 13)
        Line line4  = createVLine(196, 458, 142, "#000000", 1.2);
        Line line5  = createVLine(616, 458, 142, "#000000", 1.2);
        Line line13 = createVLine(776, 458, 142, "#000000", 1.2);

        // Nút "Lưu"
        Button btnSave = new Button("Lưu");
        btnSave.setLayoutX(440);
        btnSave.setLayoutY(644);
        btnSave.setPrefSize(160, 50);
        btnSave.setAlignment(Pos.CENTER);
        btnSave.setTextFill(Color.web("#F5F5F5"));
        btnSave.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 22));
        btnSave.setStyle("-fx-background-color: #0E65C8; -fx-background-radius: 8; -fx-cursor: hand;");
        btnSave.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Lưu chi tiết trễ hạn");
            alert.setHeaderText(null);
            alert.setContentText(
                "Đã lưu phiếu: " + txtSlipCode.getText().trim() +
                " | Khách hàng: " + txtCustomerName.getText().trim() +
                " (" + txtCustomerCode.getText().trim() + ")"
            );
            alert.showAndWait();
        });

        root.getChildren().addAll(
            lblTitle, rect16, lblSectionOverdue,
            lblSlipCode, rect17, txtSlipCode,
            lblStaff, rect18, txtStaff,
            lblBorrowDate, rect19, txtBorrowDate,
            lblDueDate, rect20, txtDueDate,
            lblCustomerName, rect21, txtCustomerName,
            lblCustomerCode, rect47, txtCustomerCode,
            lblCustomerPhone, rect22, txtCustomerPhone,
            lblCustomerIdCard, rect23, txtCustomerIdCard,
            lblBookListTitle, btnAddBook,
            colBookCode, colBookName, colQuantity, colStatus,
            line1, line2, line3, line4, line5, line13,
            btnSave
        );

        renderBorrowedBooks(root);

        return root;
    }

    private void renderBorrowedBooks(Pane root) {
        root.getChildren().removeAll(dynamicBookNodes);
        dynamicBookNodes.clear();

        int limit = Math.min(borrowedBooks.size(), 2);
        for (int i = 0; i < limit; i++) {
            BorrowedBookItem item = borrowedBooks.get(i);
            double rowY = 496 + i * 52;

            Label lblCode = createTableCell(item.getBookCode(), 36, rowY, 160, 52, Pos.CENTER);
            Label lblName = createTableCell(item.getBookName(), 196, rowY, 420, 52, Pos.CENTER_LEFT);
            Label lblQty  = createTableCell(String.valueOf(item.getQuantity()), 616, rowY, 160, 52, Pos.CENTER);
            Label lblStat = createTableCell(item.getStatusText(), 776, rowY, 208, 52, Pos.CENTER);

            dynamicBookNodes.add(lblCode);
            dynamicBookNodes.add(lblName);
            dynamicBookNodes.add(lblQty);
            dynamicBookNodes.add(lblStat);
        }

        root.getChildren().addAll(dynamicBookNodes);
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

    private Label createFieldLabel(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 35);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
        return lbl;
    }

    private TextField createInputField(double x, double y, double width, double height, String promptText) {
        TextField tf = new TextField();
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(width, height);
        tf.setPromptText(promptText);
        tf.setFont(Font.font("Inter", FontWeight.NORMAL, 18));
        tf.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 12 0 12;"
        );
        return tf;
    }

    private Label createTableHeader(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 35);
        lbl.setAlignment(Pos.CENTER);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        return lbl;
    }

    private Label createTableCell(String text, double x, double y, double width, double height, Pos alignment) {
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