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
import java.util.List;
import java.util.function.Consumer;

public class TrangChuKhachHangView extends Application {

    public static class PersonalBorrowRecord {
        private final String bookCode;
        private final String bookName;
        private final String borrowDate;
        private final String dueDate;
        private final String status;

        public PersonalBorrowRecord(
            String bookCode,
            String bookName,
            String borrowDate,
            String dueDate,
            String status
        ) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.borrowDate = borrowDate;
            this.dueDate = dueDate;
            this.status = status;
        }

        public String getBookCode() {
            return bookCode;
        }

        public String getBookName() {
            return bookName;
        }

        public String getBorrowDate() {
            return borrowDate;
        }

        public String getDueDate() {
            return dueDate;
        }

        public String getStatus() {
            return status;
        }
    }

    private final ObservableList<PersonalBorrowRecord> masterRecords = FXCollections.observableArrayList(
        new PersonalBorrowRecord("S01", "Tin học đại cương", "01/12/2026", "15/12/2026", "Đang mượn"),
        new PersonalBorrowRecord("S02", "Lập trình C++", "03/12/2026", "17/12/2026", "Đang mượn"),
        new PersonalBorrowRecord("S03", "Giải tích 1", "10/11/2026", "24/11/2026", "Đã trả"),
        new PersonalBorrowRecord("S04", "Cơ sở dữ liệu & SQL", "18/11/2026", "02/12/2026", "Trễ hạn"),
        new PersonalBorrowRecord("S05", "Kiến trúc máy tính", "25/11/2026", "09/12/2026", "Đã gia hạn"),
        new PersonalBorrowRecord("S06", "Triết học Mác - Lênin", "05/12/2026", "19/12/2026", "Đang mượn")
    );

    private final FilteredList<PersonalBorrowRecord> filteredRecords = new FilteredList<>(masterRecords, r -> true);
    private final List<Node> dynamicRowNodes = new ArrayList<>();

    private TextField txtSearch;
    private Consumer<PersonalBorrowRecord> onSelectBookDetail;

    public void setOnSelectBookDetail(Consumer<PersonalBorrowRecord> onSelectBookDetail) {
        this.onSelectBookDetail = onSelectBookDetail;
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Thư viện cá nhân - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề & breadcrumb
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(24);
        lblLibrary.setLayoutY(10);
        lblLibrary.setPrefSize(210, 44);
        lblLibrary.setAlignment(Pos.CENTER_LEFT);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblLibrary.setUnderline(true);

        Button btnHome = new Button("Trang chủ");
        btnHome.setLayoutX(24);
        btnHome.setLayoutY(54);
        btnHome.setPrefSize(140, 24);
        btnHome.setAlignment(Pos.CENTER_LEFT);
        btnHome.setTextFill(Color.web("#9A9393"));
        btnHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        btnHome.setUnderline(true);
        btnHome.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-padding: 0;");

        // Khung nền bảng / nội dung
        Rectangle rect8 = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // Khối nội dung chính bên trong card
        Pane frame5 = new Pane();
        frame5.setLayoutX(16);
        frame5.setLayoutY(94);
        frame5.setPrefSize(1008, 620);

        Label lblSectionLibrary = new Label("Thư viện");
        lblSectionLibrary.setLayoutX(20);
        lblSectionLibrary.setLayoutY(14);
        lblSectionLibrary.setPrefSize(240, 38);
        lblSectionLibrary.setAlignment(Pos.CENTER_LEFT);
        lblSectionLibrary.setTextFill(Color.BLACK);
        lblSectionLibrary.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));

        // Ô tìm kiếm
        Rectangle rect9 = createRect(568, 14, 420, 42, 8, "#D9D9D9", 1.0);

        txtSearch = new TextField();
        txtSearch.setLayoutX(568);
        txtSearch.setLayoutY(14);
        txtSearch.setPrefSize(420, 42);
        txtSearch.setPromptText("Tìm kiếm theo mã, tên sách hoặc trạng thái...");
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 16));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 12 0 12;"
        );
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredRecords.setPredicate(item -> {
                if (keyword.isEmpty()) {
                    return true;
                }
                return item.getBookCode().toLowerCase().contains(keyword)
                    || item.getBookName().toLowerCase().contains(keyword)
                    || item.getBorrowDate().toLowerCase().contains(keyword)
                    || item.getDueDate().toLowerCase().contains(keyword)
                    || item.getStatus().toLowerCase().contains(keyword);
            });
            renderTableRows(frame5);
        });

        Line topDivider = createLine(20, 68, 988, 68, "#9A9393", 1.5);

        Label lblSectionPersonal = new Label("Thư viện cá nhân");
        lblSectionPersonal.setLayoutX(20);
        lblSectionPersonal.setLayoutY(78);
        lblSectionPersonal.setPrefSize(260, 38);
        lblSectionPersonal.setAlignment(Pos.CENTER_LEFT);
        lblSectionPersonal.setTextFill(Color.BLACK);
        lblSectionPersonal.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));

        // Tiêu đề các cột bảng (tổng chiều rộng 968px: 20..988)
        Label colBookCode = createColumnHeader("Mã sách", 20, 126, 130);
        Label colBookName = createColumnHeader("Tên sách", 150, 126, 278);
        Label colBorrowDate = createColumnHeader("Ngày mượn", 428, 126, 180);
        Label colDueDate = createColumnHeader("Hạn trả", 608, 126, 180);
        Label colStatus = createColumnHeader("Trạng thái", 788, 126, 200);

        // Các đường kẻ dọc phân cột
        Line line34 = createLine(150, 126, 150, 594, "#D1D5DB", 1.2);
        Line line35 = createLine(428, 126, 428, 594, "#D1D5DB", 1.2);
        Line line36 = createLine(608, 126, 608, 594, "#D1D5DB", 1.2);
        Line line37 = createLine(788, 126, 788, 594, "#D1D5DB", 1.2);

        // Các đường kẻ ngang
        Line line38 = createLine(20, 174, 988, 174, "#9A9393", 1.2);
        Line line39 = createLine(20, 234, 988, 234, "#D1D5DB", 1.2);
        Line line40 = createLine(20, 294, 988, 294, "#D1D5DB", 1.2);
        Line line41 = createLine(20, 354, 988, 354, "#D1D5DB", 1.2);
        Line line42 = createLine(20, 414, 988, 414, "#D1D5DB", 1.2);
        Line line43 = createLine(20, 474, 988, 474, "#D1D5DB", 1.2);
        Line line44 = createLine(20, 534, 988, 534, "#D1D5DB", 1.2);
        Line line45 = createLine(20, 594, 988, 594, "#9A9393", 1.2);

        frame5.getChildren().addAll(
            lblSectionLibrary, rect9, txtSearch,
            topDivider, lblSectionPersonal,
            colBookCode, colBookName, colBorrowDate, colDueDate, colStatus,
            line34, line35, line36, line37,
            line38, line39, line40, line41, line42, line43, line44, line45
        );

        renderTableRows(frame5);

        root.getChildren().addAll(
            lblLibrary, btnHome, rect8, frame5
        );

        return root;
    }

    private void renderTableRows(Pane frame5) {
        frame5.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        double[] rowTops = {180, 240, 300, 360, 420, 480, 540};
        int limit = Math.min(filteredRecords.size(), rowTops.length);

        for (int i = 0; i < limit; i++) {
            PersonalBorrowRecord item = filteredRecords.get(i);
            double baseY = rowTops[i];

            Label lblCode = createCellLabel(item.getBookCode(), 28, baseY, 114);

            Label lblName = createCellLabel(item.getBookName(), 158, baseY, 262);
            lblName.setTextFill(Color.web("#0E65C8"));
            lblName.setUnderline(true);
            lblName.setStyle("-fx-cursor: hand;");
            lblName.setOnMouseEntered(e -> lblName.setTextFill(Color.web("#1B4ECE")));
            lblName.setOnMouseExited(e -> lblName.setTextFill(Color.web("#0E65C8")));
            lblName.setOnMouseClicked(e -> handleBookClick(item, frame5));

            Label lblBorrow = createCellLabel(item.getBorrowDate(), 436, baseY, 164);
            Label lblDue = createCellLabel(item.getDueDate(), 616, baseY, 164);

            Label lblStatus = createCellLabel(item.getStatus(), 796, baseY, 184);
            if ("Trễ hạn".equalsIgnoreCase(item.getStatus())) {
                lblStatus.setTextFill(Color.web("#DC2626"));
            } else if ("Đã trả".equalsIgnoreCase(item.getStatus())) {
                lblStatus.setTextFill(Color.web("#15803D"));
            }

            dynamicRowNodes.addAll(List.of(lblCode, lblName, lblBorrow, lblDue, lblStatus));
        }

        frame5.getChildren().addAll(dynamicRowNodes);
    }

    private void handleBookClick(PersonalBorrowRecord item, Pane frame5) {
        if (onSelectBookDetail != null) {
            onSelectBookDetail.accept(item);
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Chi tiết sách");
            alert.setHeaderText(item.getBookName() + " (" + item.getBookCode() + ")");
            alert.setContentText(
                "Ngày mượn: " + item.getBorrowDate() +
                "\nHạn trả: " + item.getDueDate() +
                "\nTrạng thái: " + item.getStatus()
            );
            alert.showAndWait();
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

    private Label createColumnHeader(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x + 8);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width - 16, 40);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        return lbl;
    }

    private Label createCellLabel(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 48);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.NORMAL, 18));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}