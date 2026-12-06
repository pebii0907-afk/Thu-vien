package com.thuvien.view.pages.khachhang;

import java.time.LocalDate;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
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
 * ThemKhachHangView - Giao diện thêm khách hàng mới (100% JavaFX thuần).
 * Có thể nhúng trực tiếp vào MainView.setView(...) hoặc mở trong cửa sổ/hộp thoại riêng.
 */
public class ThemKhachHangView extends VBox {

    private static final Color PRIMARY_COLOR = Color.web("#0E65C8");
    private static final Color PRIMARY_HOVER = Color.web("#0B53A6");
    private static final Color BORDER_GRAY = Color.web("#E5E7EB");
    private static final Color INPUT_BORDER = Color.web("#D1D5DB");
    private static final Color TEXT_MAIN = Color.web("#1F2937");
    private static final Color TEXT_MUTED = Color.web("#6B7280");
    private static final Color DANGER_TEXT = Color.web("#DC2626");

    // Điều hướng trên header
    private Button btnQuayLai;

    // Các trường nhập liệu
    private TextField txtMaKH;
    private TextField txtHoTen;
    private ComboBox<String> cbGioiTinh;
    private DatePicker dpNgaySinh;
    private TextField txtSoDienThoai;
    private TextField txtEmail;
    private TextField txtCCCD;
    private ComboBox<String> cbHangThanhVien;
    private TextField txtDiaChi;
    private ComboBox<String> cbTrangThai;
    private DatePicker dpNgayDangKy;
    private TextArea txtGhiChu;

    // Thông báo lỗi / trạng thái
    private Label lblThongBao;

    // Nút hành động
    private Button btnLamMoi;
    private Button btnHuy;
    private Button btnLuu;

    public ThemKhachHangView() {
        initUI();
    }

    private void initUI() {
        this.setSpacing(20);
        this.setPadding(new Insets(16));

        // 1. Header trang
        HBox headerBar = createHeaderBar();

        // 2. Thẻ form nhập thông tin khách hàng
        VBox formCard = createFormCard();

        // 3. Hàng nút hành động cuối form
        HBox actionBar = createActionBar();

        this.getChildren().addAll(headerBar, formCard, actionBar);
    }

    private HBox createHeaderBar() {
        HBox headerBar = new HBox(16);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label lblTitle = new Label("Thêm khách hàng mới");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        lblTitle.setTextFill(TEXT_MAIN);

        Label lblSubtitle = new Label("Nhập đầy đủ thông tin để tạo hồ sơ khách hàng / độc giả mới");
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

    private VBox createFormCard() {
        VBox card = new VBox(16);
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

        Label lblSection = new Label("Thông tin hồ sơ khách hàng");
        lblSection.setFont(Font.font("System", FontWeight.BOLD, 16));
        lblSection.setTextFill(TEXT_MAIN);

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(16);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        col1.setHgrow(Priority.ALWAYS);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        col2.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(col1, col2);

        txtMaKH = createTextField("VD: KH001 (hoặc để trống nếu tự động)");
        txtHoTen = createTextField("Nhập họ và tên khách hàng");

        cbGioiTinh = new ComboBox<>();
        cbGioiTinh.getItems().addAll("Nam", "Nữ", "Khác");
        cbGioiTinh.setValue("Nam");
        styleControl(cbGioiTinh);

        dpNgaySinh = new DatePicker();
        dpNgaySinh.setPromptText("Chọn ngày sinh");
        styleControl(dpNgaySinh);

        txtSoDienThoai = createTextField("VD: 0901234567");
        txtEmail = createTextField("VD: khachhang@email.com");
        txtCCCD = createTextField("Nhập số CCCD / CMND");

        cbHangThanhVien = new ComboBox<>();
        cbHangThanhVien.getItems().addAll("Thường", "Sinh viên", "VIP");
        cbHangThanhVien.setValue("Thường");
        styleControl(cbHangThanhVien);

        txtDiaChi = createTextField("Nhập địa chỉ liên hệ");

        cbTrangThai = new ComboBox<>();
        cbTrangThai.getItems().addAll("Hoạt động", "Tạm khóa");
        cbTrangThai.setValue("Hoạt động");
        styleControl(cbTrangThai);

        dpNgayDangKy = new DatePicker(LocalDate.now());
        styleControl(dpNgayDangKy);

        txtGhiChu = new TextArea();
        txtGhiChu.setPromptText("Ghi chú thêm về khách hàng (nếu có)...");
        txtGhiChu.setPrefRowCount(3);
        txtGhiChu.setWrapText(true);
        txtGhiChu.setFont(Font.font("System", FontWeight.NORMAL, 14));
        styleInputFocus(txtGhiChu);

        grid.add(createFieldGroup("Mã khách hàng", txtMaKH), 0, 0);
        grid.add(createFieldGroup("Họ và tên *", txtHoTen), 1, 0);
        grid.add(createFieldGroup("Giới tính", cbGioiTinh), 0, 1);
        grid.add(createFieldGroup("Ngày sinh", dpNgaySinh), 1, 1);
        grid.add(createFieldGroup("Số điện thoại *", txtSoDienThoai), 0, 2);
        grid.add(createFieldGroup("Email", txtEmail), 1, 2);
        grid.add(createFieldGroup("CCCD / CMND", txtCCCD), 0, 3);
        grid.add(createFieldGroup("Hạng thành viên", cbHangThanhVien), 1, 3);
        grid.add(createFieldGroup("Địa chỉ", txtDiaChi), 0, 4, 2, 1);
        grid.add(createFieldGroup("Trạng thái thẻ", cbTrangThai), 0, 5);
        grid.add(createFieldGroup("Ngày đăng ký", dpNgayDangKy), 1, 5);
        grid.add(createFieldGroup("Ghi chú", txtGhiChu), 0, 6, 2, 1);

        lblThongBao = new Label();
        lblThongBao.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        lblThongBao.setTextFill(DANGER_TEXT);
        lblThongBao.setVisible(false);
        lblThongBao.setManaged(false);

        card.getChildren().addAll(lblSection, grid, lblThongBao);
        return card;
    }

    private HBox createActionBar() {
        HBox actionBar = new HBox(12);
        actionBar.setAlignment(Pos.CENTER_RIGHT);

        btnLamMoi = createSecondaryButton("Nhập lại");
        btnLamMoi.setPrefHeight(42);

        btnHuy = createSecondaryButton("Hủy bỏ");
        btnHuy.setPrefHeight(42);

        btnLuu = createPrimaryButton("Lưu khách hàng");
        btnLuu.setPrefHeight(42);
        btnLuu.setPadding(new Insets(0, 24, 0, 24));

        actionBar.getChildren().addAll(btnLamMoi, btnHuy, btnLuu);
        return actionBar;
    }

    private VBox createFieldGroup(String labelText, Control control) {
        VBox group = new VBox(6);
        Label label = new Label(labelText);
        label.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        label.setTextFill(TEXT_MAIN);

        control.setMaxWidth(Double.MAX_VALUE);
        group.getChildren().addAll(label, control);
        return group;
    }

    private TextField createTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(40);
        field.setFont(Font.font("System", FontWeight.NORMAL, 14));
        field.setPadding(new Insets(0, 12, 0, 12));
        styleInputFocus(field);
        return field;
    }

