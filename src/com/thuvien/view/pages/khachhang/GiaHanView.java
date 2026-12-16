package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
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

public class GiaHanView extends Application {

    private static final String FONT_FAMILY = "Inter";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static class LoanItem {
        private final String ticketCode;
        private final String bookTitle;
        private final String oldDueDate;
        private final SimpleStringProperty newDueDate;

        public LoanItem(String ticketCode, String bookTitle, String oldDueDate, String newDueDate) {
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

        Scene scene = new Scene(root, 1465, 920);
        primaryStage.setTitle("Thư viện - Gia hạn sách");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 920);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 1: Khung nền chính (#D9D9D9, bo góc 16px)
        Rectangle bgCard = new Rectangle(1451, 915);
        bgCard.setArcWidth(32); // border-radius: 16px -> arcWidth/arcHeight = 32
        bgCard.setArcHeight(32);
        bgCard.setFill(Color.web("#D9D9D9"));
        bgCard.relocate(7, -3);

        // Tiêu đề "Thư viện" (in đậm, nghiêng, gạch chân, #1B4ECE)
        Text titleText = createStyledText("Thư viện", 32, FontWeight.BOLD, FontPosture.ITALIC, "#1B4ECE", true);
        titleText.relocate(361, 112);

        // Breadcrumb: "Trang chủ /" (#9A9393, gạch chân)
        Text homeCrumb = createStyledText("Trang chủ /", 20, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        homeCrumb.relocate(386, 174);

        // Breadcrumb: "Quản lý mượn / Lịch sử mượn sách /" (#1B4ECE)
        Text historyCrumb = createStyledText("Quản lý mượn / Lịch sử mượn sách /", 20, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        historyCrumb.relocate(504, 167);

        // Breadcrumb: "Chi tiết / Gia hạn" (#1B4ECE)
        Text detailCrumb = createStyledText("Chi tiết / Gia hạn", 20, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        detailCrumb.relocate(842, 167);

        // Rectangle 8: Khung nội dung trắng xám nhạt (#F5F5F5, bo góc 8px)
        Rectangle contentPanel = new Rectangle(1112, 688);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(324, 212);

        // Tiêu đề tab "Gia hạn"
        Text renewHeader = createStyledText("Gia hạn", 28, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        renewHeader.relocate(368, 237);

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

        // Rectangle 38: Thẻ thống kê "Số sách đang mượn"
        VBox borrowedCard = createStatCard("Số sách đang mượn", "02");
        borrowedCard.relocate(376, 337);

        // Rectangle 39: Thẻ thống kê "Số sách trễ hạn"
        VBox overdueCard = createStatCard("Số sách trễ hạn", "00");
        overdueCard.relocate(701, 339);

        // Tiêu đề "Danh sách sách cần gia hạn"
        Text listTitle = createStyledText("Danh sách sách cần gia hạn", 35, FontWeight.BOLD, FontPosture.REGULAR, "#000000", false);
        listTitle.relocate(355, 577);

        // Bảng "Danh sách sách cần gia hạn"
        TableView<LoanItem> tableView = createRenewalTable();
        tableView.setPrefSize(1075, 225);
        tableView.relocate(343, 675);

        // Lọc tìm kiếm theo mã phiếu hoặc tên sách
        ObservableList<LoanItem> masterData = tableView.getItems();
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            if (keyword.isEmpty()) {
                tableView.setItems(masterData);
            } else {
                ObservableList<LoanItem> filtered = FXCollections.observableArrayList();
                for (LoanItem item : masterData) {
                    if (item.getBookTitle().toLowerCase().contains(keyword)
                            || item.getTicketCode().toLowerCase().contains(keyword)) {
                        filtered.add(item);
                    }
                }
                tableView.setItems(filtered);
            }
        });

        root.getChildren().addAll(
                bgCard,
                titleText,
                homeCrumb,
                historyCrumb,
                detailCrumb,
                contentPanel,
                renewHeader,
                searchField,
                topDivider,
                borrowedCard,
                overdueCard,
                listTitle,
                tableView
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

    private VBox createStatCard(String title, String value) {
        VBox box = new VBox(12);
        box.setPrefSize(283, 219);
        box.setMinSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        box.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: #D9D9D9; -fx-padding: 16;");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.BLACK);
        titleLabel.setWrapText(true);
        titleLabel.setAlignment(Pos.CENTER);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 34));
        valueLabel.setTextFill(Color.web("#1B4ECE"));

        box.getChildren().addAll(titleLabel, valueLabel);
        return box;
    }

    private TableView<LoanItem> createRenewalTable() {
        TableView<LoanItem> table = new TableView<>();
        table.setStyle("-fx-background-color: transparent; -fx-border-color: #D9D9D9;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<LoanItem, String> codeCol = new TableColumn<>("Mã phiếu");
        codeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTicketCode()));
        codeCol.setPrefWidth(190);

        TableColumn<LoanItem, String> bookCol = new TableColumn<>("Tên sách");
        bookCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookTitle()));
        bookCol.setPrefWidth(315);

        TableColumn<LoanItem, String> oldDateCol = new TableColumn<>("Hạn mượn cũ");
        oldDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOldDueDate()));
        oldDateCol.setPrefWidth(200);

        TableColumn<LoanItem, String> newDateCol = new TableColumn<>("Hạn mượn mới");
        newDateCol.setCellValueFactory(data -> data.getValue().newDueDateProperty());
        newDateCol.setPrefWidth(210);

        TableColumn<LoanItem, Void> actionCol = new TableColumn<>("Thao tác");
        actionCol.setPrefWidth(155);
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button renewBtn = new Button("Gia hạn");

            {
                renewBtn.setFont(Font.font(FONT_FAMILY, FontWeight.MEDIUM, 18));
                renewBtn.setStyle(
                        "-fx-background-color: transparent;" +
                        "-fx-text-fill: #000000;" +
                        "-fx-underline: true;" +
                        "-fx-cursor: hand;"
                );
                renewBtn.setOnAction(event -> {
                    LoanItem item = getTableView().getItems().get(getIndex());
                    String updatedDate = LocalDate.now().plusDays(14).format(DATE_FORMAT);
                    item.setNewDueDate(updatedDate);

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Gia hạn thành công");
                    alert.setHeaderText(null);
                    alert.setContentText("Đã gia hạn sách \"" + item.getBookTitle() + "\" đến ngày " + updatedDate + ".");
                    alert.showAndWait();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setAlignment(Pos.CENTER);
                    setGraphic(renewBtn);
                }
            }
        });

        table.getColumns().addAll(codeCol, bookCol, oldDateCol, newDateCol, actionCol);

        // Dữ liệu mẫu lấy từ các text có sẵn trong CSS
        ObservableList<LoanItem> items = FXCollections.observableArrayList(
                new LoanItem("PM001", "Kinh tế chính trị Mác - Lênin", "XX/YY/VVVV", "XX/YY/VVVV"),
                new LoanItem("PM002", "Chủ nghĩa xã hội khoa học", "XX/YY/VVVV", "XX/YY/VVVV"),
                new LoanItem("PM003", "Giáo trình triết học", "XX/YY/VVVV", "XX/YY/VVVV")
        );
        table.setItems(items);
        return table;
    }

    public static void main(String[] args) {
        launch(args);
    }
}