package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.function.Consumer;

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

    private final ObservableList<BorrowHistoryItem> masterData = FXCollections.observableArrayList(
            new BorrowHistoryItem("PM001", "Kinh tế chính trị Mác - Lênin", "02/12/2026", "16/12/2026", "Đang mượn"),
            new BorrowHistoryItem("PM002", "Chủ nghĩa xã hội khoa học", "20/11/2026", "04/12/2026", "Quá hạn"),
            new BorrowHistoryItem("PM003", "Giáo trình triết học", "05/12/2026", "19/12/2026", "Đang mượn"),
            new BorrowHistoryItem("PM004", "Lịch sử Đảng Cộng sản Việt Nam", "08/12/2026", "22/12/2026", "Đang mượn"),
            new BorrowHistoryItem("PM005", "Tư tưởng Hồ Chí Minh", "01/11/2026", "15/11/2026", "Đã trả"),
            new BorrowHistoryItem("PM006", "Kinh tế chính trị Mác - Lênin", "10/10/2026", "24/10/2026", "Đã trả"),
            new BorrowHistoryItem("PM007", "Chủ nghĩa xã hội khoa học", "15/09/2026", "29/09/2026", "Đã trả"),
            new BorrowHistoryItem("PM008", "Giáo trình triết học", "03/09/2026", "17/09/2026", "Đã trả")
    );

    private Consumer<BorrowHistoryItem> onOpenChiTietLichSuMuon;
    private Consumer<XacNhanGiaHanView> onOpenXacNhanGiaHan;

    public void setOnOpenChiTietLichSuMuon(Consumer<BorrowHistoryItem> onOpenChiTietLichSuMuon) {
        this.onOpenChiTietLichSuMuon = onOpenChiTietLichSuMuon;
    }

    public void setOnOpenXacNhanGiaHan(Consumer<XacNhanGiaHanView> onOpenXacNhanGiaHan) {
        this.onOpenXacNhanGiaHan = onOpenXacNhanGiaHan;
    }

    public void setHistoryItems(java.util.List<BorrowHistoryItem> items) {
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
        primaryStage.setTitle("Thư viện - Lịch sử mượn");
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

        // Breadcrumb: Trang chủ / Lịch sử mượn
        Text homeCrumb = createStyledText("Trang chủ /", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        homeCrumb.relocate(24, 54);

        Text historyCrumb = createStyledText("Lịch sử mượn", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        historyCrumb.relocate(128, 54);

        // Khung nội dung chính (#F5F5F5, bo góc 8px)
        Rectangle contentPanel = new Rectangle(1008, 620);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(16, 94);

        // Tiêu đề "Lịch sử mượn"
        Text historyTitle = createStyledText("Lịch sử mượn", 26, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        historyTitle.relocate(36, 112);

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

        // Đường phân cách ngang dưới thanh tìm kiếm / header
        Line topDivider = new Line(32, 164, 1008, 164);
        topDivider.setStroke(Color.web("#D9D9D9"));
        topDivider.setStrokeWidth(1.5);

        // Bảng "Lịch sử mượn" (5 cột: Mã phiếu, Tên sách, Ngày mượn, Hạn mượn, Chỉnh sửa)
        TableView<BorrowHistoryItem> historyTable = createHistoryTable(root);
        historyTable.setPrefSize(968, 504);
        historyTable.relocate(36, 186);

        // Lọc tìm kiếm theo mã phiếu, tên sách hoặc trạng thái
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            if (keyword.isEmpty()) {
                historyTable.setItems(masterData);
            } else {
                ObservableList<BorrowHistoryItem> filtered = FXCollections.observableArrayList();
                for (BorrowHistoryItem item : masterData) {
                    if (item.getBookTitle().toLowerCase().contains(keyword)
                            || item.getTicketCode().toLowerCase().contains(keyword)
                            || item.getStatus().toLowerCase().contains(keyword)
                            || item.getBorrowDate().toLowerCase().contains(keyword)
                            || item.getDueDate().toLowerCase().contains(keyword)) {
                        filtered.add(item);
                    }
                }
                historyTable.setItems(filtered);
            }
        });

        root.getChildren().addAll(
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

    private TableView<BorrowHistoryItem> createHistoryTable(Pane currentRoot) {
        TableView<BorrowHistoryItem> table = new TableView<>();
        table.setStyle("-fx-background-color: transparent; -fx-border-color: #D9D9D9;");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setFixedCellSize(56);

        TableColumn<BorrowHistoryItem, String> codeCol = new TableColumn<>("Mã phiếu");
        codeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTicketCode()));
        codeCol.setPrefWidth(130);

        TableColumn<BorrowHistoryItem, String> bookCol = new TableColumn<>("Tên sách");
        bookCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookTitle()));
        bookCol.setPrefWidth(300);
        bookCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String title, boolean empty) {
                super.updateItem(title, empty);
                if (empty || title == null) {
                    setText(null);
                    setStyle("");
                    setOnMouseClicked(null);
                } else {
                    setText(title);
                    setTextFill(Color.web("#0E65C8"));
                    setUnderline(true);
                    setStyle("-fx-cursor: hand;");
                    setOnMouseClicked(e -> {
                        BorrowHistoryItem rowItem = getTableView().getItems().get(getIndex());
                        openChiTietLichSuMuon(rowItem, currentRoot);
                    });
                }
            }
        });

        TableColumn<BorrowHistoryItem, String> borrowDateCol = new TableColumn<>("Ngày mượn");
        borrowDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBorrowDate()));
        borrowDateCol.setPrefWidth(150);

        TableColumn<BorrowHistoryItem, String> dueDateCol = new TableColumn<>("Hạn mượn");
        dueDateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDueDate()));
        dueDateCol.setPrefWidth(150);

        TableColumn<BorrowHistoryItem, Void> editCol = new TableColumn<>("Chỉnh sửa");
        editCol.setPrefWidth(238);
        editCol.setCellFactory(col -> new TableCell<>() {
            private final Button btnStopRenew = new Button("Ngừng gia hạn");
            private final Button btnRenew = new Button("Gia hạn");
            private final HBox actionBox = new HBox(8, btnStopRenew, btnRenew);

            {
                actionBox.setAlignment(Pos.CENTER);

                btnStopRenew.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 12));
                btnStopRenew.setStyle(
                        "-fx-background-color: #FEE2E2;" +
                        "-fx-text-fill: #B91C1C;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 5 10 5 10;"
                );

                btnRenew.setFont(Font.font(FONT_FAMILY, FontWeight.SEMI_BOLD, 12));
                btnRenew.setStyle(
                        "-fx-background-color: #0E65C8;" +
                        "-fx-text-fill: #FFFFFF;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 5 12 5 12;"
                );

                btnStopRenew.setOnAction(e -> {
                    BorrowHistoryItem item = getTableView().getItems().get(getIndex());
                    confirmAndRemoveBorrow(item);
                });

                btnRenew.setOnAction(e -> {
                    BorrowHistoryItem item = getTableView().getItems().get(getIndex());
                    openXacNhanGiaHan(item, currentRoot);
                });
            }

            @Override
            protected void updateItem(Void unused, boolean empty) {
                super.updateItem(unused, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(actionBox);
                }
            }
        });

        table.getColumns().addAll(codeCol, bookCol, borrowDateCol, dueDateCol, editCol);
        table.setItems(masterData);
        return table;
    }

    private void confirmAndRemoveBorrow(BorrowHistoryItem item) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận xóa mượn");
        confirmAlert.setHeaderText("Ngừng gia hạn và xóa phiếu mượn " + item.getTicketCode() + "?");
        confirmAlert.setContentText("Sách: " + item.getBookTitle() + "\nHạn mượn hiện tại: " + item.getDueDate());

        Optional<ButtonType> result = confirmAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            masterData.remove(item);
        }
    }

    private void openChiTietLichSuMuon(BorrowHistoryItem item, Pane currentRoot) {
        if (onOpenChiTietLichSuMuon != null) {
            onOpenChiTietLichSuMuon.accept(item);
        } else {
            ChiTietLichSuMuonView detailView = new ChiTietLichSuMuonView();
            if (currentRoot.getScene() != null && currentRoot.getScene().getRoot() instanceof Pane rootPane) {
                if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == currentRoot) {
                    rootPane.getChildren().setAll(detailView.createContent());
                    return;
                }
                currentRoot.getChildren().setAll(detailView.createContent());
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Chi tiết lịch sử mượn");
                alert.setHeaderText(null);
                alert.setContentText("Mở chi tiết cho phiếu " + item.getTicketCode() + " - " + item.getBookTitle());
                alert.showAndWait();
            }
        }
    }

    private void openXacNhanGiaHan(BorrowHistoryItem item, Pane currentRoot) {
        XacNhanGiaHanView confirmView = new XacNhanGiaHanView();
        if (onOpenXacNhanGiaHan != null) {
            onOpenXacNhanGiaHan.accept(confirmView);
        } else if (currentRoot.getScene() != null && currentRoot.getScene().getRoot() instanceof Pane rootPane) {
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == currentRoot) {
                rootPane.getChildren().setAll(confirmView.createContent());
                return;
            }
            currentRoot.getChildren().setAll(confirmView.createContent());
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Gia hạn sách");
            alert.setHeaderText(null);
            alert.setContentText("Mở xác nhận gia hạn cho phiếu " + item.getTicketCode() + " - " + item.getBookTitle());
            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}