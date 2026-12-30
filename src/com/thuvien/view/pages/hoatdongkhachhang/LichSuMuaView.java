package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class LichSuMuaView extends Pane {

    public static class PurchaseHistoryItem {
        private final String bookTitle;
        private final String authorName;
        private final String priceText;
        private final double bookY;
        private final double authorY;
        private final double priceY;
        private final double buttonX;
        private final double buttonY;

        public PurchaseHistoryItem(
                String bookTitle,
                String authorName,
                String priceText,
                double bookY,
                double authorY,
                double priceY,
                double buttonX,
                double buttonY
        ) {
            this.bookTitle = bookTitle;
            this.authorName = authorName;
            this.priceText = priceText;
            this.bookY = bookY;
            this.authorY = authorY;
            this.priceY = priceY;
            this.buttonX = buttonX;
            this.buttonY = buttonY;
        }

        public String getBookTitle() { return bookTitle; }
        public String getAuthorName() { return authorName; }
        public String getPriceText() { return priceText; }
        public double getBookY() { return bookY; }
        public double getAuthorY() { return authorY; }
        public double getPriceY() { return priceY; }
        public double getButtonX() { return buttonX; }
        public double getButtonY() { return buttonY; }
    }

    private final ObservableList<PurchaseHistoryItem> masterHistory = FXCollections.observableArrayList(
            new PurchaseHistoryItem("Tin học đại cương", "Nguyễn Văn A", "100.000 đ", 252, 286, 313, 421, 345),
            new PurchaseHistoryItem("Lập trình C++", "Trần Thị B", "100.000 đ", 419, 450, 482, 415, 522),
            new PurchaseHistoryItem("Giải tích 1", "Lê Văn C", "100.000 đ", 621, 653, 685, 415, 730)
    );

    private final FilteredList<PurchaseHistoryItem> filteredHistory = new FilteredList<>(masterHistory, item -> true);

    private Button nutMuaSach;
    private Button btnTopBack;
    private TextField txtSearch;
    private VBox khungDanhSachDong;
    private Runnable onBackToMuaSach;

    public LichSuMuaView() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutMuaSach = new Button("Trang chủ / Mua sách /");
        nutMuaSach.setLayoutX(27);
        nutMuaSach.setLayoutY(70);
        nutMuaSach.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        nutMuaSach.setOnAction(e -> navigateBack());
        getChildren().add(nutMuaSach);

        Label chuLichSuMua = new Label("Lịch sử mua");
        chuLichSuMua.setLayoutX(265);
        chuLichSuMua.setLayoutY(76);
        chuLichSuMua.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuLichSuMua);

        btnTopBack = new Button("Quay lại");
        btnTopBack.setLayoutX(755);
        btnTopBack.setLayoutY(45);
        btnTopBack.setPrefSize(210, 56);
        btnTopBack.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        btnTopBack.setOnAction(e -> navigateBack());
        getChildren().add(btnTopBack);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Danh sách");
        chuDanhSach.setLayoutX(25);
        chuDanhSach.setLayoutY(15);
        chuDanhSach.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuDanhSach);

        txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm");
        txtSearch.setLayoutX(555);
        txtSearch.setLayoutY(15);
        txtSearch.setPrefSize(380, 44);
        txtSearch.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String keyword = newVal == null ? "" : newVal.trim().toLowerCase();
            filteredHistory.setPredicate(item -> keyword.isEmpty()
                    || item.getBookTitle().toLowerCase().contains(keyword)
                    || item.getAuthorName().toLowerCase().contains(keyword)
                    || item.getPriceText().toLowerCase().contains(keyword));
            veCacDongDuLieu();
        });
        khungNenXam.getChildren().add(txtSearch);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoTieuDeCot("Tên sách", 30, 320, khungNenXam);
        taoTieuDeCot("Tác giả", 350, 240, khungNenXam);
        taoTieuDeCot("Giá tiền", 590, 180, khungNenXam);
        taoTieuDeCot("Thao tác", 770, 160, khungNenXam);

        Separator line1 = new Separator();
        line1.setLayoutX(30);
        line1.setLayoutY(140);
        line1.setPrefWidth(900);
        khungNenXam.getChildren().add(line1);

        khungDanhSachDong = new VBox();
        khungDanhSachDong.setLayoutX(30);
        khungDanhSachDong.setLayoutY(143);
        khungDanhSachDong.setPrefWidth(900);
        khungNenXam.getChildren().add(khungDanhSachDong);

        veCacDongDuLieu();
    }

    public void setOnBackToMuaSach(Runnable onBackToMuaSach) {
        this.onBackToMuaSach = onBackToMuaSach;
    }

    public Pane createContent() {
        return this;
    }

    private void taoTieuDeCot(String tenCot, double x, double rong, Pane cha) {
        Label nhan = new Label(tenCot);
        nhan.setLayoutX(x);
        nhan.setLayoutY(96);
        nhan.setPrefSize(rong, 35);
        nhan.setAlignment(Pos.CENTER);
        nhan.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        cha.getChildren().add(nhan);
    }

    private void veCacDongDuLieu() {
        khungDanhSachDong.getChildren().clear();

        for (PurchaseHistoryItem item : filteredHistory) {
            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblBook = taoOVanBan(item.getBookTitle(), 0, 320, "#000000");
            Label lblAuthor = taoOVanBan(item.getAuthorName(), 320, 240, "#000000");
            Label lblPrice = taoOVanBan(item.getPriceText(), 560, 180, "#C62828");

            Button btnRebuy = new Button("Mua lại");
            btnRebuy.setLayoutX(772);
            btnRebuy.setLayoutY(10);
            btnRebuy.setPrefSize(95, 34);
            btnRebuy.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            btnRebuy.setOnAction(e -> showInfo(
                    "Mua lại sách",
                    "Đã chọn mua lại \"" + item.getBookTitle() + "\" (" + item.getPriceText() + ")."
            ));

            hang.getChildren().addAll(lblBook, lblAuthor, lblPrice, btnRebuy);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong, String mauChu) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(7);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 20px; -fx-text-fill: " + mauChu + ";");
        return lbl;
    }

    private void navigateBack() {
        if (onBackToMuaSach != null) {
            onBackToMuaSach.run();
        } else if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
            MuaSachView muaSachView = new MuaSachView();
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                rootPane.getChildren().setAll(muaSachView.createContent());
            } else {
                getChildren().setAll(muaSachView.createContent());
            }
        } else {
            showInfo("Quay lại", "Mở màn hình Mua sách.");
        }
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
