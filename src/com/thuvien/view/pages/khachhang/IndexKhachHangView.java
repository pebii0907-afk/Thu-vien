package com.thuvien.view.pages.khachhang;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * IndexKhachHangView - Trang danh sách và quản lý khách hàng (100% JavaFX thuần).
 * Hiển thị trong vùng contentArea của MainView.
 * Chỉ cung cấp thành phần giao diện và getter để Controller gắn xử lý nghiệp vụ.
 */
public class IndexKhachHangView extends VBox {

    // Bảng màu đồng bộ với toàn bộ ứng dụng
    private static final Color PRIMARY_COLOR = Color.web("#0E65C8");
    private static final Color PRIMARY_HOVER = Color.web("#0B53A6");
    private static final Color DANGER_BG = Color.web("#FEF2F2");
    private static final Color DANGER_HOVER = Color.web("#FEE2E2");
    private static final Color DANGER_TEXT = Color.web("#DC2626");
    private static final Color DANGER_BORDER = Color.web("#FECACA");
    private static final Color WARNING_BG = Color.web("#FFFBEB");
    private static final Color WARNING_HOVER = Color.web("#FEF3C7");
    private static final Color WARNING_TEXT = Color.web("#D97706");
    private static final Color WARNING_BORDER = Color.web("#FDE68A");
    private static final Color BORDER_GRAY = Color.web("#E5E7EB");
    private static final Color INPUT_BORDER = Color.web("#D1D5DB");
    private static final Color TEXT_MAIN = Color.web("#1F2937");
    private static final Color TEXT_MUTED = Color.web("#6B7280");

    // Thẻ thống kê
    private Label lblTongKhachHang;
    private Label lblDangHoatDong;
    private Label lblKhachHangMoi;
    private Label lblNgungHoatDong;

    // Thanh tìm kiếm & thao tác
    private TextField txtTimKiem;
    private ComboBox<String> cbTrangThai;
    private Button btnTimKiem;
    private Button btnLamMoi;
    private Button btnThemKhachHang;
    private Button btnSuaKhachHang;
    private Button btnXoaKhachHang;

    // Bảng danh sách khách hàng
    private TableView<String[]> tableKhachHang;
    private TableColumn<String[], String> colMaKH;
    private TableColumn<String[], String> colHoTen;
    private TableColumn<String[], String> colGioiTinh;
    private TableColumn<String[], String> colSoDienThoai;
    private TableColumn<String[], String> colEmail;
    private TableColumn<String[], String> colDiaChi;
    private TableColumn<String[], String> colNgayDangKy;
    private TableColumn<String[], String> colTrangThai;

    // Chân trang thông tin bảng
    private Label lblTongBanGhi;

    public IndexKhachHangView() {
        initUI();
    }

    private void initUI() {
        this.setSpacing(20);
        this.setPadding(new Insets(16));

        // 1. Header tiêu đề trang + nút Thêm khách hàng
        HBox headerBar = createHeaderBar();

        // 2. Hàng thẻ thống kê nhanh
        HBox statsRow = createStatsRow();

        // 3. Thanh công cụ tìm kiếm, lọc và nút Sửa / Xoá
        HBox toolbar = createToolbar();

        // 4. Bảng dữ liệu khách hàng
        VBox tableCard = createTableCard();
        VBox.setVgrow(tableCard, Priority.ALWAYS);

        this.getChildren().addAll(headerBar, statsRow, toolbar, tableCard);
    }

