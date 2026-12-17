package com.thuvien.view.pages.quanlykhachhang;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class XoaKhachHangView extends Pane {

    private Label cauHoiXacNhan;
    private Label nhanThongTinKH;
    private Button nutCo;
    private Button nutKhong;

    public XoaKhachHangView() {
        // BƯỚC 1: Lớp phủ nền mờ chuẩn 1000 x 760 vừa khít contentArea của MainView
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: rgba(0, 0, 0, 0.35);");

        // BƯỚC 2: Hộp thoại xác nhận màu trắng (Rectangle 35: 560 x 260) căn chính giữa vùng 1000 x 760
        Pane hopThoai = new Pane();
        hopThoai.setLayoutX(220);
        hopThoai.setLayoutY(250);
        hopThoai.setPrefSize(560, 260);
        hopThoai.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #9A9393; -fx-border-width: 2; -fx-background-radius: 8; -fx-border-radius: 8;");
        getChildren().add(hopThoai);

        // Câu hỏi xác nhận (sửa đủ chữ "Bạn có chắc chắn muốn xóa không?")
        cauHoiXacNhan = new Label("Bạn có chắc chắn muốn xóa không?");
        cauHoiXacNhan.setLayoutX(20);
        cauHoiXacNhan.setLayoutY(42);
        cauHoiXacNhan.setPrefSize(520, 42);
        cauHoiXacNhan.setAlignment(Pos.CENTER);
        cauHoiXacNhan.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        hopThoai.getChildren().add(cauHoiXacNhan);

        // Dòng hiển thị mã KH & tên KH sắp xóa (để MainView truyền dữ liệu vào)
        nhanThongTinKH = new Label("");
        nhanThongTinKH.setLayoutX(20);
        nhanThongTinKH.setLayoutY(92);
        nhanThongTinKH.setPrefSize(520, 32);
        nhanThongTinKH.setAlignment(Pos.CENTER);
        nhanThongTinKH.setStyle("-fx-font-size: 18px; -fx-text-fill: #555555;");
        hopThoai.getChildren().add(nhanThongTinKH);

        // BƯỚC 3: 2 nút "Có" (Rectangle 36) và "Không" (Rectangle 46) màu #1B4ECE, căn đối xứng
        nutCo = new Button("Có");
        nutCo.setLayoutX(105);
        nutCo.setLayoutY(155);
        nutCo.setPrefSize(135, 48);
        nutCo.setStyle("-fx-background-color: #1B4ECE; -fx-background-radius: 6; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        hopThoai.getChildren().add(nutCo);

        nutKhong = new Button("Không");
        nutKhong.setLayoutX(320);
        nutKhong.setLayoutY(155);
        nutKhong.setPrefSize(135, 48);
        nutKhong.setStyle("-fx-background-color: #1B4ECE; -fx-background-radius: 6; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        hopThoai.getChildren().add(nutKhong);
    }

    // Các hàm kết nối với MainView.java
    public void setThongTinKhachHang(String maKH, String tenKH) {
        nhanThongTinKH.setText("Khách hàng: " + maKH + " - " + tenKH);
    }

    public Button getBtnCo() { return nutCo; }
    public Button getBtnKhong() { return nutKhong; }
}