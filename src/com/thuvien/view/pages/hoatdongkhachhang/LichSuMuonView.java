package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.Optional;
import java.util.function.Consumer;

public class LichSuMuonView extends Pane {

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

        public String getTicketCode() { return ticketCode; }
        public String getBookTitle() { return bookTitle; }
        public String getBorrowDate() { return borrowDate; }
        public String getDueDate() { return dueDate; }
        public String getStatus() { return status; }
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

    private Button nutTrangChu;
    private TextField oTimKiem;
    private VBox khungDanhSachDong;
    private Consumer<BorrowHistoryItem> onOpenChiTietLichSuMuon;
    private Consumer<XacNhanGiaHanView> onOpenXacNhanGiaHan;

    public LichSuMuonView() {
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

        Label chuLichSuMuon = new Label("Lịch sử mượn");
        chuLichSuMuon.setLayoutX(155);
        chuLichSuMuon.setLayoutY(76);
        chuLichSuMuon.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuLichSuMuon);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Lịch sử mượn");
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

        taoTieuDeCot("Mã phiếu", 30, 105, khungNenXam);
        taoTieuDeCot("Tên sách", 135, 285, khungNenXam);
        taoTieuDeCot("Ngày mượn", 420, 140, khungNenXam);
        taoTieuDeCot("Hạn mượn", 560, 140, khungNenXam);
        taoTieuDeCot("Chỉnh sửa", 700, 230, khungNenXam);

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

    public void setOnOpenChiTietLichSuMuon(Consumer<BorrowHistoryItem> onOpenChiTietLichSuMuon) {
        this.onOpenChiTietLichSuMuon = onOpenChiTietLichSuMuon;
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

        for (BorrowHistoryItem item : masterData) {
            boolean khop = tuKhoa.isEmpty()
                    || item.getBookTitle().toLowerCase().contains(tuKhoa)
                    || item.getTicketCode().toLowerCase().contains(tuKhoa)
                    || item.getStatus().toLowerCase().contains(tuKhoa)
                    || item.getBorrowDate().toLowerCase().contains(tuKhoa)
                    || item.getDueDate().toLowerCase().contains(tuKhoa);
            if (!khop) continue;

            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblMaPhieu = taoOVanBan(item.getTicketCode(), 0, 105, "#000000");
            Label lblTenSach = taoOVanBan(item.getBookTitle(), 105, 285, "#0E65C8");
            lblTenSach.setStyle("-fx-font-size: 19px; -fx-text-fill: #0E65C8; -fx-underline: true; -fx-cursor: hand;");
            lblTenSach.setOnMouseClicked(e -> openChiTietLichSuMuon(item));

            Label lblNgayMuon = taoOVanBan(item.getBorrowDate(), 390, 140, "#000000");
            Label lblHanMuon = taoOVanBan(item.getDueDate(), 530, 140, "#000000");

            Button btnNgung = new Button("Ngừng gia hạn");
            btnNgung.setLayoutX(680);
            btnNgung.setLayoutY(10);
            btnNgung.setPrefSize(120, 34);
            btnNgung.setStyle("-fx-background-color: #FFEBEE; -fx-text-fill: #C62828; -fx-font-weight: bold; -fx-cursor: hand;");
            btnNgung.setOnAction(e -> confirmAndRemoveBorrow(item));

            Button btnGiaHan = new Button("Gia hạn");
            btnGiaHan.setLayoutX(810);
            btnGiaHan.setLayoutY(10);
            btnGiaHan.setPrefSize(80, 34);
            btnGiaHan.setStyle("-fx-background-color: #E3F2FD; -fx-text-fill: #0E65C8; -fx-font-weight: bold; -fx-cursor: hand;");
            btnGiaHan.setOnAction(e -> openXacNhanGiaHan(item));

            hang.getChildren().addAll(lblMaPhieu, lblTenSach, lblNgayMuon, lblHanMuon, btnNgung, btnGiaHan);
            khungDanhSachDong.getChildren().add(hang);
        }
    }

    private Label taoOVanBan(String noiDung, double x, double rong, String mauChu) {
        Label lbl = new Label(noiDung);
        lbl.setLayoutX(x);
        lbl.setLayoutY(7);
        lbl.setPrefSize(rong, 40);
        lbl.setAlignment(Pos.CENTER);
        lbl.setStyle("-fx-font-size: 19px; -fx-text-fill: " + mauChu + ";");
        return lbl;
    }

    private void confirmAndRemoveBorrow(BorrowHistoryItem item) {
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận xóa mượn");
        confirmAlert.setHeaderText("Ngừng gia hạn và xóa phiếu mượn " + item.getTicketCode() + "?");
        confirmAlert.setContentText("Sách: " + item.getBookTitle() + "\nHạn mượn hiện tại: " + item.getDueDate());

        Optional<ButtonType> result = confirmAlert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            masterData.remove(item);
            String kw = oTimKiem.getText() == null ? "" : oTimKiem.getText().trim().toLowerCase();
            veCacDongDuLieu(kw);
        }
    }

    private void openChiTietLichSuMuon(BorrowHistoryItem item) {
        if (onOpenChiTietLichSuMuon != null) {
            onOpenChiTietLichSuMuon.accept(item);
        } else {
            ChiTietLichSuMuonView detailView = new ChiTietLichSuMuonView();
            if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
                if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                    rootPane.getChildren().setAll(detailView.createContent());
                    return;
                }
                getChildren().setAll(detailView.createContent());
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Chi tiết lịch sử mượn");
                alert.setHeaderText(null);
                alert.setContentText("Mở chi tiết cho phiếu " + item.getTicketCode() + " - " + item.getBookTitle());
                alert.showAndWait();
            }
        }
    }

    private void openXacNhanGiaHan(BorrowHistoryItem item) {
        XacNhanGiaHanView confirmView = new XacNhanGiaHanView();
        if (onOpenXacNhanGiaHan != null) {
            onOpenXacNhanGiaHan.accept(confirmView);
        } else if (getScene() != null && getScene().getRoot() instanceof Pane rootPane) {
            if (rootPane.getChildren().size() == 1 && rootPane.getChildren().get(0) == this) {
                rootPane.getChildren().setAll(confirmView.createContent());
                return;
            }
            getChildren().setAll(confirmView.createContent());
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Gia hạn sách");
            alert.setHeaderText(null);
            alert.setContentText("Mở xác nhận gia hạn cho phiếu " + item.getTicketCode() + " - " + item.getBookTitle());
            alert.showAndWait();
        }
    }
}