    private HBox createHeaderBar() {
        HBox headerBar = new HBox(16);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label lblTitle = new Label("Quản lý khách hàng");
        lblTitle.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        lblTitle.setTextFill(TEXT_MAIN);

        Label lblSubtitle = new Label("Danh sách, tra cứu và quản lý thông tin khách hàng / độc giả thư viện");
        lblSubtitle.setFont(Font.font("System", FontWeight.NORMAL, 14));
        lblSubtitle.setTextFill(TEXT_MUTED);

        titleBox.getChildren().addAll(lblTitle, lblSubtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnThemKhachHang = createPrimaryButton("+ Thêm khách hàng");
        btnThemKhachHang.setPrefHeight(42);
        btnThemKhachHang.setPadding(new Insets(0, 20, 0, 20));

        headerBar.getChildren().addAll(titleBox, spacer, btnThemKhachHang);
        return headerBar;
    }

    private HBox createStatsRow() {
        HBox statsRow = new HBox(16);
        statsRow.setAlignment(Pos.CENTER_LEFT);

        lblTongKhachHang = new Label("0");
        lblDangHoatDong = new Label("0");
        lblKhachHangMoi = new Label("0");
        lblNgungHoatDong = new Label("0");

        statsRow.getChildren().addAll(
                createStatCard("Tổng khách hàng", lblTongKhachHang, "Tất cả hồ sơ đã đăng ký", "#0E65C8"),
                createStatCard("Đang hoạt động", lblDangHoatDong, "Thẻ thư viện còn hiệu lực", "#10B981"),
                createStatCard("Thành viên mới", lblKhachHangMoi, "Đăng ký trong tháng này", "#F59E0B"),
                createStatCard("Tạm khóa / Hết hạn", lblNgungHoatDong, "Cần gia hạn hoặc mở khóa", "#EF4444")
        );

        return statsRow;
    }

    private VBox createStatCard(String title, Label valueLabel, String subText, String accentColor) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(16, 20, 16, 20));
        card.setPrefWidth(240);
        HBox.setHgrow(card, Priority.ALWAYS);

        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(12), Insets.EMPTY)));
        card.setBorder(new Border(new BorderStroke(
                BORDER_GRAY, BORDER_GRAY, BORDER_GRAY, Color.web(accentColor),
                BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID,
                new CornerRadii(12), new BorderWidths(1, 1, 1, 4), Insets.EMPTY)));

        DropShadow shadow = new DropShadow();
        shadow.setBlurType(BlurType.THREE_PASS_BOX);
        shadow.setColor(Color.rgb(0, 0, 0, 0.04));
        shadow.setRadius(8);
        shadow.setOffsetY(2);
        card.setEffect(shadow);

        Label lblTitle = new Label(title);
        lblTitle.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13));
        lblTitle.setTextFill(TEXT_MUTED);

        valueLabel.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        valueLabel.setTextFill(Color.web("#111827"));

        Label lblSub = new Label(subText);
        lblSub.setFont(Font.font("System", FontWeight.NORMAL, 12));
        lblSub.setTextFill(Color.web("#9CA3AF"));

        card.getChildren().addAll(lblTitle, valueLabel, lblSub);
        return card;
    }

    private HBox createToolbar() {
        HBox toolbar = new HBox(12);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setPadding(new Insets(12, 16, 12, 16));
        toolbar.setBackground(new Background(new BackgroundFill(Color.web("#F9FAFB"), new CornerRadii(10), Insets.EMPTY)));
        toolbar.setBorder(new Border(new BorderStroke(
                BORDER_GRAY, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));

        txtTimKiem = createStyledTextField("Tìm theo mã KH, họ tên, số điện thoại, email...");
        txtTimKiem.setPrefWidth(340);
        txtTimKiem.setPrefHeight(40);

        cbTrangThai = new ComboBox<>();
        cbTrangThai.getItems().addAll("Tất cả trạng thái", "Hoạt động", "Tạm khóa", "Hết hạn");
        cbTrangThai.setValue("Tất cả trạng thái");
        cbTrangThai.setPrefHeight(40);
        cbTrangThai.setPrefWidth(170);
        styleComboBox(cbTrangThai);

        btnTimKiem = createSecondaryButton("Tìm kiếm");
        btnTimKiem.setPrefHeight(40);

        btnLamMoi = createSecondaryButton("Làm mới");
        btnLamMoi.setPrefHeight(40);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnSuaKhachHang = createSoftButton("Sửa khách hàng", WARNING_BG, WARNING_HOVER, WARNING_TEXT, WARNING_BORDER);
        btnSuaKhachHang.setPrefHeight(40);

        btnXoaKhachHang = createSoftButton("Xoá khách hàng", DANGER_BG, DANGER_HOVER, DANGER_TEXT, DANGER_BORDER);
        btnXoaKhachHang.setPrefHeight(40);

        toolbar.getChildren().addAll(
                txtTimKiem, cbTrangThai, btnTimKiem, btnLamMoi,
                spacer, btnSuaKhachHang, btnXoaKhachHang);
        return toolbar;
    }

    @SuppressWarnings("unchecked")
    private VBox createTableCard() {
        VBox card = new VBox(12);
        card.setPadding(new Insets(16));
        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(12), Insets.EMPTY)));
        card.setBorder(new Border(new BorderStroke(
                BORDER_GRAY, BorderStrokeStyle.SOLID, new CornerRadii(12), new BorderWidths(1))));

        tableKhachHang = new TableView<>();
        tableKhachHang.setPrefHeight(420);
        tableKhachHang.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        VBox.setVgrow(tableKhachHang, Priority.ALWAYS);

        Label placeholder = new Label("Chưa có dữ liệu khách hàng để hiển thị");
        placeholder.setFont(Font.font("System", FontWeight.NORMAL, 14));
        placeholder.setTextFill(TEXT_MUTED);
        tableKhachHang.setPlaceholder(placeholder);

        colMaKH = createColumn("Mã KH", 0, 90);
        colHoTen = createColumn("Họ và tên", 1, 180);
        colGioiTinh = createColumn("Giới tính", 2, 90);
        colSoDienThoai = createColumn("Số điện thoại", 3, 125);
        colEmail = createColumn("Email", 4, 180);
        colDiaChi = createColumn("Địa chỉ", 5, 200);
        colNgayDangKy = createColumn("Ngày đăng ký", 6, 120);
        colTrangThai = createColumn("Trạng thái", 7, 120);

        tableKhachHang.getColumns().addAll(
                colMaKH, colHoTen, colGioiTinh, colSoDienThoai,
                colEmail, colDiaChi, colNgayDangKy, colTrangThai);

        HBox footerRow = new HBox();
        footerRow.setAlignment(Pos.CENTER_LEFT);
        lblTongBanGhi = new Label("Hiển thị 0 khách hàng");
        lblTongBanGhi.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        lblTongBanGhi.setTextFill(TEXT_MUTED);
        footerRow.getChildren().add(lblTongBanGhi);

        card.getChildren().addAll(tableKhachHang, footerRow);
        return card;
    }

    private TableColumn<String[], String> createColumn(String title, int index, double minWidth) {
        TableColumn<String[], String> col = new TableColumn<>(title);
        col.setMinWidth(minWidth);
        col.setCellValueFactory(cellData -> {
            String[] row = cellData.getValue();
            String val = (row != null && index < row.length && row[index] != null) ? row[index] : "";
            return new SimpleStringProperty(val);
        });
        return col;
    }

    private TextField createStyledTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setFont(Font.font("System", FontWeight.NORMAL, 14));
        field.setPadding(new Insets(0, 12, 0, 12));
        field.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));

        Border normalBorder = new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1)));
        Border focusBorder = new Border(new BorderStroke(
                PRIMARY_COLOR, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1.5)));
        field.setBorder(normalBorder);
        field.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            field.setBorder(isFocused ? focusBorder : normalBorder);
        });
        return field;
    }

    private void styleComboBox(ComboBox<String> comboBox) {
        comboBox.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        comboBox.setBorder(new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1))));
        comboBox.setCursor(Cursor.HAND);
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
        btn.setPadding(new Insets(0, 16, 0, 16));
        btn.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        btn.setBorder(new Border(new BorderStroke(
                INPUT_BORDER, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1))));
        btn.setOnMouseEntered(e -> btn.setBackground(
                new Background(new BackgroundFill(Color.web("#F3F4F6"), new CornerRadii(8), Insets.EMPTY))));
        btn.setOnMouseExited(e -> btn.setBackground(
                new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY))));
        return btn;
    }

    private Button createSoftButton(String text, Color normalBg, Color hoverBg, Color textColor, Color borderColor) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.BOLD, 13));
        btn.setTextFill(textColor);
        btn.setCursor(Cursor.HAND);
        btn.setPadding(new Insets(0, 16, 0, 16));
        btn.setBackground(new Background(new BackgroundFill(normalBg, new CornerRadii(8), Insets.EMPTY)));
        btn.setBorder(new Border(new BorderStroke(
                borderColor, BorderStrokeStyle.SOLID, new CornerRadii(8), new BorderWidths(1))));
        btn.setOnMouseEntered(e -> btn.setBackground(
                new Background(new BackgroundFill(hoverBg, new CornerRadii(8), Insets.EMPTY))));
        btn.setOnMouseExited(e -> btn.setBackground(
                new Background(new BackgroundFill(normalBg, new CornerRadii(8), Insets.EMPTY))));
        return btn;
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER
    // =========================================================================

    public Label getLblTongKhachHang() {
        return lblTongKhachHang;
    }

    public Label getLblDangHoatDong() {
        return lblDangHoatDong;
    }

    public Label getLblKhachHangMoi() {
        return lblKhachHangMoi;
    }

    public Label getLblNgungHoatDong() {
        return lblNgungHoatDong;
    }

    public TextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public ComboBox<String> getCbTrangThai() {
        return cbTrangThai;
    }

    public Button getBtnTimKiem() {
        return btnTimKiem;
    }

    public Button getBtnLamMoi() {
        return btnLamMoi;
    }

    public Button getBtnThemKhachHang() {
        return btnThemKhachHang;
    }

    public Button getBtnSuaKhachHang() {
        return btnSuaKhachHang;
    }

    public Button getBtnXoaKhachHang() {
        return btnXoaKhachHang;
    }

    public TableView<String[]> getTableKhachHang() {
        return tableKhachHang;
    }

    public TableColumn<String[], String> getColMaKH() {
        return colMaKH;
    }

    public TableColumn<String[], String> getColHoTen() {
        return colHoTen;
    }

    public TableColumn<String[], String> getColGioiTinh() {
        return colGioiTinh;
    }

    public TableColumn<String[], String> getColSoDienThoai() {
        return colSoDienThoai;
    }

    public TableColumn<String[], String> getColEmail() {
        return colEmail;
    }

    public TableColumn<String[], String> getColDiaChi() {
        return colDiaChi;
    }

    public TableColumn<String[], String> getColNgayDangKy() {
        return colNgayDangKy;
    }

    public TableColumn<String[], String> getColTrangThai() {
        return colTrangThai;
    }

    public Label getLblTongBanGhi() {
        return lblTongBanGhi;
    }
}
