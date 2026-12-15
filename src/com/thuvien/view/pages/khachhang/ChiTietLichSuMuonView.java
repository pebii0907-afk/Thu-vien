package com.thuvien.view.pages.khachhang;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ChiTietLichSuMuonView extends Application {

    private int quantity = 1;

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1465, 970);
        primaryStage.setTitle("Quản lý mượn / Gia hạn sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1465, 970);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Rectangle 1: Khung nền lớn
        Rectangle rect1 = createRect(7, -3, 1451, 915, 16, "#D9D9D9", 1.0);

        // Tiêu đề "Thư viện"
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(361);
        lblLibrary.setLayoutY(112);
        lblLibrary.setPrefSize(210, 55);
        lblLibrary.setAlignment(Pos.CENTER);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 32));
        lblLibrary.setUnderline(true);

        // "Trang chủ /"
        Label lblHome = new Label("Trang chủ /");
        lblHome.setLayoutX(386);
        lblHome.setLayoutY(174);
        lblHome.setPrefSize(160, 24);
        lblHome.setAlignment(Pos.CENTER_LEFT);
        lblHome.setTextFill(Color.web("#9A9393"));
        lblHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblHome.setUnderline(true);

        // "Quản lý mượn / Lịch sử mượn sách"
        Label lblBorrowMgmt = new Label("Quản lý mượn / Lịch sử mượn sách");
        lblBorrowMgmt.setLayoutX(498);
        lblBorrowMgmt.setLayoutY(167);
        lblBorrowMgmt.setPrefSize(399, 28);
        lblBorrowMgmt.setAlignment(Pos.CENTER_LEFT);
        lblBorrowMgmt.setTextFill(Color.web("#1B4ECE"));
        lblBorrowMgmt.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Rectangle 8: Khung nội dung chính
        Rectangle rect8 = createRect(324, 212, 1112, 688, 8, "#F5F5F5", 1.0);

        // "Chọn gia hạn"
        Label lblSelectRenew = new Label("Chọn gia hạn");
        lblSelectRenew.setLayoutX(312);
        lblSelectRenew.setLayoutY(233);
        lblSelectRenew.setPrefSize(285, 65);
        lblSelectRenew.setAlignment(Pos.CENTER);
        lblSelectRenew.setTextFill(Color.BLACK);
        lblSelectRenew.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 28));

        // Rectangle 9 + Ô tìm kiếm
        Rectangle rect9 = createRect(897, 245, 458, 45, 8, "#D9D9D9", 1.0);
        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm");
        txtSearch.setLayoutX(897);
        txtSearch.setLayoutY(245);
        txtSearch.setPrefSize(458, 45);
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #9A9393;" +
            "-fx-padding: 0 12 0 12;"
        );

        // Đường kẻ phân cách ngang dưới thanh tìm kiếm / tiêu đề
        Line divider = new Line(324, 309, 1436, 309);
        divider.setStroke(Color.web("#9A9393"));
        divider.setStrokeWidth(1.5);

        // Rectangle 40: Khung ảnh & mô tả sách bên trái
        Rectangle rect40 = createRect(376, 360, 268, 386, 0, "#D9D9D9", 0.7);

        Label lblBookDesc = new Label("Mô tả sách");
        lblBookDesc.setLayoutX(397);
        lblBookDesc.setLayoutY(586);
        lblBookDesc.setPrefSize(226, 43);
        lblBookDesc.setAlignment(Pos.CENTER_LEFT);
        lblBookDesc.setTextFill(Color.BLACK);
        lblBookDesc.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));

        Label lblPrice = new Label("Giá thành");
        lblPrice.setLayoutX(455);
        lblPrice.setLayoutY(696);
        lblPrice.setPrefSize(159, 43);
        lblPrice.setAlignment(Pos.CENTER_LEFT);
        lblPrice.setTextFill(Color.BLACK);
        lblPrice.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));

        // Rectangle 41: Thanh số lượng
        Rectangle rect41 = createRect(720, 359.5, 625, 59, 0, "#D9D9D9", 0.4);

        Label lblQuantityTitle = new Label("Số lượng");
        lblQuantityTitle.setLayoutX(746);
        lblQuantityTitle.setLayoutY(374);
        lblQuantityTitle.setPrefSize(184, 27);
        lblQuantityTitle.setAlignment(Pos.CENTER_LEFT);
        lblQuantityTitle.setTextFill(Color.BLACK);
        lblQuantityTitle.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));

        // Nút giảm (-), ô hiển thị số lượng, nút tăng (+)
        Button btnMinus = new Button("-");
        btnMinus.setLayoutX(928);
        btnMinus.setLayoutY(369);
        btnMinus.setPrefSize(41, 37);
        btnMinus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnMinus.setStyle("-fx-background-color: #D9D9D9; -fx-text-fill: #000000; -fx-background-radius: 0;");

        Label lblQuantityValue = new Label(String.valueOf(quantity));
        lblQuantityValue.setLayoutX(985);
        lblQuantityValue.setLayoutY(369);
        lblQuantityValue.setPrefSize(41, 37);
        lblQuantityValue.setAlignment(Pos.CENTER);
        lblQuantityValue.setTextFill(Color.BLACK);
        lblQuantityValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblQuantityValue.setStyle("-fx-background-color: rgba(217, 217, 217, 0.67);");

        Button btnPlus = new Button("+");
        btnPlus.setLayoutX(1041);
        btnPlus.setLayoutY(369);
        btnPlus.setPrefSize(40, 37);
        btnPlus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnPlus.setStyle("-fx-background-color: #D9D9D9; -fx-text-fill: #000000; -fx-background-radius: 0;");

        btnMinus.setOnAction(e -> {
            if (quantity > 1) {
                quantity--;
                lblQuantityValue.setText(String.valueOf(quantity));
            }
        });

        btnPlus.setOnAction(e -> {
            quantity++;
            lblQuantityValue.setText(String.valueOf(quantity));
        });

        // Rectangle 42: Khung thông tin mượn / gia hạn
        Rectangle rect42 = createRect(720, 450, 268, 296, 0, "#D9D9D9", 0.7);

        Label lblInfo = new Label("Thông tin");
        lblInfo.setLayoutX(742);
        lblInfo.setLayoutY(480);
        lblInfo.setPrefSize(220, 30);
        lblInfo.setAlignment(Pos.CENTER_LEFT);
        lblInfo.setTextFill(Color.BLACK);
        lblInfo.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Label lblBorrowDate = createInfoLabel("Ngày mượn", 742, 514);
        Label lblOldDueDate = createInfoLabel("Ngày hẹn trả cũ", 742, 546);
        Label lblNewDueDate = createInfoLabel("Ngày hẹn trả mới", 742, 578);

        // Rectangle 43 + Nút "Thêm vào danh sách"
        Rectangle rect43 = createRect(723, 830, 268, 59, 0, "#D9D9D9", 0.7);

        Button btnAddToList = new Button("Thêm vào danh sách");
        btnAddToList.setLayoutX(723);
        btnAddToList.setLayoutY(830);
        btnAddToList.setPrefSize(268, 59);
        btnAddToList.setAlignment(Pos.CENTER);
        btnAddToList.setTextFill(Color.BLACK);
        btnAddToList.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnAddToList.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");

        btnAddToList.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thông báo");
            alert.setHeaderText(null);
            alert.setContentText("Đã thêm vào danh sách gia hạn với số lượng: " + quantity);
            alert.showAndWait();
        });

        // Nhãn "09********" ở cuối
        Label lblPhone = new Label("09********");
        lblPhone.setLayoutX(992);
        lblPhone.setLayoutY(906);
        lblPhone.setPrefSize(302, 55);
        lblPhone.setAlignment(Pos.CENTER);
        lblPhone.setTextFill(Color.BLACK);
        lblPhone.setFont(Font.font("Inter", FontWeight.MEDIUM, 24));

        root.getChildren().addAll(
            rect1, lblLibrary, lblHome, lblBorrowMgmt, rect8,
            lblSelectRenew, rect9, txtSearch, divider,
            rect40, lblBookDesc, lblPrice,
            rect41, lblQuantityTitle, btnMinus, lblQuantityValue, btnPlus,
            rect42, lblInfo, lblBorrowDate, lblOldDueDate, lblNewDueDate,
            rect43, btnAddToList, lblPhone
        );

        return root;
    }

    private Rectangle createRect(double x, double y, double w, double h, double radius, String hexColor, double opacity) {
        Rectangle r = new Rectangle(w, h);
        r.setLayoutX(x);
        r.setLayoutY(y);
        r.setArcWidth(radius * 2);
        r.setArcHeight(radius * 2);
        r.setFill(Color.web(hexColor));
        r.setOpacity(opacity);
        return r;
    }

    private Label createInfoLabel(String text, double x, double y) {
        Label lbl = new Label(text);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setPrefSize(230, 30);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.LIGHT, 20));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}