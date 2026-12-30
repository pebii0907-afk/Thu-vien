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

public class TreHanView extends Pane {

    public static class OverdueItem {
        private final String ticketCode;
        private final String bookCode;
        private final String bookName;
        private final int quantity;
        private final String status;
        private final String penaltyNote;

        public OverdueItem(
                String ticketCode,
                String bookCode,
                String bookName,
                int quantity,
                String status,
                String penaltyNote
        ) {
            this.ticketCode = ticketCode;
            this.bookCode = bookCode;
            this.bookName = bookName;
            this.quantity = quantity;
            this.status = status;
            this.penaltyNote = penaltyNote;
        }

        public String getTicketCode() { return ticketCode; }
        public String getBookCode() { return bookCode; }
        public String getBookName() { return bookName; }
        public int getQuantity() { return quantity; }
        public String getStatus() { return status; }
        public String getPenaltyNote() { return penaltyNote; }
    }

    private final ObservableList<OverdueItem> masterData = FXCollections.observableArrayList(
            new OverdueItem("PM001", "S01", "Tin học đại cương", 10, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
            new OverdueItem("PM002", "S02", "Lập trình C++", 20, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
            new OverdueItem("PM003", "S03", "Giải tích 1", 10, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày"),
            new OverdueItem("PM004", "S04", "Giải tích 2", 15, "Trễ hạn", "Tạm khóa gia hạn • Phí phạt dự kiến: 10.000đ/ngày")
    );

    private final FilteredList<OverdueItem> filteredData = new FilteredList<>(masterData, p -> true);

    private Button nutTrangChu;
    private TextField txtSearch;
    private VBox khungDanhSachDong;
    private Consumer<OverdueItem> onSelectOverdueBook;

    public TreHanView() {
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

        Label chuTreHan = new Label("Trễ hạn");
        chuTreHan.setLayoutX(155);
        chuTreHan.setLayoutY(76);
        chuTreHan.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B4ECE;");
        getChildren().add(chuTreHan);

        Pane khungNenXam = new Pane();
        khungNenXam.setLayoutX(20);
        khungNenXam.setLayoutY(120);
        khungNenXam.setPrefSize(960, 620);
        khungNenXam.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 8;");
        getChildren().add(khungNenXam);

        Label chuDanhSach = new Label("Danh sách trễ hạn");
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
            filteredData.setPredicate(row -> keyword.isEmpty()
                    || row.getTicketCode().toLowerCase().contains(keyword)
                    || row.getBookCode().toLowerCase().contains(keyword)
                    || row.getBookName().toLowerCase().contains(keyword)
                    || row.getStatus().toLowerCase().contains(keyword));
            veCacDongDuLieu();
        });
        khungNenXam.getChildren().add(txtSearch);

        Separator duongKeLon = new Separator();
        duongKeLon.setLayoutX(20);
        duongKeLon.setLayoutY(74);
        duongKeLon.setPrefWidth(920);
        khungNenXam.getChildren().add(duongKeLon);

        taoTieuDeCot("Mã phiếu", 30, 125, khungNenXam);
        taoTieuDeCot("Mã sách", 155, 125, khungNenXam);
        taoTieuDeCot("Tên sách", 280, 330, khungNenXam);
        taoTieuDeCot("Số lượng", 610, 140, khungNenXam);
        taoTieuDeCot("Trạng thái", 750, 180, khungNenXam);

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

    public void setOnSelectOverdueBook(Consumer<OverdueItem> onSelectOverdueBook) {
        this.onSelectOverdueBook = onSelectOverdueBook;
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

        for (OverdueItem row : filteredData) {
            Pane hang = new Pane();
            hang.setPrefSize(900, 54);
            hang.setStyle("-fx-border-color: transparent transparent #D9D9D9 transparent; -fx-border-width: 1;");

            Label lblTicket = taoOVanBan(row.getTicketCode(), 0, 125, "#000000");
            Label lblCode = taoOVanBan(row.getBookCode(), 125, 125, "#000000");

            Label lblName = taoOVanBan(row.getBookName(), 250, 330, "#0E65C8");
            lblName.setStyle("-fx-font-size: 20px; -fx-text-fill: #0E65C8; -fx-underline: true; -fx-cursor: hand;");
            lblName.setOnMouseClicked(e -> handleOverdueBookClick(row));

            Label lblQty = taoOVanBan(String.valueOf(row.getQuantity()), 580, 140, "#000000");
            Label lblStatus = taoOVanBan(row.getStatus(), 720, 180, "#C62828");

            hang.getChildren().addAll(lblTicket, lblCode, lblName, lblQty, lblStatus);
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

    private void handleOverdueBookClick(OverdueItem item) {
        if (onSelectOverdueBook != null) {
            onSelectOverdueBook.accept(item);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Cảnh báo sách trễ hạn");
            alert.setHeaderText("Sách \"" + item.getBookName() + "\" (" + item.getBookCode() + ") đang trễ hạn");
            alert.setContentText(
                    "Mã phiếu: " + item.getTicketCode() +
                    "\nTrạng thái: " + item.getStatus() +
                    "\nHạn chế áp dụng: Không còn quyền gia hạn trực tuyến hoặc mượn thêm sách mới cho đến khi hoàn tất trả sách/thanh toán phí phạt." +
                    "\nGhi chú: " + item.getPenaltyNote()
            );
            alert.showAndWait();
        }
    }
}
