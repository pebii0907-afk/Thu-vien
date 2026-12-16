package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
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

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class XacNhanGiaHanView extends Application {

    private static final String FONT_FAMILY = "Inter";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static class BorrowTicketItem {
        private final String ticketCode;
        private final String bookTitle;
        private final String oldDueDate;
        private final SimpleStringProperty newDueDate;

        public BorrowTicketItem(String ticketCode, String bookTitle, String oldDueDate, String newDueDate) {
            this.ticketCode = ticketCode;
            this.bookTitle = bookTitle;
            this.oldDueDate = oldDueDate;
            this.newDueDate = new SimpleStringProperty(newDueDate);
        }

        public String getTicketCode() {
            return ticketCode;
        }

        public String getBookTitle() {
            return bookTitle;
        }

        public String getOldDueDate() {
            return oldDueDate;
        }

        public String getNewDueDate() {
            return newDueDate.get();
        }

        public SimpleStringProperty newDueDateProperty() {
            return newDueDate;
        }

        public void setNewDueDate(String date) {
            this.newDueDate.set(date);
        }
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

        // Tiêu đề "Thư viện"
        Text titleText = createStyledText("Thư viện", 30, FontWeight.BOLD, FontPosture.ITALIC, "#1B4ECE", true);
        titleText.relocate(24, 10);

        // Breadcrumb điều hướng
        Text homeCrumb = createStyledText("Trang chủ /", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        homeCrumb.relocate(24, 54);

        Text historyCrumb = createStyledText("Quản lý mượn / Lịch sử mượn sách /", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        historyCrumb.relocate(128, 54);

        Text detailCrumb = createStyledText("Chi tiết / Gia hạn", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        detailCrumb.relocate(438, 54);

        // Khung nội dung chính (#F5F5F5, bo góc 8px)
        Rectangle contentPanel = new Rectangle(1008, 620);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(16, 94);

        // Tiêu đề "Xác nhận gia hạn"
        Text confirmTitle = createStyledText("Xác nhận gia hạn", 26, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        confirmTitle.relocate(36, 112);

        // Ô nhập "Tìm kiếm"
        TextField searchField = new TextField();
        searchField.setPromptText("Tìm kiếm");
        searchField.setPrefSize(420, 42);
        searchField.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 18));
        searchField.setStyle(
                "-fx-background-color: #D9D9D9;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: #000000;" +
                "-fx-prompt-text-fill: #757575;" +
                "-fx-padding: 0 14 0 14;"
        );
        searchField.relocate(584, 108);

        // Đường phân cách ngang dưới header
        Line topDivider = new Line(32, 164, 1008, 164);
        topDivider.setStroke(Color.web("#D9D9D9"));
        topDivider.setStrokeWidth(1.5);

        // Tiêu đề "Thông tin phiếu mượn"
        Text ticketInfoTitle = createStyledText("Thông tin phiếu mượn", 24, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        ticketInfoTitle.relocate(36, 184);

        // Bảng "Thông tin phiếu mượn"
        TableView<BorrowTicketItem> ticketTable = createTicketTable();
        ticketTable.setPrefSize(968, 360);
        ticketTable.relocate(36, 228);

        // Lọc tìm kiếm theo mã phiếu hoặc tên sách
        ObservableList<BorrowTicketItem> masterData = ticketTable.getItems();
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            if (keyword.isEmpty()) {
                ticketTable.setItems(masterData);
            } else {
                ObservableList<BorrowTicketItem> filtered = FXCollections.observableArrayList();
                for (BorrowTicketItem item : masterData) {
                    if (item.getBookTitle().toLowerCase().contains(keyword)
                            || item.getTicketCode().toLowerCase().contains(keyword)) {
                        filtered.add(item);
                    }
                }
                ticketTable.setItems(filtered);
            }
        });

        // Nút "Hủy"
        Button cancelButton = new Button("Hủy");
        cancelButton.setPrefSize(140, 56);
        cancelButton.setAlignment(Pos.CENTER);
        cancelButton.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 22));
        cancelButton.setStyle(
                "-fx-background-color: #9CA3AF;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-cursor: hand;"
        );
        cancelButton.relocate(626, 622);
        cancelButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Hủy thao tác");
            alert.setHeaderText(null);
            alert.setContentText("Đã hủy xác nhận gia hạn.");
            alert.showAndWait();
        });

        // Nút "Xác nhận"
        Button confirmButton = new Button("Xác nhận");
        confirmButton.setPrefSize(218, 56);
        confirmButton.setAlignment(Pos.CENTER);
        confirmButton.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 22));
        confirmButton.setStyle(
                "-fx-background-color: #2952BA;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-cursor: hand;"
        );
        confirmButton.relocate(786, 622);
        confirmButton.setOnAction(e -> {
            String nextDate = LocalDate.now().plusDays(14).format(DATE_FORMAT);
            for (BorrowTicketItem item : masterData) {
                item.setNewDueDate(nextDate);
            }
            ticketTable.refresh();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Xác nhận thành công");
            alert.setHeaderText(null);
            alert.setContentText("Đã xác nhận gia hạn các phiếu mượn đến ngày " + nextDate + ".");
            alert.showAndWait();
        });

        root.getChildren().addAll(
                titleText,
                homeCrumb,
                historyCrumb,
                detailCrumb,
                contentPanel,
                confirmTitle,
                searchField,
                topDivider,
                ticketInfoTitle,
                ticketTable,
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

    private TableView<BorrowTicketItem> createTicketTable() {
        TableView<BorrowTicketItem> table = new TableView<>();
        table.setStyle("-fx-background-color: transparent; -fx-border-color: #D9D9D9;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<BorrowTicketItem, String> codeCol = new TableColumn<>("Mã phiếu");
        codeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTicketCode()));
        codeCol.setPrefWidth(200);

        TableColumn<BorrowTicketItem, String> bookCol = new TableColumn<>("Tên sách");
        bookCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookTitle()));
        bookCol.setPrefWidth(320);

        TableColumn<BorrowTicketItem, String> oldDateCol = new TableColumn<>("Hạn mượn cũ");
        oldDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOldDueDate()));
        oldDateCol.setPrefWidth(210);

        TableColumn<BorrowTicketItem, String> newDateCol = new TableColumn<>("Hạn mượn mới");
        newDateCol.setCellValueFactory(data -> data.getValue().newDueDateProperty());
        newDateCol.setPrefWidth(220);

        table.getColumns().addAll(codeCol, bookCol, oldDateCol, newDateCol);

        ObservableList<BorrowTicketItem> items = FXCollections.observableArrayList(
                new BorrowTicketItem("PM001", "Kinh tế chính trị Mác - Lênin", "XX/YY/VVVV", "XX/YY/VVVV"),
                new BorrowTicketItem("PM002", "Chủ nghĩa xã hội khoa học", "XX/YY/VVVV", "XX/YY/VVVV"),
                new BorrowTicketItem("PM003", "Giáo trình triết học", "XX/YY/VVVV", "XX/YY/VVVV")
        );
        table.setItems(items);
        return table;
    }

    public static void main(String[] args) {
        launch(args);
    }
}