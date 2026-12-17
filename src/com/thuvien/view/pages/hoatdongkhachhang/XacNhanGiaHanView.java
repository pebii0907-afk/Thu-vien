package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class XacNhanGiaHanView extends Application {

    private static final String FONT_FAMILY = "Inter";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static class SingleBookRenewal {
        private final String ticketCode;
        private final String bookTitle;
        private final String authorName;
        private final String oldDueDate;
        private String newDueDate;

        public SingleBookRenewal(String ticketCode, String bookTitle, String authorName, String oldDueDate, String newDueDate) {
            this.ticketCode = ticketCode;
            this.bookTitle = bookTitle;
            this.authorName = authorName;
            this.oldDueDate = oldDueDate;
            this.newDueDate = newDueDate;
        }

        public String getTicketCode() { return ticketCode; }
        public String getBookTitle() { return bookTitle; }
        public String getAuthorName() { return authorName; }
        public String getOldDueDate() { return oldDueDate; }
        public String getNewDueDate() { return newDueDate; }
        public void setNewDueDate(String newDueDate) { this.newDueDate = newDueDate; }

        @Override
        public String toString() {
            return ticketCode + " - " + bookTitle;
        }
    }

    private SingleBookRenewal bookItem = new SingleBookRenewal(
            "PM001",
            "Kinh tế chính trị Mác - Lênin",
            "Bộ Giáo dục và Đào tạo",
            "16/12/2026",
            LocalDate.now().plusDays(14).format(DATE_FORMAT)
    );

    private Runnable onCancelToGiaHan;

    public XacNhanGiaHanView() {
    }

    public XacNhanGiaHanView(SingleBookRenewal bookItem) {
        if (bookItem != null) {
            this.bookItem = bookItem;
        }
    }

    public void setOnCancelToGiaHan(Runnable onCancelToGiaHan) {
        this.onCancelToGiaHan = onCancelToGiaHan;
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Thư viện - Xác nhận gia hạn");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        Text titleText = createStyledText("Thư viện", 30, FontWeight.BOLD, FontPosture.ITALIC, "#1B4ECE", true);
        titleText.relocate(24, 10);

        Text prefixCrumb = createStyledText("Trang chủ / Lịch sử mượn / Gia hạn / ", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        prefixCrumb.relocate(24, 54);

        Text currentCrumb = createStyledText("Xác nhận gia hạn", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        currentCrumb.relocate(348, 54);

        Rectangle contentPanel = new Rectangle(1008, 620);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(16, 94);

        Text confirmTitle = createStyledText("Xác nhận gia hạn", 26, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        confirmTitle.relocate(36, 112);

        Line topDivider = new Line(32, 164, 1008, 164);
        topDivider.setStroke(Color.web("#D9D9D9"));
        topDivider.setStrokeWidth(1.5);

        Label lblCode = createSimpleLabel("Mã phiếu: " + bookItem.getTicketCode(), 50, 195);
        Label lblName = createSimpleLabel("Tên sách: " + bookItem.getBookTitle(), 50, 235);
        Label lblOld  = createSimpleLabel("Hạn cũ: " + bookItem.getOldDueDate(), 50, 275);
        Label lblNew  = createSimpleLabel("Hạn mới: " + bookItem.getNewDueDate(), 50, 315);

        Button cancelButton = new Button("Hủy");
        cancelButton.setPrefSize(120, 44);
        cancelButton.setAlignment(Pos.CENTER);
        cancelButton.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 18));
        cancelButton.setStyle("-fx-background-color: #D9D9D9; -fx-text-fill: #000000; -fx-cursor: hand;");
        cancelButton.relocate(50, 380);
        cancelButton.setOnAction(e -> {
            if (onCancelToGiaHan != null) {
                onCancelToGiaHan.run();
            } else if (root.getScene() != null && root.getScene().getRoot() instanceof Pane rootPane) {
                GiaHanView giaHanView = new GiaHanView();
                if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == root) {
                    rootPane.getChildren().setAll(giaHanView.createContent());
                } else {
                    root.getChildren().setAll(giaHanView.createContent());
                }
            }
        });

        Button confirmButton = new Button("Xác nhận");
        confirmButton.setPrefSize(150, 44);
        confirmButton.setAlignment(Pos.CENTER);
        confirmButton.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 18));
        confirmButton.setStyle("-fx-background-color: #2952BA; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        confirmButton.relocate(190, 380);
        confirmButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thành công");
            alert.setHeaderText(null);
            alert.setContentText("Gia hạn thành công sách \"" + bookItem.getBookTitle() + "\" đến " + bookItem.getNewDueDate());
            alert.showAndWait();
        });

        root.getChildren().addAll(
                titleText,
                prefixCrumb,
                currentCrumb,
                contentPanel,
                confirmTitle,
                topDivider,
                lblCode,
                lblName,
                lblOld,
                lblNew,
                cancelButton,
                confirmButton
        );

        return root;
    }

    private Text createStyledText(String content, double size, FontWeight weight, FontPosture posture, String hexColor, boolean underline) {
        Text text = new Text(content);
        text.setFont(Font.font(FONT_FAMILY, weight, posture, size));
        text.setFill(Color.web(hexColor));
        text.setUnderline(underline);
        return text;
    }

    private Label createSimpleLabel(String content, double x, double y) {
        Label lbl = new Label(content);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setFont(Font.font(FONT_FAMILY, FontWeight.MEDIUM, 18));
        lbl.setTextFill(Color.BLACK);
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}