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

public class TrangChuKhachHangView extends Pane {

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

        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public String getBorrowDate() { return borrowDate; }
        public String getDueDate() { return dueDate; }
        public String getStatus() { return status; }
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

    private Button btnTrangChu;
    private TextField txtSearch;
    private VBox khungDanhSachDong;
    private Consumer<PersonalBorrowRecord> onSelectBookDetail;

    public TrangChuKhachHangView() {
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

        Label chuThuVien = new Label("Thư viện");
        chuThuVien.setLayoutX(35);
        chuThuVien.setLayoutY(22);
        chuThuVien.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-font-style: italic; -fx-text-fill: #1B4ECE; -fx-underline: true;");
        getChildren().add(chuThuVien);

        btnTrangChu = new Button("Trang chủ");
        btnTrangChu.setLayoutX(27);
        btnTrangChu.setLayoutY(70);
        btnTrangChu.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(btnTrangChu);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Thư viện cá nhân");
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
            filteredRecords.setPredicate(item -> keyword.isEmpty()
                    || item.getBookCode().toLowerCase().contains(keyword)
                    || item.getBookName().toLowerCase().contains(keyword)
                    || item.getBorrowDate().toLowerCase().contains(keyword)
                    || item.getDueDate().toLowerCase().contains(keyword)
                    || item.getStatus().toLowerCase().contains(keyword));
            veCacDongDuLieu();
        });
        khungNenXam.getChildren().add(txtSearch);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoTieuDeCot("Mã sách", 30, 100, khungNenXam);
        taoTieuDeCot("Tên sách", 130, 270, khungNenXam);
        taoTieuDeCot("Ngày mượn", 400, 145, khungNenXam);
        taoTieuDeCot("Hạn trả", 545, 145, khungNenXam);
        taoTieuDeCot("Trạng thái", 690, 145, khungNenXam);
        taoTieuDeCot("Thao tác", 835, 95, khungNenXam);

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

    public void setOnSelectBookDetail(Consumer<PersonalBorrowRecord> onSelectBookDetail) {
        this.onSelectBookDetail = onSelectBookDetail;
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

        for (PersonalBorrowRecord item : filteredRecords) {
            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblCode = taoOVanBan(item.getBookCode(), 0, 100, "#000000");
            Label lblName = taoOVanBan(item.getBookName(), 100, 270, "#0E65C8");
            lblName.setStyle("-fx-font-size: 19px; -fx-text-fill: #0E65C8; -fx-underline: true; -fx-cursor: hand;");
            lblName.setOnMouseClicked(e -> handleBookClick(item));

            Label lblBorrow = taoOVanBan(item.getBorrowDate(), 370, 145, "#000000");
            Label lblDue = taoOVanBan(item.getDueDate(), 515, 145, "#000000");

            String statusColor = "#0E65C8";
            if ("Trễ hạn".equalsIgnoreCase(item.getStatus())) {
                statusColor = "#C62828";
            } else if ("Đã trả".equalsIgnoreCase(item.getStatus())) {
                statusColor = "#2E7D32";
            }
            Label lblStatus = taoOVanBan(item.getStatus(), 660, 145, statusColor);

            Button nutXem = new Button("Xem");
            nutXem.setLayoutX(820);
            nutXem.setLayoutY(10);
            nutXem.setPrefSize(65, 34);
            nutXem.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #2E7D32; -fx-font-weight: bold; -fx-cursor: hand;");
            nutXem.setOnAction(e -> handleBookClick(item));

            hang.getChildren().addAll(lblCode, lblName, lblBorrow, lblDue, lblStatus, nutXem);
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

    private void handleBookClick(PersonalBorrowRecord item) {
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
}
