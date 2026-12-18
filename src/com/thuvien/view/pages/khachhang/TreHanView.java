package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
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

public class TreHanView extends Application {

    public static class OverdueItem {
        private final String ticketCode;
        private final String bookCode;
        private final String bookName;
        private final int quantity;
        private final String status;
        private final String penaltyNote;

        public OverdueItem(
            String ticketCode,
            String bookCode,
            String bookName,
            int quantity,
            String status,
            String penaltyNote
        ) {
            this.ticketCode = ticketCode;
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.quantity = quantity;
            this.status = status;
            this.penaltyNote = penaltyNote;
        }

        public String getTicketCode() { return ticketCode; }
        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public int getQuantity() { return quantity; }
        public String getStatus() { return status; }
        public String getPenaltyNote() { return penaltyNote; }
    }

    private final ObservableList<OverdueItem> masterData = FXCollections.observableArrayList(
        new OverdueItem("PM001", "S01", "Tin học đại cương", 10, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
        new OverdueItem("PM002", "S02", "Lập trình C++", 20, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
        new OverdueItem("PM003", "S03", "Giải tích 1", 10, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
        new OverdueItem("PM004", "S04", "Giải tích 2", 15, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày")
    );

    private final List<Node> dynamicRowNodes = new ArrayList<>();
    private Consumer<OverdueItem> onSelectOverdueBook;

    public void setOnSelectOverdueBook(Consumer<OverdueItem> onSelectOverdueBook) {
        this.onSelectOverdueBook = onSelectOverdueBook;
    }

    public void setOverdueItems(List<OverdueItem> items) {
        if (items != null) {
            masterData.setAll(items);
        } else {
            masterData.clear();
        }
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Trễ hạn - Khách hàng");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // "Thư viện"
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(24);
        lblLibrary.setLayoutY(10);
        lblLibrary.setPrefSize(210, 44);
        lblLibrary.setAlignment(Pos.CENTER_LEFT);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblLibrary.setUnderline(true);

        // "Trang chủ /"
        Label lblHome = new Label("Trang chủ /");
        lblHome.setLayoutX(24);
        lblHome.setLayoutY(54);
        lblHome.setPrefSize(112, 24);
        lblHome.setAlignment(Pos.CENTER_LEFT);
        lblHome.setTextFill(Color.web("#9A9393"));
        lblHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        lblHome.setUnderline(true);

        // "Trễ hạn"
        Label lblOverdueCrumb = new Label("Trễ hạn");
        lblOverdueCrumb.setLayoutX(136);
        lblOverdueCrumb.setLayoutY(54);
        lblOverdueCrumb.setPrefSize(220, 24);
        lblOverdueCrumb.setAlignment(Pos.CENTER_LEFT);
        lblOverdueCrumb.setTextFill(Color.web("#1B4ECE"));
        lblOverdueCrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        // Khung danh sách chính
        Rectangle rect8 = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // "Danh sách trễ hạn"
        Label lblListTitle = new Label("Danh sách trễ hạn");
        lblListTitle.setLayoutX(36);
        lblListTitle.setLayoutY(108);
        lblListTitle.setPrefSize(280, 42);
        lblListTitle.setAlignment(Pos.CENTER_LEFT);
        lblListTitle.setTextFill(Color.BLACK);
        lblListTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 26));
        lblListTitle.setUnderline(true);

        // Ô tìm kiếm
        Rectangle rect9 = createRect(584, 108, 420, 42, 8, "#D9D9D9", 1.0);
        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm mã phiếu, mã hoặc tên sách...");
        txtSearch.setLayoutX(584);
        txtSearch.setLayoutY(108);
        txtSearch.setPrefSize(420, 42);
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 16));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 12 0 12;"
        );

        // Đường kẻ phân cách ngang dưới thanh tìm kiếm
        Line topDivider = createHLine(32, 164, 976, "#9A9393", 1.5);

        // Tiêu đề các cột bảng (góc nhìn khách hàng: Mã phiếu | Mã sách | Tên sách | Số lượng | Trạng thái)
        Label colTicket   = createHeaderLabel("Mã phiếu",  36,  184, 130);
        Label colBookCode = createHeaderLabel("Mã sách",   166, 184, 150);
        Label colBookName = createHeaderLabel("Tên sách",  316, 184, 330);
        Label colQuantity = createHeaderLabel("Số lượng",  646, 184, 160);
        Label colStatus   = createHeaderLabel("Trạng thái", 806, 184, 198);

