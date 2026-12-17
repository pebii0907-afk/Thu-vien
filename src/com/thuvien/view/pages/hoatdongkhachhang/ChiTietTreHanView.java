package com.thuvien.view.pages.hoatdongkhachhang;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ChiTietTreHanView extends Application {

    private static final String FONT_FAMILY = "Inter";

    private String ticketCode = "PM001";
    private String borrowDate = "01/12/2026";
    private String dueDate = "10/12/2026";
    private String overdueDaysText = "Trễ hạn 6 ngày";
    private String restrictionNotice = "Không được gia hạn trực tuyến và hạn chế mượn thêm sách mới.";
    private String penaltyInfo = "Phí phạt dự kiến: 60.000đ (10.000đ/ngày)";
    private Runnable onBack;

    public ChiTietTreHanView() {
    }

    public ChiTietTreHanView(
            String ticketCode,
            String borrowDate,
            String dueDate,
            String overdueDaysText,
            String restrictionNotice,
            String penaltyInfo
    ) {
        if (ticketCode != null && !ticketCode.isBlank()) this.ticketCode = ticketCode;
        if (borrowDate != null && !borrowDate.isBlank()) this.borrowDate = borrowDate;
        if (dueDate != null && !dueDate.isBlank()) this.dueDate = dueDate;
        if (overdueDaysText != null && !overdueDaysText.isBlank()) this.overdueDaysText = overdueDaysText;
        if (restrictionNotice != null && !restrictionNotice.isBlank()) this.restrictionNotice = restrictionNotice;
        if (penaltyInfo != null && !penaltyInfo.isBlank()) this.penaltyInfo = penaltyInfo;
    }

    public void setOnBack(Runnable onBack) {
        this.onBack = onBack;
    }

    @Override
    public void start(Stage primaryStage) {
        Pane root = createContent();

        Scene scene = new Scene(root, 1040, 730);
        primaryStage.setTitle("Chi tiết trễ hạn - Khách hàng");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public Pane createContent() {
        Pane root = new Pane();
        root.setPrefSize(1040, 730);
        root.setMinSize(1040, 730);
        root.setStyle("-fx-background-color: #FFFFFF;");

        // Tiêu đề "Thư viện"
        Text titleText = createStyledText("Thư viện", 30, FontWeight.BOLD, FontPosture.ITALIC, "#1B4ECE", true);
        titleText.relocate(24, 10);

        // Breadcrumb: Trang chủ / Lịch sử mượn / Trễ hạn
        Text prefixCrumb = createStyledText("Trang chủ / Lịch sử mượn / ", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#9A9393", true);
        prefixCrumb.relocate(24, 54);

        Text currentCrumb = createStyledText("Trễ hạn", 18, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#1B4ECE", false);
        currentCrumb.relocate(264, 54);

        // Khung nền nội dung (#F5F5F5)
        Rectangle contentPanel = new Rectangle(1008, 620);
        contentPanel.setArcWidth(16);
        contentPanel.setArcHeight(16);
        contentPanel.setFill(Color.web("#F5F5F5"));
        contentPanel.relocate(16, 94);

        // Tiêu đề phần
        Text sectionTitle = createStyledText("Chi tiết trễ hạn", 26, FontWeight.SEMI_BOLD, FontPosture.REGULAR, "#000000", false);
        sectionTitle.relocate(36, 112);

        Line topDivider = new Line(32, 164, 1008, 164);
        topDivider.setStroke(Color.web("#D9D9D9"));
        topDivider.setStrokeWidth(1.5);

        // Thông tin đơn giản gọn gàng
        Label lblCode    = createSimpleLabel("Mã phiếu mượn: " + ticketCode, 44, 188, "#111827");
        Label lblBorrow  = createSimpleLabel("Ngày mượn: " + borrowDate, 44, 226, "#111827");
        Label lblDue     = createSimpleLabel("Hạn trả: " + dueDate, 44, 264, "#DC2626");
        Label lblDays    = createSimpleLabel("Mức độ: " + overdueDaysText, 44, 302, "#DC2626");
        Label lblRestrict = createSimpleLabel("Hạn chế: " + restrictionNotice, 44, 344, "#374151");
        Label lblPenalty  = createSimpleLabel("Xử lý / Phạt: " + penaltyInfo, 44, 386, "#374151");

        // Nút "Quay lại"
        Button btnBack = new Button("Quay lại");
        btnBack.setLayoutX(44);
        btnBack.setLayoutY(445);
        btnBack.setPrefSize(140, 44);
        btnBack.setAlignment(Pos.CENTER);
        btnBack.setTextFill(Color.WHITE);
        btnBack.setFont(Font.font(FONT_FAMILY, FontWeight.BOLD, 17));
        btnBack.setStyle("-fx-background-color: #0E65C8; -fx-background-radius: 6; -fx-cursor: hand;");
        btnBack.setOnAction(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });

        root.getChildren().addAll(
                titleText,
                prefixCrumb,
                currentCrumb,
                contentPanel,
                sectionTitle,
                topDivider,
                lblCode,
                lblBorrow,
                lblDue,
                lblDays,
                lblRestrict,
                lblPenalty,
                btnBack
        );

        return root;
    }

    private Text createStyledText(String content, double size, FontWeight weight, FontPosture posture, String hexColor, boolean underline) {
        Text text = new Text(content);
        text.setFont(Font.font(FONT_FAMILY, weight, posture, size));
        text.setFill(Color.web(hexColor));
        text.setUnderline(underline);
        return text;
    }

    private Label createSimpleLabel(String content, double x, double y, String colorHex) {
        Label lbl = new Label(content);
        lbl.setLayoutX(x);
        lbl.setLayoutY(y);
        lbl.setFont(Font.font(FONT_FAMILY, FontWeight.MEDIUM, 18));
        lbl.setTextFill(Color.web(colorHex));
        return lbl;
    }

    public static void main(String[] args) {
        launch(args);
    }
}