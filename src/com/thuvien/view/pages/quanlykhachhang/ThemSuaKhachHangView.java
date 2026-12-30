package com.thuvien.view.pages.quanlykhachhang;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ThemSuaKhachHangView extends Pane {

    private Button nutQuanLyKH;
    private Button nutQuayLai;
    private Button nutLuu;
    private Label nhanCheDo;

    private TextField oHoTen;
    private TextField oNgaySinh;
    private TextField oCccd;
    private TextField oDiaChi;
    private TextField oSdt;
    private TextField oEmail;
    private PasswordField oMatKhau;

    private Runnable suKienVeQuanLyKH;

    public ThemSuaKhachHangView() {
   
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

      
        nutQuanLyKH = new Button("Trang chủ / Quản lý KH /");
        nutQuanLyKH.setLayoutX(30);
        nutQuanLyKH.setLayoutY(24);
        nutQuanLyKH.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-cursor: hand;");
        nutQuanLyKH.setOnAction(e -> {
            if (suKienVeQuanLyKH != null) suKienVeQuanLyKH.run();
        });
        getChildren().add(nutQuanLyKH);

        nhanCheDo = new Label("Thêm/sửa KH");
        nhanCheDo.setLayoutX(282);
        nhanCheDo.setLayoutY(30);
        nhanCheDo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8;");
        getChildren().add(nhanCheDo);

    
        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(830);
        nutQuayLai.setLayoutY(22);
        nutQuayLai.setPrefSize(130, 44);
        nutQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 10; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

  
        Label tieuDeChinh = new Label("Thông tin KH");
        tieuDeChinh.setLayoutX(40);
        tieuDeChinh.setLayoutY(80);
        tieuDeChinh.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

     
        taoNhan("Họ tên", 45, 145);
        oHoTen = taoONhap("", 45, 182, 410, 46);

        taoNhan("Ngày tháng năm sinh", 45, 252);
        oNgaySinh = taoONhap("DD/MM/YYYY", 45, 289, 410, 46);

        taoNhan("CCCD", 45, 359);
        oCccd = taoONhap("", 45, 396, 410, 46);

        taoNhan("Địa chỉ thường trú", 45, 466);
        oDiaChi = taoONhap("", 45, 503, 410, 48);

   
        taoNhan("SĐT", 545, 145);
        oSdt = taoONhap("", 545, 182, 410, 46);

        taoNhan("Email", 545, 252);
        oEmail = taoONhap("", 545, 289, 410, 46);

        taoNhan("Mật khẩu", 545, 359);
        oMatKhau = new PasswordField();
        oMatKhau.setLayoutX(545);
        oMatKhau.setLayoutY(396);
        oMatKhau.setPrefSize(410, 48);
        oMatKhau.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 16; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        getChildren().add(oMatKhau);

     
        Label goiYMatKhau = new Label("Mật khẩu gồm 8 ký tự, 1 chữ cái viết hoa");
        goiYMatKhau.setLayoutX(545);
        goiYMatKhau.setLayoutY(452);
        goiYMatKhau.setStyle("-fx-font-size: 17px; -fx-text-fill: #7E7474;");
        getChildren().add(goiYMatKhau);

    
        nutLuu = new Button("Lưu");
        nutLuu.setLayoutX(760);
        nutLuu.setLayoutY(640);
        nutLuu.setPrefSize(195, 50);
        nutLuu.setStyle("-fx-background-color: #0E77EF; -fx-background-radius: 16; -fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #F5F5F5; -fx-cursor: hand;");
        getChildren().add(nutLuu);

   
        nutLuu.setOnAction(e -> {
            if (oHoTen.getText().trim().isEmpty()) {
                Alert canhBao = new Alert(Alert.AlertType.WARNING);
                canhBao.setHeaderText(null);
                canhBao.setContentText("Vui lòng nhập Họ tên khách hàng!");
                canhBao.showAndWait();
                return;
            }
            Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
            thongBao.setHeaderText(null);
            thongBao.setContentText("Đã lưu thông tin khách hàng: " + oHoTen.getText().trim());
            thongBao.showAndWait();
        });
    }

    private void taoNhan(String chu, double x, double y) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);
    }

    private TextField taoONhap(String giaTri, double x, double y, double rong, double cao) {
        TextField tf = new TextField(giaTri);
        tf.setLayoutX(x);
        tf.setLayoutY(y);
        tf.setPrefSize(rong, cao);
        tf.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 16; -fx-font-size: 19px; -fx-padding: 0 15 0 15;");
        getChildren().add(tf);
        return tf;
    }

  
    public void setCheDoThemMoi() {
        nhanCheDo.setText("Thêm KH");
        oHoTen.clear();
        oNgaySinh.clear();
        oCccd.clear();
        oDiaChi.clear();
        oSdt.clear();
        oEmail.clear();
        oMatKhau.clear();
    }

    public void setCheDoChinhSua(String hoTen, String ngaySinh, String cccd, String diaChi, String sdt, String email) {
        nhanCheDo.setText("Sửa KH");
        oHoTen.setText(hoTen);
        oNgaySinh.setText(ngaySinh);
        oCccd.setText(cccd);
        oDiaChi.setText(diaChi);
        oSdt.setText(sdt);
        oEmail.setText(email);
        oMatKhau.clear();
    }

    public void setOnNavigateQuanLyKH(Runnable suKien) { this.suKienVeQuanLyKH = suKien; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnLuu() { return nutLuu; }
    public TextField getOHoTen() { return oHoTen; }
    public TextField getONgaySinh() { return oNgaySinh; }
    public TextField getOCccd() { return oCccd; }
    public TextField getODiaChi() { return oDiaChi; }
    public TextField getOSdt() { return oSdt; }
    public TextField getOEmail() { return oEmail; }
    public PasswordField getOMatKhau() { return oMatKhau; }
}
