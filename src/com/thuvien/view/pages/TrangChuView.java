package com.thuvien.view.pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * TrangChuView - Trang giao diện Dashboard mặc định tại vùng CENTER (100%
 * JavaFX thuần, không CSS)
 */
public class TrangChuView extends VBox {

    private Label lblWelcome;
    private Label lblSubTitle;
    private Label lblTongSachVal;
    private Label lblDocGiaVal;
    private Label lblDangMuonVal;
    private Label lblQuaHanVal;

    public TrangChuView() {
        initUI();
    }

    private void initUI() {
        this.setSpacing(24);
        this.setPadding(new Insets(24));

        // 1. Banner chào mừng
        VBox welcomeBox = new VBox(8);
        lblWelcome = new Label("Chào mừng trở lại, User 1234! 👋");
        lblWelcome.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        lblWelcome.setTextFill(Color.web("#1F2937"));
        lblWelcome.setWrapText(true);

        lblSubTitle = new Label("Hệ thống quản lý thư viện - Tổng quan hoạt động hôm nay");
        lblSubTitle.setFont(Font.font("System", FontWeight.NORMAL, 14));
        lblSubTitle.setTextFill(Color.web("#6B7280"));
        lblSubTitle.setWrapText(true);

        welcomeBox.getChildren().addAll(lblWelcome, lblSubTitle);

        // 2. Thẻ thống kê nhanh (Metric Cards)
        HBox statsContainer = new HBox(16);
        statsContainer.setAlignment(Pos.CENTER_LEFT);

        VBox cardTongSach = createStatCard("📚 Tổng số sách", "0", "Trong cơ sở dữ liệu", "#0E65C8");
        VBox cardDocGia = createStatCard("👥 Độc giả hoạt động", "0", "Khách hàng đã đăng ký", "#10B981");
        VBox cardDangMuon = createStatCard("🔄 Lượt mượn hiện tại", "0", "Phiếu đang mượn", "#F59E0B");
        VBox cardQuaHan = createStatCard("⚠️ Sách quá hạn", "0", "Cần theo dõi / nhắc trả", "#EF4444");
        lblTongSachVal = (Label) cardTongSach.getChildren().get(1);
        lblDocGiaVal = (Label) cardDocGia.getChildren().get(1);
        lblDangMuonVal = (Label) cardDangMuon.getChildren().get(1);
        lblQuaHanVal = (Label) cardQuaHan.getChildren().get(1);

        statsContainer.getChildren().addAll(cardTongSach, cardDocGia, cardDangMuon, cardQuaHan);

        // 3. Vùng hướng dẫn nghiệp vụ
        VBox guideBox = new VBox(12);
        guideBox.setPadding(new Insets(24));
        guideBox.setBackground(new Background(
                new BackgroundFill(Color.web("#F9FAFB"), new CornerRadii(12), Insets.EMPTY)));
        guideBox.setBorder(new Border(
                new BorderStroke(Color.web("#E5E7EB"), BorderStrokeStyle.SOLID, new CornerRadii(12),
                        new BorderWidths(1))));

        Label lblGuideTitle = new Label("📌 Hướng dẫn thao tác nhanh");
        lblGuideTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        lblGuideTitle.setTextFill(Color.web("#1F2937"));

        Label lblGuideDesc = new Label(
                "• Chọn menu 'Quản lý sách' trên Sidebar để tra cứu, thêm mới hoặc cập nhật sách.\n"
                        + "• Chọn 'Quản lý mượn' hoặc 'Trả sách' để lập phiếu mượn/trả.\n"
                        + "• Sử dụng thanh tìm kiếm phía trên Header để lọc nhanh thông tin độc giả hoặc tài liệu.");
        lblGuideDesc.setFont(Font.font("System", FontWeight.NORMAL, 14));
        lblGuideDesc.setTextFill(Color.web("#4B5563"));
        lblGuideDesc.setLineSpacing(6);
        lblGuideDesc.setWrapText(true);

        guideBox.getChildren().addAll(lblGuideTitle, lblGuideDesc);

        this.getChildren().addAll(welcomeBox, statsContainer, guideBox);
    }

    private VBox createStatCard(String title, String value, String subText, String accentColor) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(18, 20, 18, 20));
        card.setPrefWidth(260);
        HBox.setHgrow(card, Priority.ALWAYS);

        // Màu nền trắng, bo góc 12px
        card.setBackground(new Background(
                new BackgroundFill(Color.web("#FFFFFF"), new CornerRadii(12), Insets.EMPTY)));

        // Viền ngoài #E5E7EB dày 1px, riêng cạnh trái màu accentColor dày 4px
        Color borderGrey = Color.web("#E5E7EB");
        Color borderLeft = Color.web(accentColor);
        card.setBorder(new Border(new BorderStroke(
                borderGrey, borderGrey, borderGrey, borderLeft,
                BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID,
                new CornerRadii(12),
                new BorderWidths(1, 1, 1, 4),
                Insets.EMPTY)));

        // Hiệu ứng đổ bóng (thay thế -fx-effect: dropshadow)
        DropShadow shadow = new DropShadow();
        shadow.setBlurType(BlurType.THREE_PASS_BOX);
        shadow.setColor(Color.rgb(0, 0, 0, 0.04));
        shadow.setRadius(8);
        shadow.setOffsetX(0);
        shadow.setOffsetY(2);
        card.setEffect(shadow);

        Label lblCardTitle = new Label(title);
        lblCardTitle.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        lblCardTitle.setTextFill(Color.web("#6B7280"));
        lblCardTitle.setWrapText(true);

        Label lblCardValue = new Label(value);
        lblCardValue.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 26));
        lblCardValue.setTextFill(Color.web("#111827"));

        Label lblCardSub = new Label(subText);
        lblCardSub.setFont(Font.font("System", FontWeight.NORMAL, 12));
        lblCardSub.setTextFill(Color.web("#9CA3AF"));
        lblCardSub.setWrapText(true);

        card.getChildren().addAll(lblCardTitle, lblCardValue, lblCardSub);
        return card;
    }

    public void setThongKe(String tenNguoiDung, int tongSach, int tongDocGia, int dangMuon, int quaHan) {
        if (tenNguoiDung != null && !tenNguoiDung.isBlank()) {
            lblWelcome.setText("Chào mừng trở lại, " + tenNguoiDung + "! 👋");
        }
        lblTongSachVal.setText(String.valueOf(tongSach));
        lblDocGiaVal.setText(String.valueOf(tongDocGia));
        lblDangMuonVal.setText(String.valueOf(dangMuon));
        lblQuaHanVal.setText(String.valueOf(quaHan));
    }
}