        // Các đường kẻ ngang
        Line line1 = createHLine(36, 224, 968, "#D9D9D9", 1.5);
        Line line2 = createHLine(36, 284, 968, "#D9D9D9", 1.5);
        Line line3 = createHLine(36, 344, 968, "#D9D9D9", 1.5);
        Line line4 = createHLine(36, 404, 968, "#D9D9D9", 1.5);
        Line line5 = createHLine(36, 464, 968, "#D9D9D9", 1.5);
        Line line6 = createHLine(36, 524, 968, "#D9D9D9", 1.5);
        Line line8 = createHLine(36, 644, 968, "#D9D9D9", 1.5);

        // Các đường kẻ dọc phân cách cột
        Line line9  = createVLine(166, 184, 460, "#D9D9D9", 1.5);
        Line line10 = createVLine(316, 184, 460, "#D9D9D9", 1.5);
        Line line11 = createVLine(646, 184, 460, "#D9D9D9", 1.5);
        Line line12 = createVLine(806, 184, 460, "#D9D9D9", 1.5);

        FilteredList<OverdueItem> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredData.setPredicate(row -> {
                if (keyword.isEmpty()) {
                    return true;
                }
                return row.getTicketCode().toLowerCase().contains(keyword)
                        || row.getBookCode().toLowerCase().contains(keyword)
                        || row.getBookName().toLowerCase().contains(keyword)
                        || row.getStatus().toLowerCase().contains(keyword);
            });
            renderRows(root, filteredData);
        });

        root.getChildren().addAll(
            lblLibrary, lblHome, lblOverdueCrumb,
            rect8, lblListTitle, rect9, txtSearch, topDivider,
            colTicket, colBookCode, colBookName, colQuantity, colStatus,
            line1, line2, line3, line4, line5, line6, line8,
            line9, line10, line11, line12
        );

        renderRows(root, filteredData);

        return root;
    }

    private void renderRows(Pane root, ObservableList<OverdueItem> rows) {
        root.getChildren().removeAll(dynamicRowNodes);
        dynamicRowNodes.clear();

        int limit = Math.min(rows.size(), 7);
        for (int i = 0; i < limit; i++) {
            OverdueItem row = rows.get(i);
            double rowY = 224 + i * 60;

            Label lblTicket   = createCellLabel(row.getTicketCode(), 36, rowY, 130, 56, Pos.CENTER);
            Label lblBookCode = createCellLabel(row.getBookCode(), 166, rowY, 150, 56, Pos.CENTER);

            Label lblBookName = createCellLabel(row.getBookName(), 316, rowY, 330, 56, Pos.CENTER_LEFT);
            lblBookName.setTextFill(Color.web("#0E65C8"));
            lblBookName.setUnderline(true);
            lblBookName.setStyle("-fx-cursor: hand;");
            lblBookName.setOnMouseEntered(e -> lblBookName.setTextFill(Color.web("#1B4ECE")));
            lblBookName.setOnMouseExited(e -> lblBookName.setTextFill(Color.web("#0E65C8")));
            lblBookName.setOnMouseClicked(e -> handleOverdueBookClick(row));

            Label lblQty = createCellLabel(String.valueOf(row.getQuantity()), 646, rowY, 160, 56, Pos.CENTER);

            Label lblStatus = createCellLabel(row.getStatus(), 806, rowY, 198, 56, Pos.CENTER);
            lblStatus.setTextFill(Color.web("#DC2626"));
            lblStatus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

            dynamicRowNodes.add(lblTicket);
            dynamicRowNodes.add(lblBookCode);
            dynamicRowNodes.add(lblBookName);
            dynamicRowNodes.add(lblQty);
            dynamicRowNodes.add(lblStatus);
        }

        root.getChildren().addAll(dynamicRowNodes);
    }

    private void handleOverdueBookClick(OverdueItem item) {
        if (onSelectOverdueBook != null) {
            onSelectOverdueBook.accept(item);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Cảnh báo sách trễ hạn");
            alert.setHeaderText("Sách \"" + item.getBookName() + "\" (" + item.getBookCode() + ") đang trễ hạn");
            alert.setContentText(
                "Mã phiếu: " + item.getTicketCode() +
                "\nTrạng thái: " + item.getStatus() +
                "\nHạn chế áp dụng: Không còn quyền gia hạn trực tuyến hoặc mượn thêm sách mới cho đến khi hoàn tất trả sách/thanh toán phí phạt." +
                "\nGhi chú: " + item.getPenaltyNote()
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