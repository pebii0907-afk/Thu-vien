package com.thuvien.view.pages.quanlysach;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class ThemSuaSachView extends Pane {

    private Button nutQuanLySach;
    private Button nutQuayLai;
    private Button nutLuu;
    private Label nhanCheDo;

    private TextField oTenSach;
    private TextField oNgayXuatBan;
    private TextField oTheLoai;
    private TextField oNhaXuatBan;
    private TextField oSoLuong;
    private TextField oViTriLuuTru;

    private Runnable suKienVeQuanLySach;

    public ThemSuaSachView() {
     
        setPrefSize(1000, 760);
        setStyle("-fx-background-color: #FFFFFF;");

     
        nutQuanLySach = new Button("Trang chủ / Quản lý sách /");
        nutQuanLySach.setLayoutX(30);
        nutQuanLySach.setLayoutY(28);
        nutQuanLySach.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #9A9393; -fx-cursor: hand;");
        nutQuanLySach.setOnAction(e -> {
            if (suKienVeQuanLySach != null) suKienVeQuanLySach.run();
        });
        getChildren().add(nutQuanLySach);

        nhanCheDo = new Label("Thêm/sửa sách");
        nhanCheDo.setLayoutX(292);
        nhanCheDo.setLayoutY(34);
        nhanCheDo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0E65C8;");
        getChildren().add(nhanCheDo);

  
        nutQuayLai = new Button("← Quay lại");
        nutQuayLai.setLayoutX(830);
        nutQuayLai.setLayoutY(26);
        nutQuayLai.setPrefSize(130, 44);
        nutQuayLai.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 10; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
        getChildren().add(nutQuayLai);

   
        Label tieuDeChinh = new Label("Thông tin sách");
        tieuDeChinh.setLayoutX(40);
        tieuDeChinh.setLayoutY(88);
        tieuDeChinh.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(tieuDeChinh);

    
        taoNhan("Tên sách", 45, 165, true);
        oTenSach = taoONhap("", 45, 205, 410, 48);

        taoNhan("Ngày xuất bản", 45, 285, false);
        oNgayXuatBan = taoONhap("DD/MM/YYYY", 45, 325, 410, 48);

        taoNhan("Thể loại", 45, 405, false);
        oTheLoai = taoONhap("", 45, 445, 410, 48);

  
        taoNhan("NXB", 545, 165, false);
        oNhaXuatBan = taoONhap("", 545, 205, 410, 48);

        taoNhan("Số lượng", 545, 285, false);
        oSoLuong = taoONhap("1", 545, 325, 410, 48);

        taoNhan("Vị trí lưu trữ", 545, 405, false);
        oViTriLuuTru = taoONhap("", 545, 445, 410, 48);

      
        nutLuu = new Button("Lưu");
        nutLuu.setLayoutX(760);
        nutLuu.setLayoutY(565);
        nutLuu.setPrefSize(195, 50);
        nutLuu.setStyle("-fx-background-color: #0E77EF; -fx-background-radius: 16; -fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #F5F5F5; -fx-cursor: hand;");
        getChildren().add(nutLuu);

   
        nutLuu.setOnAction(e -> {
            if (oTenSach.getText().trim().isEmpty()) {
                Alert canhBao = new Alert(Alert.AlertType.WARNING);
                canhBao.setHeaderText(null);
                canhBao.setContentText("Vui lòng nhập Tên sách (trường có dấu *)!");
                canhBao.showAndWait();
                return;
            }
            Alert thongBao = new Alert(Alert.AlertType.INFORMATION);
            thongBao.setHeaderText(null);
            thongBao.setContentText("Đã lưu thông tin sách: " + oTenSach.getText().trim());
            thongBao.showAndWait();
        });
    }

    private void taoNhan(String chu, double x, double y, boolean batBuoc) {
        Label lbl = new Label(chu);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        getChildren().add(lbl);

    
        if (batBuoc) {
            Label dauSao = new Label("*");
            dauSao.setLayoutX(x + 105);
            dauSao.setLayoutY(y);
            dauSao.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #F00707;");
            getChildren().add(dauSao);
        }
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
        nhanCheDo.setText("Thêm sách");
        oTenSach.clear();
        oNgayXuatBan.clear();
        oTheLoai.clear();
        oNhaXuatBan.clear();
        oSoLuong.setText("1");
        oViTriLuuTru.clear();
    }

    public void setCheDoChinhSua(String tenSach, String ngayXB, String theLoai, String nxb, String soLuong, String viTri) {
        nhanCheDo.setText("Sửa sách");
        oTenSach.setText(tenSach);
        oNgayXuatBan.setText(ngayXB);
        oTheLoai.setText(theLoai);
        oNhaXuatBan.setText(nxb);
        oSoLuong.setText(soLuong);
        oViTriLuuTru.setText(viTri);
    }

    public void setOnNavigateQuanLySach(Runnable suKien) { this.suKienVeQuanLySach = suKien; }
    public Button getBtnQuayLai() { return nutQuayLai; }
    public Button getBtnLuu() { return nutLuu; }
    public TextField getOTenSach() { return oTenSach; }
    public TextField getONgayXuatBan() { return oNgayXuatBan; }
    public TextField getOTheLoai() { return oTheLoai; }
    public TextField getONhaXuatBan() { return oNhaXuatBan; }
    public TextField getOSoLuong() { return oSoLuong; }
    public TextField getOViTriLuuTru() { return oViTriLuuTru; }
}
