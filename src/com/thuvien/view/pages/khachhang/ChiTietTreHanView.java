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

        Scene scene = new Scene(root, 1465, 920);
        primaryStage.setTitle("Chi tiết trễ hạn - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 920);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 14: Khung nền lớn
        Rectangle rect14 = createRect(299, 81, 1141, 835, 16, "#D9D9D9", 1.0);

        // Tiêu đề "Chi tiết trễ hạn"
        Label lblTitle = new Label("Chi tiết trễ hạn");
        lblTitle.setLayoutX(305);
        lblTitle.setLayoutY(105);
        lblTitle.setPrefSize(376, 43);
        lblTitle.setAlignment(Pos.CENTER_LEFT);
        lblTitle.setTextFill(Color.web("#2952BA"));
        lblTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));

        // Rectangle 16: Khung nền nội dung
        Rectangle rect16 = createRect(315, 175, 1103, 722, 0, "#F5F5F5", 1.0);

        // "Thông tin trễ hạn"
        Label lblSectionOverdue = new Label("Thông tin trễ hạn");
        lblSectionOverdue.setLayoutX(315);
        lblSectionOverdue.setLayoutY(195);
        lblSectionOverdue.setPrefSize(333, 70);
        lblSectionOverdue.setAlignment(Pos.CENTER);
        lblSectionOverdue.setTextFill(Color.BLACK);
        lblSectionOverdue.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 24));

        // ================= CỘT TRÁI (PHIẾU & THỜI GIAN) =================
        Label lblSlipCode = createFieldLabel("Mã phiếu mượn", 359, 283, 276);
        Rectangle rect17 = createRect(414, 326, 330, 38, 8, "#D9D9D9", 1.0);
        txtSlipCode = createInputField(414, 326, 330, 38, "PM001");

        Label lblStaff = createFieldLabel("Nhân viên lập phiếu", 351, 364, 327);
        Rectangle rect18 = createRect(414, 406, 330, 38, 8, "#D9D9D9", 1.0);
        txtStaff = createInputField(414, 406, 330, 38, "Tên nhân viên");

        // Biểu tượng mũi tên "⌵" tại (547, 424)
        Label lblChevron = new Label("⌵");
        lblChevron.setLayoutX(547);
        lblChevron.setLayoutY(424);
        lblChevron.setPrefSize(32, 39);
        lblChevron.setAlignment(Pos.CENTER);
        lblChevron.setTextFill(Color.web("#F5F5F5"));
        lblChevron.setFont(Font.font("Inter", FontWeight.MEDIUM, 32));
        lblChevron.setMouseTransparent(true);

        Label lblBorrowDate = createFieldLabel("Ngày mượn", 373, 451, 190);
        Rectangle rect19 = createRect(414, 500, 330, 38, 8, "#D9D9D9", 1.0);
        txtBorrowDate = createInputField(414, 500, 330, 38, "dd/MM/yyyy");

        Label lblDueDate = createFieldLabel("Hạn trả", 373, 541, 144);
        Rectangle rect20 = createRect(414, 584, 330, 38, 8, "#D9D9D9", 1.0);
        txtDueDate = createInputField(414, 584, 330, 38, "dd/MM/yyyy");

        // ================= CỘT PHẢI (KHÁCH HÀNG) =================
        Label lblCustomerName = createFieldLabel("Tên khách hàng", 872, 289, 297);
        Rectangle rect21 = createRect(930, 323, 337, 38, 8, "#D9D9D9", 1.0);
        txtCustomerName = createInputField(930, 323, 337, 38, "Nhập tên khách hàng");

        Label lblCustomerCode = createFieldLabel("Mã KH", 904, 378, 142);
        Rectangle rect47 = createRect(931, 418, 336, 33, 0, "#D9D9D9", 1.0);
        txtCustomerCode = createInputField(931, 418, 336, 33, "KH01");

        Label lblCustomerPhone = createFieldLabel("SĐT KH", 829, 454, 303);
        Rectangle rect22 = createRect(930, 495, 337, 38, 8, "#D9D9D9", 0.8);
        txtCustomerPhone = createInputField(930, 495, 337, 38, "09********");

        Label lblCustomerIdCard = createFieldLabel("CCCD KH", 861, 546, 252);
        Rectangle rect23 = createRect(930, 583, 337, 38, 8, "#D9D9D9", 1.0);
        txtCustomerIdCard = createInputField(930, 583, 337, 38, "Số CCCD");

        // ================= DANH SÁCH SÁCH MƯỢN =================
        Label lblBookListTitle = new Label("Danh sách sách mượn");
        lblBookListTitle.setLayoutX(368);
        lblBookListTitle.setLayoutY(622);
        lblBookListTitle.setPrefSize(346, 44);
        lblBookListTitle.setAlignment(Pos.CENTER_LEFT);
        lblBookListTitle.setTextFill(Color.BLACK);
        lblBookListTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 24));

        Button btnAddBook = new Button("+ Thêm sách");
        btnAddBook.setLayoutX(1111);
        btnAddBook.setLayoutY(623);
        btnAddBook.setPrefSize(221, 30);
        btnAddBook.setAlignment(Pos.CENTER);
        btnAddBook.setTextFill(Color.web("#2952BA"));
        btnAddBook.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 22));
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
        Label colBookCode = createTableHeader("Mã sách",  464,  668, 167);
        Label colBookName = createTableHeader("Tên sách", 735,  668, 220);
        Label colQuantity = createTableHeader("Số lượng", 1004, 665, 190);
        Label colStatus   = createTableHeader("TT",       1219, 665, 85);

        // Các đường kẻ ngang (Line 1 -> Line 3)
        Line line1 = createHLine(414, 709, 894, "#000000", 1.2);
        Line line2 = createHLine(414, 767, 894, "#000000", 1.2);
        Line line3 = createHLine(414, 825, 894, "#000000", 1.2);

        // Các đường kẻ dọc (Line 4, Line 5, Line 13)
        Line line4  = createVLine(632,  668, 157, "#000000", 1.2);
        Line line5  = createVLine(987,  668, 157, "#000000", 1.2);
        Line line13 = createVLine(1200, 668, 157, "#000000", 1.2);

        // Rectangle 24 + Nút "Lưu" (#0E65C8, bo góc 8px, chữ #F5F5F5)
        Button btnSave = new Button("Lưu");
        btnSave.setLayoutX(778);
        btnSave.setLayoutY(839);
        btnSave.setPrefSize(159, 58);
        btnSave.setAlignment(Pos.CENTER);
        btnSave.setTextFill(Color.web("#F5F5F5"));
        btnSave.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));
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
            rect14, lblTitle, rect16, lblSectionOverdue,
            lblSlipCode, rect17, txtSlipCode,
            lblStaff, rect18, txtStaff, lblChevron,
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

        for (int i = 0; i < borrowedBooks.size(); i++) {
            BorrowedBookItem item = borrowedBooks.get(i);
            double rowY = 709 + i * 58;

            Label lblCode = createTableCell(item.getBookCode(), 414, rowY, 218, 58, Pos.CENTER);
            Label lblName = createTableCell(item.getBookName(), 632, rowY, 355, 58, Pos.CENTER_LEFT);
            Label lblQty  = createTableCell(String.valueOf(item.getQuantity()), 987, rowY, 213, 58, Pos.CENTER);
            Label lblStat = createTableCell(item.getStatusText(), 1200, rowY, 108, 58, Pos.CENTER);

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