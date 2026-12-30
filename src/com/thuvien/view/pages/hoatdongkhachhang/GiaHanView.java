package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

public class GiaHanView extends Pane {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final int EXTEND_DAYS = 14;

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

        public String getTicketCode() { return ticketCode; }
        public String getBookTitle() { return bookTitle; }
        public String getOldDueDate() { return oldDueDate; }
        public String getNewDueDate() { return newDueDate.get(); }
        public SimpleStringProperty newDueDateProperty() { return newDueDate; }
        public void setNewDueDate(String date) { this.newDueDate.set(date); }
    }

    private final ObservableList<LoanItem> masterData = FXCollections.observableArrayList(
            new LoanItem("PM001", "Kinh tế chính trị Mác - Lênin", "16/12/2026", "30/12/2026"),
            new LoanItem("PM002", "Chủ nghĩa xã hội khoa học", "20/12/2026", "03/01/2027"),
            new LoanItem("PM003", "Giáo trình triết học", "25/12/2026", "08/01/2027"),
            new LoanItem("PM004", "Lịch sử Đảng Cộng sản Việt Nam", "28/12/2026", "11/01/2027"),
            new LoanItem("PM005", "Tư tưởng Hồ Chí Minh", "02/01/2027", "16/01/2027"),
            new LoanItem("PM006", "Pháp luật đại cương", "05/01/2027", "19/01/2027")
    );

    private Button nutLichSuMuon;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;
    private Consumer<XacNhanGiaHanView> onOpenXacNhanGiaHan;

    public GiaHanView() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        nutLichSuMuon = new Button("Trang chủ / Lịch sử mượn /");
        nutLichSuMuon.setLayoutX(27);
        nutLichSuMuon.setLayoutY(70);
        nutLichSuMuon.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-underline: true; -fx-cursor: hand;");
        getChildren().add(nutLichSuMuon);

        Label chuGiaHan = new Label("Gia hạn");
        chuGiaHan.setLayoutX(295);
        chuGiaHan.setLayoutY(76);
        chuGiaHan.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuGiaHan);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Danh sách sách cần gia hạn");
        chuDanhSach.setLayoutX(25);
        chuDanhSach.setLayoutY(15);
        chuDanhSach.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        khungNenXam.getChildren().add(chuDanhSach);

        oTimKiem = new TextField();
        oTimKiem.setPromptText("Tìm kiếm");
        oTimKiem.setLayoutX(555);
        oTimKiem.setLayoutY(15);
        oTimKiem.setPrefSize(380, 44);
        oTimKiem.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 8; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        oTimKiem.textProperty().addListener((obs, cu, moi) -> veCacDongDuLieu(moi == null ? "" : moi.trim().toLowerCase()));
        khungNenXam.getChildren().add(oTimKiem);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoTieuDeCot("Mã phiếu", 30, 110, khungNenXam);
        taoTieuDeCot("Tên sách", 140, 320, khungNenXam);
        taoTieuDeCot("Hạn cũ", 460, 160, khungNenXam);
        taoTieuDeCot("Hạn mới", 620, 160, khungNenXam);
        taoTieuDeCot("Thao tác", 780, 150, khungNenXam);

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

        veCacDongDuLieu("");
    }

    public void setOnOpenXacNhanGiaHan(Consumer<XacNhanGiaHanView> onOpenXacNhanGiaHan) {
        this.onOpenXacNhanGiaHan = onOpenXacNhanGiaHan;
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

    private void veCacDongDuLieu(String tuKhoa) {
        khungDanhSachDong.getChildren().clear();

        for (LoanItem item : masterData) {
            boolean khop = tuKhoa.isEmpty()
                    || item.getBookTitle().toLowerCase().contains(tuKhoa)
                    || item.getTicketCode().toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblCode = taoOVanBan(item.getTicketCode(), 0, 110, "#000000");
            Label lblTitle = taoOVanBan(item.getBookTitle(), 110, 320, "#000000");
            Label lblOld = taoOVanBan(item.getOldDueDate(), 430, 160, "#000000");
            Label lblNew = taoOVanBan(item.getNewDueDate(), 590, 160, "#2E7D32");

            Button btnGiaHan = new Button("Gia hạn");
            btnGiaHan.setLayoutX(780);
            btnGiaHan.setLayoutY(10);
            btnGiaHan.setPrefSize(90, 34);
            btnGiaHan.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            btnGiaHan.setOnAction(e -> {
                String updatedDate = LocalDate.now().plusDays(EXTEND_DAYS).format(DATE_FORMAT);
                item.setNewDueDate(updatedDate);
                lblNew.setText(updatedDate);
                openXacNhanGiaHan(item);
            });

            hang.getChildren().addAll(lblCode, lblTitle, lblOld, lblNew, btnGiaHan);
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

    private void openXacNhanGiaHan(LoanItem item) {
        XacNhanGiaHanView confirmView = new XacNhanGiaHanView();

        if (onOpenXacNhanGiaHan != null) {
            onOpenXacNhanGiaHan.accept(confirmView);
        } else if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                rootPane.getChildren().setAll(confirmView.createContent());
                return;
            }
            getChildren().setAll(confirmView.createContent());
        }
    }
}
