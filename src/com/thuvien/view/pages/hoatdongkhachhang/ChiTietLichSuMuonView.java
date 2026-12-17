package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ChiTietLichSuMuonView extends Application {

    private String ticketCode = "PM001";
    private String bookTitle = "Kinh tế chính trị Mác - Lênin";
    private String borrowDate = "02/12/2026";
    private String dueDate = "16/12/2026";
    private String status = "Đang mượn";
    private Runnable onBack;

    public ChiTietLichSuMuonView() {
    }

    public ChiTietLichSuMuonView(String ticketCode, String bookTitle, String borrowDate, String dueDate, String status) {
        if (ticketCode != null && !ticketCode.isBlank()) this.ticketCode = ticketCode;
        if (bookTitle != null && !bookTitle.isBlank()) this.bookTitle = bookTitle;
        if (borrowDate != null && !borrowDate.isBlank()) this.borrowDate = borrowDate;
        if (dueDate != null && !dueDate.isBlank()) this.dueDate = dueDate;
        if (status != null && !status.isBlank()) this.status = status;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Chi tiết lịch sử mượn - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề "Thư viện"
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(24);
        lblLibrary.setLayoutY(10);
        lblLibrary.setPrefSize(210, 44);
        lblLibrary.setAlignment(Pos.CENTER_LEFT);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblLibrary.setUnderline(true);

        // Breadcrumb: Trang chủ / Lịch sử mượn / Chi tiết
        Label lblHome = new Label("Trang chủ / Lịch sử mượn /");
        lblHome.setLayoutX(24);
        lblHome.setLayoutY(54);
        lblHome.setPrefSize(235, 24);
        lblHome.setAlignment(Pos.CENTER_LEFT);
        lblHome.setTextFill(Color.web("#9A9393"));
        lblHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        lblHome.setUnderline(true);

        Label lblDetailCrumb = new Label("Chi tiết mượn");
        lblDetailCrumb.setLayoutX(260);
        lblDetailCrumb.setLayoutY(54);
        lblDetailCrumb.setPrefSize(180, 24);
        lblDetailCrumb.setAlignment(Pos.CENTER_LEFT);
        lblDetailCrumb.setTextFill(Color.web("#1B4ECE"));
        lblDetailCrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        // Khung nội dung chính (#F5F5F5)
        Rectangle rect8 = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // Tiêu đề bên trong khung
        Label lblSectionTitle = new Label("Chi tiết phiếu mượn");
        lblSectionTitle.setLayoutX(36);
        lblSectionTitle.setLayoutY(106);
        lblSectionTitle.setPrefSize(320, 46);
        lblSectionTitle.setAlignment(Pos.CENTER_LEFT);
        lblSectionTitle.setTextFill(Color.BLACK);
        lblSectionTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 26));

        // Đường kẻ phân cách ngang
        Line divider = new Line(32, 164, 1008, 164);
        divider.setStroke(Color.web("#9A9393"));
        divider.setStrokeWidth(1.5);

        // Khung tóm tắt sách bên trái
        Rectangle rectBookCard = createRect(56, 192, 300, 380, 8, "#D9D9D9", 0.7);

        Label lblBookHeading = new Label("Thông tin sách");
        lblBookHeading.setLayoutX(76);
        lblBookHeading.setLayoutY(212);
        lblBookHeading.setPrefSize(260, 34);
        lblBookHeading.setAlignment(Pos.CENTER_LEFT);
        lblBookHeading.setTextFill(Color.web("#1B4ECE"));
        lblBookHeading.setFont(Font.font("Inter", FontWeight.BOLD, 20));

        Label lblBookNameVal = new Label("Tên sách: " + bookTitle);
        lblBookNameVal.setLayoutX(76);
        lblBookNameVal.setLayoutY(258);
        lblBookNameVal.setPrefSize(260, 72);
        lblBookNameVal.setWrapText(true);
        lblBookNameVal.setAlignment(Pos.TOP_LEFT);
        lblBookNameVal.setTextFill(Color.BLACK);
        lblBookNameVal.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 19));

        Label lblBookDesc = new Label("Mô tả: Giáo trình tham khảo tại thư viện khách hàng.");
        lblBookDesc.setLayoutX(76);
        lblBookDesc.setLayoutY(345);
        lblBookDesc.setPrefSize(260, 72);
        lblBookDesc.setWrapText(true);
        lblBookDesc.setAlignment(Pos.TOP_LEFT);
        lblBookDesc.setTextFill(Color.web("#1F2937"));
        lblBookDesc.setFont(Font.font("Inter", FontWeight.MEDIUM, 17));

        Label lblStatusVal = new Label("Trạng thái: " + status);
        lblStatusVal.setLayoutX(76);
        lblStatusVal.setLayoutY(445);
        lblStatusVal.setPrefSize(260, 40);
        lblStatusVal.setAlignment(Pos.CENTER_LEFT);
        lblStatusVal.setFont(Font.font("Inter", FontWeight.BOLD, 18));
        if ("Quá hạn".equalsIgnoreCase(status) || "Trễ hạn".equalsIgnoreCase(status)) {
            lblStatusVal.setTextFill(Color.web("#C62828"));
        } else if ("Đang mượn".equalsIgnoreCase(status)) {
            lblStatusVal.setTextFill(Color.web("#1B4ECE"));
        } else {
            lblStatusVal.setTextFill(Color.web("#15803D"));
        }

        // Khung thông tin phiếu mượn bên phải
        Rectangle rectInfoBox = createRect(392, 192, 592, 380, 8, "#D9D9D9", 0.55);

        Label lblInfoHeading = new Label("Thông tin phiếu mượn");
        lblInfoHeading.setLayoutX(416);
        lblInfoHeading.setLayoutY(214);
        lblInfoHeading.setPrefSize(400, 36);
        lblInfoHeading.setAlignment(Pos.CENTER_LEFT);
        lblInfoHeading.setTextFill(Color.BLACK);
        lblInfoHeading.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 22));

        Label lblTicketCodeVal = createInfoLabel("Mã phiếu mượn: " + ticketCode, 416, 268);
        Label lblBorrowDateVal = createInfoLabel("Ngày mượn: " + borrowDate, 416, 314);
        Label lblDueDateVal    = createInfoLabel("Hạn trả: " + dueDate, 416, 360);
        Label lblNoteVal       = createInfoLabel("Hình thức: Mượn trực tiếp tại thư viện", 416, 406);

        // Nút "Quay lại"
        Button btnBack = new Button("← Quay lại lịch sử mượn");
        btnBack.setLayoutX(392);
        btnBack.setLayoutY(610);
        btnBack.setPrefSize(268, 52);
        btnBack.setAlignment(Pos.CENTER);
        btnBack.setTextFill(Color.WHITE);
        btnBack.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        btnBack.setStyle("-fx-background-color: #0E65C8; -fx-background-radius: 8; -fx-cursor: hand;");
        btnBack.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        root.getChildren().addAll(
            lblLibrary, lblHome, lblDetailCrumb, rect8,
            lblSectionTitle, divider,
            rectBookCard, lblBookHeading, lblBookNameVal, lblBookDesc, lblStatusVal,
            rectInfoBox, lblInfoHeading, lblTicketCodeVal, lblBorrowDateVal, lblDueDateVal, lblNoteVal,
            btnBack
        );

        return root;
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

    private Label createInfoLabel(String text, double x, double y) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(540, 34);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.MEDIUM, 19));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}