    private void styleControl(Control control) {
        control.setPrefHeight(40);
        control.setMaxWidth(Double.MAX_VALUE);
        control.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        control.setBorder(new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1))));
        control.setCursor(Cursor.HAND);
    }

    private void styleInputFocus(Control control) {
        control.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        Border normalBorder = new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1)));
        Border focusBorder = new Border(new BorderStroke(
                PRIMARY_COLOR, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1.5)));
        control.setBorder(normalBorder);
        control.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            control.setBorder(isFocused ? focusBorder : normalBorder);
        });
    }

    private Button createPrimaryButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        btn.setTextFill(Color.WHITE);
        btn.setCursor(Cursor.HAND);
        btn.setBorder(Border.EMPTY);
        btn.setBackground(new Background(new BackgroundFill(PRIMARY_COLOR, new CornerRadii(8), Insets.EMPTY)));
        btn.setOnMouseEntered(e -> btn.setBackground(
                new Background(new BackgroundFill(PRIMARY_HOVER, new CornerRadii(8), Insets.EMPTY))));
        btn.setOnMouseExited(e -> btn.setBackground(
                new Background(new BackgroundFill(PRIMARY_COLOR, new CornerRadii(8), Insets.EMPTY))));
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
     * Xóa trắng các trường nhập liệu trên form về giá trị mặc định.
     */
    public void clearForm() {
        txtMaKH.clear();
        txtHoTen.clear();
        cbGioiTinh.setValue("Nam");
        dpNgaySinh.setValue(null);
        txtSoDienThoai.clear();
        txtEmail.clear();
        txtCCCD.clear();
        cbHangThanhVien.setValue("Thường");
        txtDiaChi.clear();
        cbTrangThai.setValue("Hoạt động");
        dpNgayDangKy.setValue(LocalDate.now());
        txtGhiChu.clear();
        lblThongBao.setText("");
        lblThongBao.setVisible(false);
        lblThongBao.setManaged(false);
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER
    // =========================================================================

    public Button getBtnQuayLai() {
        return btnQuayLai;
    }

    public TextField getTxtMaKH() {
        return txtMaKH;
    }

    public TextField getTxtHoTen() {
        return txtHoTen;
    }

    public ComboBox<String> getCbGioiTinh() {
        return cbGioiTinh;
    }

    public DatePicker getDpNgaySinh() {
        return dpNgaySinh;
    }

    public TextField getTxtSoDienThoai() {
        return txtSoDienThoai;
    }

    public TextField getTxtEmail() {
        return txtEmail;
    }

    public TextField getTxtCCCD() {
        return txtCCCD;
    }

    public ComboBox<String> getCbHangThanhVien() {
        return cbHangThanhVien;
    }

    public TextField getTxtDiaChi() {
        return txtDiaChi;
    }

    public ComboBox<String> getCbTrangThai() {
        return cbTrangThai;
    }

    public DatePicker getDpNgayDangKy() {
        return dpNgayDangKy;
    }

    public TextArea getTxtGhiChu() {
        return txtGhiChu;
    }

    public Label getLblThongBao() {
        return lblThongBao;
    }

    public Button getBtnLamMoi() {
        return btnLamMoi;
    }

    public Button getBtnHuy() {
        return btnHuy;
    }

    public Button getBtnLuu() {
        return btnLuu;
    }
}
