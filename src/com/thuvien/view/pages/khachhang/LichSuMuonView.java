package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LichSuMuonView extends Application {

    private static final String FONT_FAMILY = "Inter";

    public static class BorrowHistoryItem {
        private final String ticketCode;
        private final String bookTitle;
        private final String borrowDate;
        private final String dueDate;
        private final String status;

        public BorrowHistoryItem(String ticketCode, String bookTitle, String borrowDate, String dueDate, String status) {
            this.ticketCode = ticketCode;
            this.bookTitle = bookTitle;
            this.borrowDate = borrowDate;
            this.dueDate = dueDate;
            this.status = status;
        }

        public String getTicketCode() {
            return ticketCode;
        }

        public String getBookTitle() {
            return bookTitle;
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

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1465, 920);
        primaryStage.setTitle("Thư viện - Lịch sử mượn");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 920);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 1: Khung nền chính (#D9D9D9, bo góc 16px)
        Rectangle bgCard = new Rectangle(1451, 915);
        bgCard.setArcWidth(32);
        bgCard.setArcHeight(32);
        bgCard.setFill(Color.web("#D9D9D9"));
        bgCard.relocate(7, -3);

        // Tiêu đề "Thư viện" (in đậm, nghiêng, gạch chân, #1B4ECE)
        Text titleText = createStyledText("Thư viện", 32, FontWeight.BOLD, FontPosture.ITALIC, "#1B4ECE", true);
        titleText.relocate(361, 112);

        // Breadcrumb: "Trang chủ /" (#9A9393, gạch chân)
        Text homeCrumb = createStyledText("Trang chủ /", 20, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        homeCrumb.relocate(386, 174);

        // Breadcrumb: "Quản lý mượn / Lịch sử mượn sách" (#1B4ECE)
        Text historyCrumb = createStyledText("Quản lý mượn / Lịch sử mượn sách", 20, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        historyCrumb.relocate(498, 167);

        // Rectangle 8: Khung nội dung chính (#F5F5F5, bo góc 8px)
        Rectangle contentPanel = new Rectangle(1112, 688);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(324, 212);

        // Tiêu đề "Lịch sử mượn"
        Text historyTitle = createStyledText("Lịch sử mượn", 28, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        historyTitle.relocate(345, 246);

        // Rectangle 9 + Ô nhập "Tìm kiếm"
        TextField searchField = new TextField();
        searchField.setPromptText("Tìm kiếm");
        searchField.setPrefSize(458, 45);
        searchField.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 20));
        searchField.setStyle(
                "-fx-background-color: #D9D9D9;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: #000000;" +
                "-fx-prompt-text-fill: #9A9393;" +
                "-fx-padding: 0 14 0 14;"
        );
        searchField.relocate(897, 245);

        // Đường phân cách ngang dưới thanh tìm kiếm / header
        Line topDivider = new Line(324, 298, 1436, 298);
        topDivider.setStroke(Color.web("#D9D9D9"));
        topDivider.setStrokeWidth(1.5);

        // Bảng "Lịch sử mượn" (5 cột: Mã phiếu, Tên sách, Ngày mượn, Hạn mượn, Trạng thái)
        TableView<BorrowHistoryItem> historyTable = createHistoryTable();
        historyTable.setPrefSize(1080, 490);
        historyTable.relocate(345, 345);

        // Lọc tìm kiếm theo mã phiếu, tên sách hoặc trạng thái
        ObservableList<BorrowHistoryItem> masterData = historyTable.getItems();
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            if (keyword.isEmpty()) {
                historyTable.setItems(masterData);
            } else {
                ObservableList<BorrowHistoryItem> filtered = FXCollections.observableArrayList();
                for (BorrowHistoryItem item : masterData) {
                    if (item.getBookTitle().toLowerCase().contains(keyword)
                            || item.getTicketCode().toLowerCase().contains(keyword)
                            || item.getStatus().toLowerCase().contains(keyword)) {
                        filtered.add(item);
                    }
                }
                historyTable.setItems(filtered);
            }
        });

        root.getChildren().addAll(
                bgCard,
                titleText,
                homeCrumb,
                historyCrumb,
                contentPanel,
                historyTitle,
                searchField,
                topDivider,
                historyTable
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

    private TableView<BorrowHistoryItem> createHistoryTable() {
        TableView<BorrowHistoryItem> table = new TableView<>();
        table.setStyle("-fx-background-color: transparent; -fx-border-color: #D9D9D9;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<BorrowHistoryItem, String> codeCol = new TableColumn<>("Mã phiếu");
        codeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTicketCode()));
        codeCol.setPrefWidth(190);

        TableColumn<BorrowHistoryItem, String> bookCol = new TableColumn<>("Tên sách");
        bookCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookTitle()));
        bookCol.setPrefWidth(310);

        TableColumn<BorrowHistoryItem, String> borrowDateCol = new TableColumn<>("Ngày mượn");
        borrowDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBorrowDate()));
        borrowDateCol.setPrefWidth(185);

        TableColumn<BorrowHistoryItem, String> dueDateCol = new TableColumn<>("Hạn mượn");
        dueDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDueDate()));
        dueDateCol.setPrefWidth(185);

        TableColumn<BorrowHistoryItem, String> statusCol = new TableColumn<>("Trạng thái");
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        statusCol.setPrefWidth(200);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(status);
                    setAlignment(Pos.CENTER);
                    if ("Quá hạn".equalsIgnoreCase(status)) {
                        setTextFill(Color.web("#C62828"));
                    } else if ("Đang mượn".equalsIgnoreCase(status)) {
                        setTextFill(Color.web("#1B4ECE"));
                    } else {
                        setTextFill(Color.BLACK);
                    }
                }
            }
        });

        table.getColumns().addAll(codeCol, bookCol, borrowDateCol, dueDateCol, statusCol);

        ObservableList<BorrowHistoryItem> items = FXCollections.observableArrayList(
                new BorrowHistoryItem("PM001", "Kinh tế chính trị Mác - Lênin", "XX/YY/VVVV", "XX/YY/VVVV", "Đang mượn"),
                new BorrowHistoryItem("PM002", "Chủ nghĩa xã hội khoa học", "XX/YY/VVVV", "XX/YY/VVVV", "Quá hạn"),
                new BorrowHistoryItem("PM003", "Giáo trình triết học", "XX/YY/VVVV", "XX/YY/VVVV", "Đang mượn"),
                new BorrowHistoryItem("PM004", "Lịch sử Đảng Cộng sản Việt Nam", "XX/YY/VVVV", "XX/YY/VVVV", "Đang mượn"),
                new BorrowHistoryItem("PM005", "Tư tưởng Hồ Chí Minh", "XX/YY/VVVV", "XX/YY/VVVV", "Đã trả"),
                new BorrowHistoryItem("PM006", "Kinh tế chính trị Mác - Lênin", "XX/YY/VVVV", "XX/YY/VVVV", "Đã trả"),
                new BorrowHistoryItem("PM007", "Chủ nghĩa xã hội khoa học", "XX/YY/VVVV", "XX/YY/VVVV", "Đã trả"),
                new BorrowHistoryItem("PM008", "Giáo trình triết học", "XX/YY/VVVV", "XX/YY/VVVV", "Đã trả")
        );
        table.setItems(items);
        return table;
    }

    public static void main(String[] args) {
        launch(args);
    }
}