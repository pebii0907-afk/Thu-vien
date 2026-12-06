package com.thuvien.view.pages.khachhang;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * XoaKhachHangView - Giao diện xác nhận xoá khách hàng (100% JavaFX thuần).
 * Hiển thị thông tin tóm tắt khách hàng, cảnh báo an toàn và nút xác nhận xoá.
 */
public class XoaKhachHangView extends VBox {

    private static final Color PRIMARY_COLOR = Color.web("#0E65C8");
    private static final Color DANGER_COLOR = Color.web("#DC2626");
    private static final Color DANGER_HOVER = Color.web("#B91C1C");
    private static final Color DANGER_BG = Color.web("#FEF2F2");
    private static final Color DANGER_BORDER = Color.web("#FECACA");
    private static final Color BORDER_GRAY = Color.web("#E5E7EB");
    private static final Color INPUT_BORDER = Color.web("#D1D5DB");
    private static final Color TEXT_MAIN = Color.web("#1F2937");
    private static final Color TEXT_MUTED = Color.web("#6B7280");

    // Điều hướng
    private Button btnQuayLai;

    // Nhãn hiển thị thông tin khách hàng cần xoá
    private Label lblMaKH;
    private Label lblHoTen;
    private Label lblGioiTinh;
    private Label lblNgaySinh;
    private Label lblSoDienThoai;
    private Label lblEmail;
    private Label lblDiaChi;
    private Label lblHangThanhVien;
    private Label lblTrangThai;
    private Label lblSoSachDangMuon;

    // Xác nhận xoá
    private TextField txtLyDoXoa;
    private CheckBox chkXacNhanXoa;
    private Label lblThongBao;

    // Nút hành động
    private Button btnHuy;
    private Button btnXacNhanXoa;

    public XoaKhachHangView() {
        initUI();
    }

    private void initUI() {
        this.setSpacing(20);
        this.setPadding(new Insets(16));

        // 1. Header trang
        HBox headerBar = createHeaderBar();

        // 2. Hộp cảnh báo rủi ro
        HBox warningBanner = createWarningBanner();

        // 3. Thẻ thông tin khách hàng cần xoá + xác nhận
        VBox infoCard = createInfoCard();

        // 4. Hàng nút hành động
        HBox actionBar = createActionBar();

        this.getChildren().addAll(headerBar, warningBanner, infoCard, actionBar);
    }

    private HBox createHeaderBar() {
        HBox headerBar = new HBox(16);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label lblTitle = new Label("Xoá khách hàng");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        lblTitle.setTextFill(TEXT_MAIN);

        Label lblSubtitle = new Label("Kiểm tra kỹ thông tin hồ sơ trước khi thực hiện xoá khách hàng khỏi hệ thống");
        lblSubtitle.setFont(Font.font("System", FontWeight.NORMAL, 14));
        lblSubtitle.setTextFill(TEXT_MUTED);

        titleBox.getChildren().addAll(lblTitle, lblSubtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnQuayLai = createSecondaryButton("← Quay lại danh sách");
        btnQuayLai.setPrefHeight(40);

        headerBar.getChildren().addAll(titleBox, spacer, btnQuayLai);
        return headerBar;
    }

    private HBox createWarningBanner() {
        HBox banner = new HBox(14);
        banner.setAlignment(Pos.CENTER_LEFT);
        banner.setPadding(new Insets(16, 20, 16, 20));
        banner.setBackground(new Background(new BackgroundFill(DANGER_BG, new CornerRadii(10), Insets.EMPTY)));
        banner.setBorder(new Border(new BorderStroke(
                DANGER_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));

        Label lblIcon = new Label("⚠");
        lblIcon.setFont(Font.font("System", FontWeight.BOLD, 22));
        lblIcon.setTextFill(DANGER_COLOR);

        VBox textBox = new VBox(4);
        Label lblWarnTitle = new Label("Cảnh báo thao tác không thể hoàn tác");
        lblWarnTitle.setFont(Font.font("System", FontWeight.BOLD, 14));
        lblWarnTitle.setTextFill(DANGER_COLOR);

        Label lblWarnDesc = new Label(
                "Hành động này sẽ xoá hồ sơ khách hàng khỏi danh sách quản lý. "
                        + "Hãy đảm bảo khách hàng đã trả hết sách đang mượn và không còn công nợ phát sinh.");
        lblWarnDesc.setFont(Font.font("System", FontWeight.NORMAL, 13));
        lblWarnDesc.setTextFill(Color.web("#7F1D1D"));
        lblWarnDesc.setWrapText(true);

        textBox.getChildren().addAll(lblWarnTitle, lblWarnDesc);
        banner.getChildren().addAll(lblIcon, textBox);
        return banner;
    }

    private VBox createInfoCard() {
        VBox card = new VBox(18);
        card.setPadding(new Insets(24));
        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(12), Insets.EMPTY)));
        card.setBorder(new Border(new BorderStroke(
                BORDER_GRAY, BorderStrokeStyle.SOLID, new CornerRadii(12), new BorderWidths(1))));

