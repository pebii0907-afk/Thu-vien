package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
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
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1"),
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1"),
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1"),
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1"),
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1"),
        new PersonalBorrowRecord("MS1", "MS1", "MS1", "MS1", "MS1")
    );

    private final FilteredList<PersonalBorrowRecord> filteredRecords = new FilteredList<>(masterRecords, r -> true);
    private final List<Node> dynamicRowNodes = new ArrayList<>();

    private TextField txtSearch;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1465, 920);
        primaryStage.setTitle("Thư viện cá nhân - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 920);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 1: Khung nền lớn
        Rectangle rect1 = createRect(7, -3, 1451, 915, 16, "#D9D9D9", 1.0);

        // Rectangle 8: Khung nền bảng / nội dung
        Rectangle rect8 = createRect(324, 212, 1112, 688, 8, "#F5F5F5", 1.0);

        // Các đường kẻ dọc (Line 34 -> Line 37)
        Line line34 = createLine(473, 397, 475, 900, "#000000", 1.0);
        Line line35 = createLine(736, 397, 739, 875, "#000000", 1.0);
        Line line36 = createLine(955, 397, 958, 875, "#000000", 1.0);
        Line line37 = createLine(1219, 398, 1222, 876, "#000000", 1.0);

        // Các nhãn "MS1" ở hàng cuối (top: 812..817)
        Label lblFooterCode1 = createFooterLabel("MS1", 344, 815);
        Label lblFooterCode2 = createFooterLabel("MS1", 502, 817);
        Label lblFooterCode3 = createFooterLabel("MS1", 754, 815);
        Label lblFooterCode4 = createFooterLabel("MS1", 973, 812);
        Label lblFooterCode5 = createFooterLabel("MS1", 1236, 812);

        // Frame 5: Khối nội dung chính (tọa độ tương đối theo left: 317, top: 82)
        Pane frame5 = new Pane();
        frame5.setLayoutX(317);
        frame5.setLayoutY(82);
        frame5.setPrefSize(1123, 776);

        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(44);
        lblLibrary.setLayoutY(30);
        lblLibrary.setPrefSize(210, 55);
        lblLibrary.setAlignment(Pos.CENTER_LEFT);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblLibrary.setUnderline(true);

        Button btnHome = new Button("Trang chủ");
        btnHome.setLayoutX(69);
        btnHome.setLayoutY(92);
        btnHome.setPrefSize(160, 24);
        btnHome.setAlignment(Pos.CENTER_LEFT);
        btnHome.setTextFill(Color.web("#9A9393"));
        btnHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnHome.setUnderline(true);
        btnHome.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-padding: 0;");

        // Rectangle 9 + Ô tìm kiếm
        Rectangle rect9 = createRect(580, 163, 458, 45, 8, "#D9D9D9", 1.0);

        Label lblSearchHint = new Label("Tìm kiếm");
        lblSearchHint.setLayoutX(570);
        lblSearchHint.setLayoutY(174);
        lblSearchHint.setPrefSize(150, 23);
        lblSearchHint.setAlignment(Pos.CENTER_LEFT);
        lblSearchHint.setTextFill(Color.web("#9A9393"));
        lblSearchHint.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 22));
        lblSearchHint.setUnderline(true);
        lblSearchHint.setMouseTransparent(true);

        txtSearch = new TextField();
        txtSearch.setLayoutX(580);
        txtSearch.setLayoutY(163);
        txtSearch.setPrefSize(458, 45);
        txtSearch.setPromptText("Tìm kiếm theo mã hoặc tên sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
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

        Label lblDividerUnderline = new Label("____________________________________________________________________________________");
        lblDividerUnderline.setLayoutX(0);
        lblDividerUnderline.setLayoutY(193);
        lblDividerUnderline.setPrefSize(1112, 34);
        lblDividerUnderline.setAlignment(Pos.CENTER_LEFT);
        lblDividerUnderline.setTextFill(Color.web("#9A9393"));
        lblDividerUnderline.setFont(Font.font("Inter", FontWeight.LIGHT, 28));
        lblDividerUnderline.setUnderline(true);

        Label lblSectionLibrary = new Label("Thư viện");
        lblSectionLibrary.setLayoutX(34);
        lblSectionLibrary.setLayoutY(155);
        lblSectionLibrary.setPrefSize(245, 65);
        lblSectionLibrary.setAlignment(Pos.CENTER_LEFT);
        lblSectionLibrary.setTextFill(Color.BLACK);
        lblSectionLibrary.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 28));

        Label lblSectionPersonal = new Label("Thư viện cá nhân");
        lblSectionPersonal.setLayoutX(35);
        lblSectionPersonal.setLayoutY(231);
        lblSectionPersonal.setPrefSize(245, 65);
        lblSectionPersonal.setAlignment(Pos.CENTER_LEFT);
        lblSectionPersonal.setTextFill(Color.BLACK);
        lblSectionPersonal.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 28));

        // Tiêu đề các cột bảng
        Label colBookCode = createColumnHeader("Mã sách", 24, 315, 125);
        Label colBookName = createColumnHeader("Tên sách", 179, 315, 234);
        Label colBorrowDate = createColumnHeader("Ngày mượn", 433, 315, 205);
        Label colDueDate = createColumnHeader("Hạn trả", 656, 315, 246);
        Label colStatus = createColumnHeader("Trạng thái", 924, 315, 188);

        // Các đường kẻ ngang (Line 38 -> Line 45)
        Line line38 = createLine(15, 368, 1119, 368, "#000000", 1.0);
        Line line39 = createLine(15, 423, 1119, 423, "#000000", 1.0);
        Line line40 = createLine(15, 482, 1119, 482, "#000000", 1.0);
        Line line41 = createLine(15, 541, 1119, 541, "#000000", 1.0);
        Line line42 = createLine(15, 600, 1119, 600, "#000000", 1.0);
        Line line43 = createLine(15, 664, 1119, 664, "#000000", 1.0);
        Line line44 = createLine(15, 722, 1119, 722, "#000000", 1.0);
        Line line45 = createLine(18, 776, 1122, 776, "#000000", 1.0);

        frame5.getChildren().addAll(
            lblLibrary, btnHome,
            rect9, lblSearchHint, txtSearch,
            lblDividerUnderline, lblSectionLibrary, lblSectionPersonal,
            colBookCode, colBookName, colBorrowDate, colDueDate, colStatus,
            line38, line39, line40, line41, line42, line43, line44, line45
        );

        renderTableRows(frame5);

        root.getChildren().addAll(
            rect1, rect8,
            line34, line35, line36, line37,
            lblFooterCode1, lblFooterCode2, lblFooterCode3, lblFooterCode4, lblFooterCode5,
            frame5
        );

        return root;
    }

    private void renderTableRows(Pane frame5) {
        frame5.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        double[] rowTops = {376, 431, 494, 557, 612, 678};
        int limit = Math.min(filteredRecords.size(), rowTops.length);

        for (int i = 0; i < limit; i++) {
            PersonalBorrowRecord item = filteredRecords.get(i);
            double baseY = rowTops[i];

            Label lblCode = createCellLabel(item.getBookCode(), 27, baseY, 119);
            Label lblName = createCellLabel(item.getBookName(), 185, baseY + 2, 119);
            Label lblBorrow = createCellLabel(item.getBorrowDate(), 437, baseY, 119);
            Label lblDue = createCellLabel(item.getDueDate(), 656, baseY - 3, 119);
            Label lblStatus = createCellLabel(item.getStatus(), 919, baseY - 3, 119);

            dynamicRowNodes.addAll(List.of(lblCode, lblName, lblBorrow, lblDue, lblStatus));
        }

        frame5.getChildren().addAll(dynamicRowNodes);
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
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 45);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.NORMAL, 24));
        return lbl;
    }

    private Label createCellLabel(String text, double x, double y, double width) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(width, 55);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.NORMAL, 32));
        return lbl;
    }

    private Label createFooterLabel(String text, double x, double y) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(119, 55);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.NORMAL, 32));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}