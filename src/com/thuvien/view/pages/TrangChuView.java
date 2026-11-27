package com.thuvien.view.pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

/**
 * TrangChuView - Trang giao diện Dashboard mặc định tại vùng CENTER
 * Tuân thủ hệ lưới 8px và token thẩm mỹ
 */
public class TrangChuView extends VBox {

    private Label lblWelcome;
    private Label lblSubTitle;

    public TrangChuView() {
        initUI();
    }

    private void initUI() {
        this.getStyleClass().add("content-area");
        this.setSpacing(24);
        this.setPadding(new Insets(24));

        // 1. Banner chào mừng
        VBox welcomeBox = new VBox(8);
        lblWelcome = new Label("Chào mừng trở lại, User 1234! 👋");
        lblWelcome.setStyle("-fx-font-size: 24px; -fx-font-weight: 800; -fx-text-fill: #1F2937;");

        lblSubTitle = new Label("Hệ thống quản lý thư viện - Tổng quan hoạt động hôm nay");
        lblSubTitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #6B7280;");

        welcomeBox.getChildren().addAll(lblWelcome, lblSubTitle);

        // 2. Thẻ thống kê nhanh (Metric Cards)
        HBox statsContainer = new HBox(16);
        statsContainer.setAlignment(Pos.CENTER_LEFT);

        statsContainer.getChildren().addAll(
                createStatCard("📚 Tổng số sách", "12,450", "+120 trong tháng", "#0E65C8"),
                createStatCard("👥 Độc giả hoạt động", "1,820", "+45 thành viên mới", "#10B981"),
                createStatCard("🔄 Lượt mượn hiện tại", "342", "28 phiếu mới hôm nay", "#F59E0B"),
                createStatCard("⚠️ Sách quá hạn", "18", "Cần gửi thông báo", "#EF4444")
        );

        // 3. Vùng placeholder hướng dẫn nghiệp vụ
        VBox guideBox = new VBox(12);
        guideBox.setStyle("-fx-background-color: #F9FAFB; -fx-background-radius: 12px; -fx-padding: 24px; -fx-border-color: #E5E7EB; -fx-border-radius: 12px;");

        Label lblGuideTitle = new Label("📌 Hướng dẫn thao tác nhanh");
        lblGuideTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: 700; -fx-text-fill: #1F2937;");

        Label lblGuideDesc = new Label("• Chọn menu 'Quản lý sách' trên Sidebar để tra cứu, thêm mới hoặc cập nhật sách.\n"
                + "• Chọn 'Quản lý mượn' hoặc 'Trả sách' để lập phiếu mượn/trả.\n"
                + "• Sử dụng thanh tìm kiếm phía trên Header để lọc nhanh thông tin độc giả hoặc tài liệu.");
        lblGuideDesc.setStyle("-fx-font-size: 14px; -fx-text-fill: #4B5563; -fx-line-spacing: 6px;");

        guideBox.getChildren().addAll(lblGuideTitle, lblGuideDesc);

        this.getChildren().addAll(welcomeBox, statsContainer, guideBox);
    }

    private VBox createStatCard(String title, String value, String subText, String accentColor) {
        VBox card = new VBox(8);
        card.setStyle(String.format(
                "-fx-background-color: #FFFFFF; "
                + "-fx-background-radius: 12px; "
                + "-fx-padding: 18px 20px; "
                + "-fx-border-color: #E5E7EB; "
                + "-fx-border-width: 1px; "
                + "-fx-border-radius: 12px; "
                + "-fx-border-left-color: %s; "
                + "-fx-border-left-width: 4px; "
                + "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.04), 8, 0, 0, 2);",
                accentColor
        ));
        card.setPrefWidth(260);
        HBox.setHgrow(card, Priority.ALWAYS);

        Label lblCardTitle = new Label(title);
        lblCardTitle.setStyle("-fx-font-size: 13px; -fx-font-weight: 600; -fx-text-fill: #6B7280;");

        Label lblCardValue = new Label(value);
        lblCardValue.setStyle("-fx-font-size: 26px; -fx-font-weight: 800; -fx-text-fill: #111827;");

        Label lblCardSub = new Label(subText);
        lblCardSub.setStyle("-fx-font-size: 12px; -fx-text-fill: #9CA3AF;");

        card.getChildren().addAll(lblCardTitle, lblCardValue, lblCardSub);
        return card;
    }
}
