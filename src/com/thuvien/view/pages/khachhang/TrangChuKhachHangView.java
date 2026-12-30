package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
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
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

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

    private TextField txtSearch;
    private Consumer<PersonalBorrowRecord> onSelectBookDetail;

    public void setOnSelectBookDetail(Consumer<PersonalBorrowRecord> onSelectBookDetail) {
        this.onSelectBookDetail = onSelectBookDetail;
    }

    public void setRecords(java.util.List<PersonalBorrowRecord> records) {
        if (records != null) {
            masterRecords.setAll(records);
        } else {
            masterRecords.clear();
        }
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

        // Khung nền nội dung
        Rectangle rect8 = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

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
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 15));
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
        });

        Line topDivider = createLine(20, 68, 988, 68, "#9A9393", 1.5);

        Label lblSectionPersonal = new Label("Thư viện cá nhân");
        lblSectionPersonal.setLayoutX(20);
        lblSectionPersonal.setLayoutY(78);
        lblSectionPersonal.setPrefSize(260, 38);
        lblSectionPersonal.setAlignment(Pos.CENTER_LEFT);
        lblSectionPersonal.setTextFill(Color.BLACK);
        lblSectionPersonal.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 24));

        TableView<PersonalBorrowRecord> table = createBorrowTable(frame5);
        table.setLayoutX(20);
        table.setLayoutY(126);
        table.setPrefSize(968, 472);

        frame5.getChildren().addAll(
            lblSectionLibrary, rect9, txtSearch,
            topDivider, lblSectionPersonal, table
        );

        root.getChildren().addAll(
            lblLibrary, btnHome, rect8, frame5
        );

        return root;
    }

    private TableView<PersonalBorrowRecord> createBorrowTable(Pane frame5) {
        TableView<PersonalBorrowRecord> table = new TableView<>();
        table.setItems(filteredRecords);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setFixedCellSize(46);
        table.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D9D9D9; -fx-background-radius: 8; -fx-border-radius: 8;");

        TableColumn<PersonalBorrowRecord, String> codeCol = new TableColumn<>("Mã sách");
        codeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookCode()));
        codeCol.setPrefWidth(120);
        codeCol.setCellFactory(col -> createCenteredCell("#111827", FontWeight.MEDIUM));

        TableColumn<PersonalBorrowRecord, String> nameCol = new TableColumn<>("Tên sách");
        nameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBookName()));
        nameCol.setPrefWidth(318);
        nameCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String name, boolean empty) {
                super.updateItem(name, empty);
                if (empty || name == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(name);
                    setAlignment(Pos.CENTER_LEFT);
                    setTextFill(Color.web("#0E65C8"));
                    setUnderline(true);
                    setFont(Font.font("Inter", FontWeight.MEDIUM, 15));
                    setStyle("-fx-cursor: hand;");
                    setOnMouseClicked(e -> {
                        PersonalBorrowRecord item = getTableView().getItems().get(getIndex());
                        handleBookClick(item, frame5);
                    });
                }
            }
        });

        TableColumn<PersonalBorrowRecord, String> borrowCol = new TableColumn<>("Ngày mượn");
        borrowCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBorrowDate()));
        borrowCol.setPrefWidth(170);
        borrowCol.setCellFactory(col -> createCenteredCell("#374151", FontWeight.NORMAL));

        TableColumn<PersonalBorrowRecord, String> dueCol = new TableColumn<>("Hạn trả");
        dueCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDueDate()));
        dueCol.setPrefWidth(170);
        dueCol.setCellFactory(col -> createCenteredCell("#374151", FontWeight.NORMAL));

        TableColumn<PersonalBorrowRecord, String> statusCol = new TableColumn<>("Trạng thái");
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        statusCol.setPrefWidth(190);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(status);
                    setAlignment(Pos.CENTER);
                    setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 15));
                    if ("Trễ hạn".equalsIgnoreCase(status)) {
                        setTextFill(Color.web("#DC2626"));
                    } else if ("Đã trả".equalsIgnoreCase(status)) {
                        setTextFill(Color.web("#15803D"));
                    } else {
                        setTextFill(Color.web("#1B4ECE"));
                    }
                }
            }
        });

        table.getColumns().addAll(codeCol, nameCol, borrowCol, dueCol, statusCol);
        return table;
    }

    private TableCell<PersonalBorrowRecord, String> createCenteredCell(String colorHex, FontWeight weight) {
        return new TableCell<>() {
            @Override
            protected void updateItem(String text, boolean empty) {
                super.updateItem(text, empty);
                if (empty || text == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(text);
                    setAlignment(Pos.CENTER);
                    setTextFill(Color.web(colorHex));
                    setFont(Font.font("Inter", weight, 15));
                }
            }
        };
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

    public static void main(String[] args) {
        launch(args);
    }
}