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

import java.util.function.Consumer;

public class MuaSachView extends Pane {

    public static class BookPurchaseItem {
        private final String bookCode;
        private final String bookName;
        private final String priceText;

        public BookPurchaseItem(String bookCode, String bookName, String priceText) {
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.priceText = priceText;
        }

        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public String getPriceText() { return priceText; }
    }

    private final ObservableList<BookPurchaseItem> masterBooks = FXCollections.observableArrayList(
            new BookPurchaseItem("S01", "Tin học đại cương", "100.000"),
            new BookPurchaseItem("S02", "Lập trình C++", "60.000"),
            new BookPurchaseItem("S03", "Giải tích 1", "80.000"),
            new BookPurchaseItem("S04", "Giải tích 2", "75.000"),
            new BookPurchaseItem("S05", "Triết học", "40.000"),
            new BookPurchaseItem("S06", "Vật lý 1", "65.000"),
            new BookPurchaseItem("S07", "Vật lý 2", "60.000")
    );

    private final FilteredList<BookPurchaseItem> filteredBooks = new FilteredList<>(masterBooks, p -> true);

    private Button nutTrangChu;
    private Button btnHistoryBuy;
    private TextField txtSearch;
    private VBox khungDanhSachDong;
    private Consumer<XacNhanMuaSachView> onSelectBookToBuy;
    private Runnable onOpenLichSuMua;

    public MuaSachView() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutTrangChu = new Button("Trang chủ /");
        nutTrangChu.setLayoutX(27);
        nutTrangChu.setLayoutY(70);
        nutTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        getChildren().add(nutTrangChu);

        Label chuMuaSach = new Label("Mua sách");
        chuMuaSach.setLayoutX(155);
        chuMuaSach.setLayoutY(76);
        chuMuaSach.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuMuaSach);

        btnHistoryBuy = new Button("Lịch sử mua");
        btnHistoryBuy.setLayoutX(755);
        btnHistoryBuy.setLayoutY(45);
        btnHistoryBuy.setPrefSize(210, 56);
        btnHistoryBuy.setStyle("-fx-background-color: #EAEAEA; -fx-border-color: #0E65C8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #000000; -fx-cursor: hand;");
        btnHistoryBuy.setOnAction(e -> {
            if (onOpenLichSuMua != null) {
                onOpenLichSuMua.run();
            } else {
                showInfo("Lịch sử mua", "Mở màn hình lịch sử mua sách.");
            }
        });
        getChildren().add(btnHistoryBuy);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Danh sách sách bán");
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
            filteredBooks.setPredicate(item -> keyword.isEmpty()
                    || item.getBookCode().toLowerCase().contains(keyword)
                    || item.getBookName().toLowerCase().contains(keyword));
            veCacDongDuLieu();
        });
        khungNenXam.getChildren().add(txtSearch);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoTieuDeCot("Mã sách", 30, 140, khungNenXam);
        taoTieuDeCot("Tên sách", 170, 410, khungNenXam);
        taoTieuDeCot("Giá tiền (đ)", 580, 190, khungNenXam);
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

    public void setOnSelectBookToBuy(Consumer<XacNhanMuaSachView> onSelectBookToBuy) {
        this.onSelectBookToBuy = onSelectBookToBuy;
    }

    public void setOnOpenLichSuMua(Runnable onOpenLichSuMua) {
        this.onOpenLichSuMua = onOpenLichSuMua;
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

        for (BookPurchaseItem item : filteredBooks) {
            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblCode = taoOVanBan(item.getBookCode(), 0, 140, "#000000");
            Label lblName = taoOVanBan(item.getBookName(), 140, 410, "#0E65C8");
            lblName.setStyle("-fx-font-size: 20px; -fx-text-fill: #0E65C8; -fx-underline: true; -fx-cursor: hand;");
            lblName.setOnMouseClicked(e -> openXacNhanMua(item));

            Label lblPrice = taoOVanBan(item.getPriceText(), 550, 190, "#C62828");

            Button nutMua = new Button("Mua");
            nutMua.setLayoutX(780);
            nutMua.setLayoutY(10);
            nutMua.setPrefSize(80, 34);
            nutMua.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            nutMua.setOnAction(e -> openXacNhanMua(item));

            hang.getChildren().addAll(lblCode, lblName, lblPrice, nutMua);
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

    private void openXacNhanMua(BookPurchaseItem item) {
        XacNhanMuaSachView confirmView = new XacNhanMuaSachView();

        if (onSelectBookToBuy != null) {
            onSelectBookToBuy.accept(confirmView);
        } else if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                rootPane.getChildren().setAll(confirmView.createContent());
                return;
            }
            getChildren().setAll(confirmView.createContent());
        } else {
            showInfo("Xác nhận mua sách", "Mở màn hình xác nhận cho: " + item.getBookName());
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
