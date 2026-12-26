package com.thuvien.view.pages.quanlymuon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

public class XoaPhieuMuonView extends Pane {

    private Label cauHoiXacNhan;
    private Label nhanThongTinXoa;
    private Button nutCo;
    private Button nutKhong;

    public XoaPhieuMuonView() {
       
        setPrefSize(1123, 832);
        setStyle("-fx-background-color: rgba(0, 0, 0, 0.35);");

       
        Pane hopThoai = new Pane();
        hopThoai.setLayoutX(274);
        hopThoai.setLayoutY(280);
        hopThoai.setPrefSize(575, 260);
        hopThoai.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #9A9393; -fx-border-width: 2; -fx-background-radius: 8; -fx-border-radius: 8;");
        getChildren().add(hopThoai);

     
        cauHoiXacNhan = new Label("Bạn có chắc chắn muốn xóa không?");
        cauHoiXacNhan.setLayoutX(20);
        cauHoiXacNhan.setLayoutY(40);
        cauHoiXacNhan.setPrefSize(535, 45);
        cauHoiXacNhan.setAlignment(Pos.CENTER);
        cauHoiXacNhan.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: #000000;");
        hopThoai.getChildren().add(cauHoiXacNhan);

   
        nhanThongTinXoa = new Label("");
        nhanThongTinXoa.setLayoutX(20);
        nhanThongTinXoa.setLayoutY(92);
        nhanThongTinXoa.setPrefSize(535, 32);
        nhanThongTinXoa.setAlignment(Pos.CENTER);
        nhanThongTinXoa.setStyle("-fx-font-size: 18px; -fx-text-fill: #555555;");
        hopThoai.getChildren().add(nhanThongTinXoa);

   
        nutCo = new Button("Có");
        nutCo.setLayoutX(115);
        nutCo.setLayoutY(155);
        nutCo.setPrefSize(130, 48);
        nutCo.setStyle("-fx-background-color: #3765EF; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        hopThoai.getChildren().add(nutCo);

   
        nutKhong = new Button("Không");
        nutKhong.setLayoutX(330);
        nutKhong.setLayoutY(155);
        nutKhong.setPrefSize(130, 48);
        nutKhong.setStyle("-fx-background-color: #3765EF; -fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #FFFFFF; -fx-cursor: hand;");
        hopThoai.getChildren().add(nutKhong);
    }

 
    public void setThongTinPhieuMuon(String maPhieu, String thongTinChiTiet) {
        nhanThongTinXoa.setText("Phiếu: " + maPhieu + " - " + thongTinChiTiet);
    }

    public Button getBtnCo() { return nutCo; }
    public Button getBtnKhong() { return nutKhong; }
}
