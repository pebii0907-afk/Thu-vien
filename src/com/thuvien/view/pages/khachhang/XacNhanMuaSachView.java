package com.thuvien.view.pages.khachhang;

import com.thuvien.dao.HoaDonMuaDAO;
import com.thuvien.dao.SachDAO;
import com.thuvien.model.ChiTietHoaDon;
import com.thuvien.model.HoaDonMua;
import com.thuvien.util.SessionManager;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Locale;

public class XacNhanMuaSachView extends Application {

    private String maSach;
    private String bookTitle = "Tin học đại cương";
    private String authorName = "Nguyễn Văn A";
    private int soldCount = 10;
    private long unitPrice = 100_000L;
    private int quantity = 1;

    private Label lblQuantityValue;
    private Label lblSubtotalValue;

    public XacNhanMuaSachView() {
    }

    public XacNhanMuaSachView(String maSach, String bookTitle, String authorName, int soldCount, long unitPrice) {
        this.maSach = maSach;
        this.bookTitle = bookTitle != null ? bookTitle : "";
        this.authorName = authorName != null && !authorName.isBlank() ? authorName : "Chưa cập nhật";
        this.soldCount = soldCount;
        this.unitPrice = unitPrice;
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Chi tiết mua sách - JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // ================= TIÊU ĐỀ TRANG, TÌM KIẾM & NÚT MUA SÁCH =================
        Label lblPageTitle = new Label("Thư viện");
        lblPageTitle.setLayoutX(24);
        lblPageTitle.setLayoutY(10);
        lblPageTitle.setPrefSize(210, 44);
        lblPageTitle.setAlignment(Pos.CENTER_LEFT);
        lblPageTitle.setTextFill(Color.web("#1B4ECE"));
        lblPageTitle.setFont(Font.font("Inter", FontWeight.BOLD, FontPosture.ITALIC, 30));
        lblPageTitle.setUnderline(true);

        Label lblBreadcrumb = new Label("Mua sách");
        lblBreadcrumb.setLayoutX(24);
        lblBreadcrumb.setLayoutY(54);
        lblBreadcrumb.setPrefSize(180, 26);
        lblBreadcrumb.setAlignment(Pos.CENTER_LEFT);
        lblBreadcrumb.setTextFill(Color.web("#1B4ECE"));
        lblBreadcrumb.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));
        lblBreadcrumb.setUnderline(true);

        Rectangle rectSearchBg = createRect(360, 24, 420, 44, 10, "#E5E7EB", 1.0);

        TextField txtSearch = new TextField();
        txtSearch.setLayoutX(360);
        txtSearch.setLayoutY(24);
        txtSearch.setPrefSize(420, 44);
        txtSearch.setPromptText("Tìm kiếm sách...");
        txtSearch.setFont(Font.font("Inter", FontWeight.MEDIUM, 16));
        txtSearch.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #000000;" +
            "-fx-prompt-text-fill: #6B7280;" +
            "-fx-padding: 0 14 0 14;"
        );

        Rectangle rectTopBuy = createRect(816, 18, 200, 54, 8, "#EAEAEA", 1.0);
        rectTopBuy.setStroke(Color.web("#0E65C8"));
        rectTopBuy.setStrokeWidth(1.0);

        Button btnTopBuy = new Button("Mua sách");
        btnTopBuy.setLayoutX(816);
        btnTopBuy.setLayoutY(18);
        btnTopBuy.setPrefSize(200, 54);
        btnTopBuy.setAlignment(Pos.CENTER);
        btnTopBuy.setTextFill(Color.BLACK);
        btnTopBuy.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnTopBuy.setUnderline(true);
        btnTopBuy.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnTopBuy.setOnAction(e -> showInfo("Mua sách", "Đang ở trang mua sách."));

        // ================= KHUNG NỘI DUNG CHÍNH =================
        Rectangle rectMainCard = createRect(16, 94, 1008, 620, 8, "#F5F5F5", 1.0);

        // Khung ảnh & mô tả sản phẩm bên trái
        Rectangle rectProductBox = createRect(56, 134, 300, 390, 0, "#FFFFFF", 1.0);

        Label lblProductDesc = new Label("Mô tả sản phẩm");
        lblProductDesc.setLayoutX(86);
        lblProductDesc.setLayoutY(350);
        lblProductDesc.setPrefSize(240, 30);
        lblProductDesc.setAlignment(Pos.CENTER_LEFT);
        lblProductDesc.setTextFill(Color.BLACK);
        lblProductDesc.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        // Khung thông tin sách bên phải trên
        Rectangle rectBookInfoBox = createRect(410, 134, 560, 186, 0, "#FFFFFF", 1.0);

        Label lblBookName = new Label("Sách: " + bookTitle);
        lblBookName.setLayoutX(442);
        lblBookName.setLayoutY(152);
        lblBookName.setPrefSize(500, 28);
        lblBookName.setAlignment(Pos.CENTER_LEFT);
        lblBookName.setTextFill(Color.BLACK);
        lblBookName.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        Label lblAuthor = new Label("Tác giả: " + authorName);
        lblAuthor.setLayoutX(442);
        lblAuthor.setLayoutY(188);
        lblAuthor.setPrefSize(500, 28);
        lblAuthor.setAlignment(Pos.CENTER_LEFT);
        lblAuthor.setTextFill(Color.BLACK);
        lblAuthor.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        Label lblSold = new Label("Đã bán: " + soldCount);
        lblSold.setLayoutX(442);
        lblSold.setLayoutY(224);
        lblSold.setPrefSize(300, 28);
        lblSold.setAlignment(Pos.CENTER_LEFT);
        lblSold.setTextFill(Color.BLACK);
        lblSold.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 18));

        Label lblUnitPrice = new Label(formatCurrency(unitPrice));
        lblUnitPrice.setLayoutX(442);
        lblUnitPrice.setLayoutY(262);
        lblUnitPrice.setPrefSize(300, 28);
        lblUnitPrice.setAlignment(Pos.CENTER_LEFT);
        lblUnitPrice.setTextFill(Color.web("#D42222"));
        lblUnitPrice.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Khung số lượng & tạm tính bên phải dưới
        Rectangle rectOrderBox = createRect(410, 338, 560, 186, 0, "#FFFFFF", 1.0);

        Label lblQuantityTitle = new Label("Số lượng:");
        lblQuantityTitle.setLayoutX(442);
        lblQuantityTitle.setLayoutY(356);
        lblQuantityTitle.setPrefSize(150, 28);
        lblQuantityTitle.setAlignment(Pos.CENTER_LEFT);
        lblQuantityTitle.setTextFill(Color.BLACK);
        lblQuantityTitle.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        Button btnMinus = new Button("-");
        btnMinus.setLayoutX(442);
        btnMinus.setLayoutY(396);
        btnMinus.setPrefSize(41, 37);
        btnMinus.setAlignment(Pos.CENTER);
        btnMinus.setTextFill(Color.BLACK);
        btnMinus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnMinus.setStyle("-fx-background-color: #EAEAEA; -fx-background-radius: 0; -fx-cursor: hand; -fx-padding: 0;");

        lblQuantityValue = new Label(String.valueOf(quantity));
        lblQuantityValue.setLayoutX(498);
        lblQuantityValue.setLayoutY(396);
        lblQuantityValue.setPrefSize(46, 37);
        lblQuantityValue.setAlignment(Pos.CENTER);
        lblQuantityValue.setTextFill(Color.BLACK);
        lblQuantityValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        lblQuantityValue.setStyle("-fx-background-color: rgba(217, 217, 217, 0.67);");

        Button btnPlus = new Button("+");
        btnPlus.setLayoutX(558);
        btnPlus.setLayoutY(396);
        btnPlus.setPrefSize(41, 37);
        btnPlus.setAlignment(Pos.CENTER);
        btnPlus.setTextFill(Color.BLACK);
        btnPlus.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        btnPlus.setStyle("-fx-background-color: #D9D9D9; -fx-background-radius: 0; -fx-cursor: hand; -fx-padding: 0;");

        btnMinus.setOnAction(e -> {
            if (quantity > 1) {
                quantity--;
                updateQuantityAndSubtotal();
            }
        });

        btnPlus.setOnAction(e -> {
            quantity++;
            updateQuantityAndSubtotal();
        });

        Label lblSubtotalTitle = new Label("Tạm tính");
        lblSubtotalTitle.setLayoutX(442);
        lblSubtotalTitle.setLayoutY(458);
        lblSubtotalTitle.setPrefSize(110, 28);
        lblSubtotalTitle.setAlignment(Pos.CENTER_LEFT);
        lblSubtotalTitle.setTextFill(Color.BLACK);
        lblSubtotalTitle.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));

        lblSubtotalValue = new Label(formatCurrency(unitPrice * quantity));
        lblSubtotalValue.setLayoutX(558);
        lblSubtotalValue.setLayoutY(458);
        lblSubtotalValue.setPrefSize(280, 28);
        lblSubtotalValue.setAlignment(Pos.CENTER_LEFT);
        lblSubtotalValue.setTextFill(Color.web("#D42222"));
        lblSubtotalValue.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));

        // Chỉ giữ nút "Mua ngay" (đã bỏ "Thêm vào giỏ hàng")
        Rectangle rectBuyNow = createRect(410, 560, 560, 62, 6, "#EC0D0D", 0.85);

        Button btnBuyNow = new Button("Mua ngay");
        btnBuyNow.setLayoutX(410);
        btnBuyNow.setLayoutY(560);
        btnBuyNow.setPrefSize(560, 62);
        btnBuyNow.setAlignment(Pos.CENTER);
        btnBuyNow.setTextFill(Color.WHITE);
        btnBuyNow.setFont(Font.font("Inter", FontWeight.MEDIUM, 20));
        btnBuyNow.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        btnBuyNow.setOnAction(e -> {
            BigDecimal donGia = BigDecimal.valueOf(unitPrice);
            BigDecimal thanhTien = donGia.multiply(BigDecimal.valueOf(quantity));
            if (maSach != null && !maSach.isBlank()) {
                HoaDonMuaDAO hoaDonMuaDAO = new HoaDonMuaDAO();
                SachDAO sachDAO = new SachDAO();
                String maHd = hoaDonMuaDAO.generateNextMaHd();
                String maKh = SessionManager.getCurrentKhachHang() != null
                        ? SessionManager.getCurrentKhachHang().getMaKh() : null;
                String maNv = SessionManager.getCurrentTaiKhoan() != null
                        ? SessionManager.getCurrentTaiKhoan().getMaNv() : null;
                HoaDonMua hd = new HoaDonMua(maHd, maKh, maNv, LocalDateTime.now(), thanhTien);
                ChiTietHoaDon ct = new ChiTietHoaDon(maHd, maSach, quantity, donGia, thanhTien);
                if (hoaDonMuaDAO.insert(hd, Collections.singletonList(ct))) {
                    sachDAO.capNhatKhiMua(maSach, quantity);
                    showInfo("Mua thành công",
                            "Đã tạo hóa đơn " + maHd + " cho " + quantity + " quyển \"" + bookTitle
                                    + "\" - Tổng tiền: " + formatCurrency(unitPrice * quantity) + ".");
                } else {
                    showInfo("Lỗi lưu hóa đơn", "Không thể lưu hóa đơn mua vào database THUVIEN!");
                }
            } else {
                showInfo("Mua ngay",
                        "Xác nhận mua " + quantity + " quyển \"" + bookTitle
                                + "\" - Tổng tiền: " + formatCurrency(unitPrice * quantity) + ".");
            }
        });

        root.getChildren().addAll(
            lblPageTitle, lblBreadcrumb, rectSearchBg, txtSearch, rectTopBuy, btnTopBuy,
            rectMainCard,
            rectProductBox, lblProductDesc,
            rectBookInfoBox, lblBookName, lblAuthor, lblSold, lblUnitPrice,
            rectOrderBox, lblQuantityTitle, btnMinus, lblQuantityValue, btnPlus, lblSubtotalTitle, lblSubtotalValue,
            rectBuyNow, btnBuyNow
        );

        return root;
    }

    private void updateQuantityAndSubtotal() {
        lblQuantityValue.setText(String.valueOf(quantity));
        lblSubtotalValue.setText(formatCurrency(unitPrice * quantity));
    }

    private String formatCurrency(long amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.GERMANY);
        DecimalFormat formatter = new DecimalFormat("#,###", symbols);
        return formatter.format(amount) + " đ";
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

    private void showInfo(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}