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

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Quản lý mượn / Gia hạn sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề "Thư viện"
        Label lblLibrary = new Label("Thư viện");
        lblLibrary.setLayoutX(24);
        lblLibrary.setLayoutY(10);
        lblLibrary.setPrefSize(210, 44);
        lblLibrary.setAlignment(Pos.CENTER_LEFT);
        lblLibrary.setTextFill(Color.web("#1B4ECE"));
        lblLibrary.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblLibrary.setUnderline(true);

        // "Trang chủ /"
        Label lblHome = new Label("Trang chủ /");
        lblHome.setLayoutX(24);
        lblHome.setLayoutY(54);
        lblHome.setPrefSize(112, 24);
        lblHome.setAlignment(Pos.CENTER_LEFT);
        lblHome.setTextFill(Color.web("#9A9393"));
        lblHome.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        lblHome.setUnderline(true);

        // "Quản lý mượn / Lịch sử mượn sách"
        Label lblBorrowMgmt = new Label("Quản lý mượn / Lịch sử mượn sách");
        lblBorrowMgmt.setLayoutX(136);
        lblBorrowMgmt.setLayoutY(54);
        lblBorrowMgmt.setPrefSize(380, 24);
        lblBorrowMgmt.setAlignment(Pos.CENTER_LEFT);
        lblBorrowMgmt.setTextFill(Color.web("#1B4ECE"));
        lblBorrowMgmt.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        // Khung nội dung chính
        Rectangle rect8 = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // "Chọn gia hạn"
        Label lblSelectRenew = new Label("Chọn gia hạn");
        lblSelectRenew.setLayoutX(36);
        lblSelectRenew.setLayoutY(106);
        lblSelectRenew.setPrefSize(260, 46);
        lblSelectRenew.setAlignment(Pos.CENTER_LEFT);
        lblSelectRenew.setTextFill(Color.BLACK);
        lblSelectRenew.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 26));

        // Ô tìm kiếm
        Rectangle rect9 = createRect(584, 108, 420, 42, 8, "#D9D9D9", 1.0);
        TextField txtSearch = new TextField();
        txtSearch.setPromptText("Tìm kiếm");
        txtSearch.setLayoutX(584);
        txtSearch.setLayoutY(108);
        txtSearch.setPrefSize(420, 42);
        txtSearch.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #757575;" +
            "-fx-padding: 0 12 0 12;"
        );

        // Đường kẻ phân cách ngang dưới thanh tìm kiếm / tiêu đề
        Line divider = new Line(32, 164, 1008, 164);
        divider.setStroke(Color.web("#9A9393"));
        divider.setStrokeWidth(1.5);

        // Khung ảnh & mô tả sách bên trái
        Rectangle rect40 = createRect(56, 192, 280, 380, 0, "#D9D9D9", 0.7);

        Label lblBookDesc = new Label("Mô tả sách");
        lblBookDesc.setLayoutX(76);
        lblBookDesc.setLayoutY(390);
        lblBookDesc.setPrefSize(240, 36);
        lblBookDesc.setAlignment(Pos.CENTER_LEFT);
        lblBookDesc.setTextFill(Color.BLACK);
        lblBookDesc.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        Label lblPrice = new Label("Giá thành");
        lblPrice.setLayoutX(76);
        lblPrice.setLayoutY(500);
        lblPrice.setPrefSize(240, 36);
        lblPrice.setAlignment(Pos.CENTER_LEFT);
        lblPrice.setTextFill(Color.BLACK);
        lblPrice.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        // Thanh số lượng
        Rectangle rect41 = createRect(380, 192, 604, 58, 0, "#D9D9D9", 0.4);

        Label lblQuantityTitle = new Label("Số lượng");
        lblQuantityTitle.setLayoutX(404);
        lblQuantityTitle.setLayoutY(206);
        lblQuantityTitle.setPrefSize(150, 30);
        lblQuantityTitle.setAlignment(Pos.CENTER_LEFT);
        lblQuantityTitle.setTextFill(Color.BLACK);
        lblQuantityTitle.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        // Nút giảm (-), ô hiển thị số lượng, nút tăng (+)
        Button btnMinus = new Button("-");
        btnMinus.setLayoutX(576);
        btnMinus.setLayoutY(202);
        btnMinus.setPrefSize(41, 37);
        btnMinus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnMinus.setStyle("-fx-background-color: #D9D9D9; -fx-text-fill: #000000; -fx-background-radius: 0; -fx-cursor: hand;");

        Label lblQuantityValue = new Label(String.valueOf(quantity));
        lblQuantityValue.setLayoutX(632);
        lblQuantityValue.setLayoutY(202);
        lblQuantityValue.setPrefSize(46, 37);
        lblQuantityValue.setAlignment(Pos.CENTER);
        lblQuantityValue.setTextFill(Color.BLACK);
        lblQuantityValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblQuantityValue.setStyle("-fx-background-color: rgba(217, 217, 217, 0.67);");

        Button btnPlus = new Button("+");
        btnPlus.setLayoutX(692);
        btnPlus.setLayoutY(202);
        btnPlus.setPrefSize(40, 37);
        btnPlus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnPlus.setStyle("-fx-background-color: #D9D9D9; -fx-text-fill: #000000; -fx-background-radius: 0; -fx-cursor: hand;");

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

        // Khung thông tin mượn / gia hạn
        Rectangle rect42 = createRect(380, 276, 320, 296, 0, "#D9D9D9", 0.7);

        Label lblInfo = new Label("Thông tin");
        lblInfo.setLayoutX(404);
        lblInfo.setLayoutY(302);
        lblInfo.setPrefSize(270, 30);
        lblInfo.setAlignment(Pos.CENTER_LEFT);
        lblInfo.setTextFill(Color.BLACK);
        lblInfo.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Label lblBorrowDate = createInfoLabel("Ngày mượn", 404, 344);
        Label lblOldDueDate = createInfoLabel("Ngày hẹn trả cũ", 404, 384);
        Label lblNewDueDate = createInfoLabel("Ngày hẹn trả mới", 404, 424);

        // Nút "Thêm vào danh sách"
        Rectangle rect43 = createRect(380, 616, 268, 56, 6, "#D9D9D9", 0.7);

        Button btnAddToList = new Button("Thêm vào danh sách");
        btnAddToList.setLayoutX(380);
        btnAddToList.setLayoutY(616);
        btnAddToList.setPrefSize(268, 56);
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

        // Nhãn "09********"
        Label lblPhone = new Label("09********");
        lblPhone.setLayoutX(720);
        lblPhone.setLayoutY(620);
        lblPhone.setPrefSize(260, 48);
        lblPhone.setAlignment(Pos.CENTER);
        lblPhone.setTextFill(Color.BLACK);
        lblPhone.setFont(Font.font("Inter", FontWeight.MEDIUM, 22));

        root.getChildren().addAll(
            lblLibrary, lblHome, lblBorrowMgmt, rect8,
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
        lbl.setPrefSize(270, 30);
        lbl.setAlignment(Pos.CENTER_LEFT);
        lbl.setTextFill(Color.BLACK);
        lbl.setFont(Font.font("Inter", FontWeight.LIGHT, 18));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}