        DropShadow shadow = new DropShadow();
        shadow.setBlurType(BlurType.THREE_PASS_BOX);
        shadow.setColor(Color.rgb(0, 0, 0, 0.04));
        shadow.setRadius(8);
        shadow.setOffsetY(2);
        card.setEffect(shadow);

        Label lblSection = new Label("Thông tin khách hàng cần xoá");
        lblSection.setFont(Font.font("System", FontWeight.BOLD, 16));
        lblSection.setTextFill(TEXT_MAIN);

        GridPane grid = new GridPane();
        grid.setHgap(24);
        grid.setVgap(14);
        grid.setPadding(new Insets(16));
        grid.setBackground(new Background(new BackgroundFill(Color.web("#F9FAFB"), new CornerRadii(10), Insets.EMPTY)));
        grid.setBorder(new Border(new BorderStroke(
                BORDER_GRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        col1.setHgrow(Priority.ALWAYS);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        col2.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(col1, col2);

        lblMaKH = createValueLabel("---");
        lblHoTen = createValueLabel("---");
        lblGioiTinh = createValueLabel("---");
        lblNgaySinh = createValueLabel("---");
        lblSoDienThoai = createValueLabel("---");
        lblEmail = createValueLabel("---");
        lblDiaChi = createValueLabel("---");
        lblHangThanhVien = createValueLabel("---");
        lblTrangThai = createValueLabel("---");
        lblSoSachDangMuon = createValueLabel("0");

        grid.add(createReadOnlyItem("Mã khách hàng", lblMaKH), 0, 0);
        grid.add(createReadOnlyItem("Họ và tên", lblHoTen), 1, 0);
        grid.add(createReadOnlyItem("Giới tính", lblGioiTinh), 0, 1);
        grid.add(createReadOnlyItem("Ngày sinh", lblNgaySinh), 1, 1);
        grid.add(createReadOnlyItem("Số điện thoại", lblSoDienThoai), 0, 2);
        grid.add(createReadOnlyItem("Email", lblEmail), 1, 2);
        grid.add(createReadOnlyItem("Hạng thành viên", lblHangThanhVien), 0, 3);
        grid.add(createReadOnlyItem("Trạng thái thẻ", lblTrangThai), 1, 3);
        grid.add(createReadOnlyItem("Địa chỉ", lblDiaChi), 0, 4);
        grid.add(createReadOnlyItem("Số sách đang mượn", lblSoSachDangMuon), 1, 4);

        VBox reasonBox = new VBox(6);
        Label lblReason = new Label("Lý do xoá (không bắt buộc)");
        lblReason.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        lblReason.setTextFill(TEXT_MAIN);

        txtLyDoXoa = new TextField();
        txtLyDoXoa.setPromptText("Nhập lý do xoá hồ sơ khách hàng (VD: Khách hàng yêu cầu hủy thẻ, trùng dữ liệu...)");
        txtLyDoXoa.setPrefHeight(40);
        txtLyDoXoa.setFont(Font.font("System", FontWeight.NORMAL, 14));
        txtLyDoXoa.setPadding(new Insets(0, 12, 0, 12));
        txtLyDoXoa.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));

        Border normalBorder = new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1)));
        Border focusBorder = new Border(new BorderStroke(
                PRIMARY_COLOR, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1.5)));
        txtLyDoXoa.setBorder(normalBorder);
        txtLyDoXoa.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            txtLyDoXoa.setBorder(isFocused ? focusBorder : normalBorder);
        });
        reasonBox.getChildren().addAll(lblReason, txtLyDoXoa);

        chkXacNhanXoa = new CheckBox("Tôi xác nhận đã kiểm tra thông tin và đồng ý xoá khách hàng này");
        chkXacNhanXoa.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        chkXacNhanXoa.setTextFill(TEXT_MAIN);
        chkXacNhanXoa.setCursor(Cursor.HAND);

        lblThongBao = new Label();
        lblThongBao.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        lblThongBao.setTextFill(DANGER_COLOR);
        lblThongBao.setVisible(false);
        lblThongBao.setManaged(false);

        card.getChildren().addAll(lblSection, grid, reasonBox, chkXacNhanXoa, lblThongBao);
        return card;
    }

    private HBox createActionBar() {
        HBox actionBar = new HBox(12);
        actionBar.setAlignment(Pos.CENTER_RIGHT);

        btnHuy = createSecondaryButton("Hủy bỏ");
        btnHuy.setPrefHeight(42);

        btnXacNhanXoa = createDangerButton("Xác nhận xoá");
        btnXacNhanXoa.setPrefHeight(42);
        btnXacNhanXoa.setPadding(new Insets(0, 24, 0, 24));

        actionBar.getChildren().addAll(btnHuy, btnXacNhanXoa);
        return actionBar;
    }

    private VBox createReadOnlyItem(String title, Label valueLabel) {
        VBox item = new VBox(4);
        Label lblTitle = new Label(title);
        lblTitle.setFont(Font.font("System", FontWeight.MEDIUM, 12));
        lblTitle.setTextFill(TEXT_MUTED);
        item.getChildren().addAll(lblTitle, valueLabel);
        return item;
    }

    private Label createValueLabel(String defaultText) {
        Label label = new Label(defaultText);
        label.setFont(Font.font("System", FontWeight.BOLD, 14));
        label.setTextFill(TEXT_MAIN);
        label.setWrapText(true);
        return label;
    }

    private Button createDangerButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        btn.setTextFill(Color.WHITE);
        btn.setCursor(Cursor.HAND);
        btn.setBorder(Border.EMPTY);
        btn.setBackground(new Background(new BackgroundFill(DANGER_COLOR, new CornerRadii(8), Insets.EMPTY)));
        btn.setOnMouseEntered(e -> btn.setBackground(
                new Background(new BackgroundFill(DANGER_HOVER, new CornerRadii(8), Insets.EMPTY))));
        btn.setOnMouseExited(e -> btn.setBackground(
                new Background(new BackgroundFill(DANGER_COLOR, new CornerRadii(8), Insets.EMPTY))));
        return btn;
    }

    private Button createSecondaryButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        btn.setTextFill(TEXT_MAIN);
        btn.setCursor(Cursor.HAND);
        btn.setPadding(new Insets(0, 18, 0, 18));
        btn.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        btn.setBorder(new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1))));
        btn.setOnMouseEntered(e -> btn.setBackground(
                new Background(new BackgroundFill(Color.web("#F3F4F6"), new CornerRadii(8), Insets.EMPTY))));
        btn.setOnMouseExited(e -> btn.setBackground(
                new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY))));
        return btn;
    }

    /**
     * Đổ thông tin tóm tắt của khách hàng vào giao diện xác nhận xoá.
     */
    public void setThongTinKhachHang(
            String maKH,
            String hoTen,
            String gioiTinh,
            String ngaySinh,
            String soDienThoai,
            String email,
            String diaChi,
            String hangThanhVien,
            String trangThai,
            String soSachDangMuon) {
        lblMaKH.setText(nonEmptyOrDash(maKH));
        lblHoTen.setText(nonEmptyOrDash(hoTen));
        lblGioiTinh.setText(nonEmptyOrDash(gioiTinh));
        lblNgaySinh.setText(nonEmptyOrDash(ngaySinh));
        lblSoDienThoai.setText(nonEmptyOrDash(soDienThoai));
        lblEmail.setText(nonEmptyOrDash(email));
        lblDiaChi.setText(nonEmptyOrDash(diaChi));
        lblHangThanhVien.setText(nonEmptyOrDash(hangThanhVien));
        lblTrangThai.setText(nonEmptyOrDash(trangThai));
        lblSoSachDangMuon.setText(soSachDangMuon != null && !soSachDangMuon.isBlank() ? soSachDangMuon : "0");
    }

    /**
     * Đặt lại trạng thái xác nhận ban đầu trên giao diện.
     */
    public void resetXacNhan() {
        txtLyDoXoa.clear();
        chkXacNhanXoa.setSelected(false);
        lblThongBao.setText("");
        lblThongBao.setVisible(false);
        lblThongBao.setManaged(false);
    }

    private String nonEmptyOrDash(String value) {
        return (value != null && !value.isBlank()) ? value : "---";
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER
    // =========================================================================

    public Button getBtnQuayLai() {
        return btnQuayLai;
    }

    public Label getLblMaKH() {
        return lblMaKH;
    }

    public Label getLblHoTen() {
        return lblHoTen;
    }

    public Label getLblGioiTinh() {
        return lblGioiTinh;
    }

    public Label getLblNgaySinh() {
        return lblNgaySinh;
    }

    public Label getLblSoDienThoai() {
        return lblSoDienThoai;
    }

    public Label getLblEmail() {
        return lblEmail;
    }

    public Label getLblDiaChi() {
        return lblDiaChi;
    }

    public Label getLblHangThanhVien() {
        return lblHangThanhVien;
    }

    public Label getLblTrangThai() {
        return lblTrangThai;
    }

    public Label getLblSoSachDangMuon() {
        return lblSoSachDangMuon;
    }

    public TextField getTxtLyDoXoa() {
        return txtLyDoXoa;
    }

    public CheckBox getChkXacNhanXoa() {
        return chkXacNhanXoa;
    }

    public Label getLblThongBao() {
        return lblThongBao;
    }

    public Button getBtnHuy() {
        return btnHuy;
    }

    public Button getBtnXacNhanXoa() {
        return btnXacNhanXoa;
    }
}
