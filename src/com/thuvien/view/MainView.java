package com.thuvien.view;

import com.thuvien.view.components.FooterView;
import com.thuvien.view.components.HeaderView;
import com.thuvien.view.components.SidebarView;
import com.thuvien.view.pages.TrangChuView;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

import java.net.URL;

/**
 * MainView - Khung Dashboard chính của ứng dụng
 * Tuân thủ kiến trúc Single-Window Dashboard (BorderPane)
 * - LEFT: SidebarView (Thanh điều hướng cố định)
 * - TOP (phía phải Sidebar): HeaderView (Thanh tiêu đề, tìm kiếm, logo)
 * - CENTER: contentArea (Vùng nội dung động cho các trang view/pages/)
 * - BOTTOM (phía phải Sidebar): FooterView (Thanh trạng thái hệ thống)
 */
public class MainView extends BorderPane {

    // Các thành phần cố định (Persistent Components)
    private SidebarView sidebarView;
    private HeaderView headerView;
    private FooterView footerView;

    // Vùng chứa nội dung trang động (Dynamic Content Container)
    private StackPane contentArea;

    public MainView() {
        initUI();
        loadStyles();
    }

    private void initUI() {
        this.getStyleClass().add("main-view");
        this.setPrefSize(1440, 900);

        // 1. Khởi tạo Sidebar bên trái
        sidebarView = new SidebarView();
        this.setLeft(sidebarView);

        // 2. Khung bên phải chứa Header, Content và Footer
        BorderPane rightContainer = new BorderPane();

        // 2.1 Header ở phía trên
        headerView = new HeaderView();
        rightContainer.setTop(headerView);

        // 2.2 Vùng nội dung động ở giữa (StackPane)
        contentArea = new StackPane();
        contentArea.getStyleClass().add("content-area");

        // Nạp trang mặc định (TrangChuView)
        TrangChuView defaultPage = new TrangChuView();
        contentArea.getChildren().add(defaultPage);
        rightContainer.setCenter(contentArea);

        // 2.3 Footer ở chân trang
        footerView = new FooterView();
        rightContainer.setBottom(footerView);

        // Đặt rightContainer vào vùng CENTER của MainView
        this.setCenter(rightContainer);
    }

    /**
     * Nạp file style.css chuẩn của JavaFX
     */
    private void loadStyles() {
        try {
            // Thử nạp từ /com/thuvien/resources/style.css
            URL cssUrl = getClass().getResource("/com/thuvien/resources/style.css");
            if (cssUrl == null) {
                // Thử nạp từ /resources/style.css
                cssUrl = getClass().getResource("/resources/style.css");
            }
            if (cssUrl != null) {
                this.getStylesheets().add(cssUrl.toExternalForm());
            }
        } catch (Exception e) {
            System.err.println("Không thể nạp file style.css: " + e.getMessage());
        }
    }

    /**
     * Thay đổi trang hiển thị tại vùng dynamic content mà không tải lại toàn bộ khung
     * @param page View trang chức năng mới (kế thừa Node)
     */
    public void setView(Node page) {
        if (contentArea != null && page != null) {
            contentArea.getChildren().clear();
            contentArea.getChildren().add(page);
        }
    }

    // =========================================================================
    // GETTERS CHO CONTROLLER ĐIỀU PHỐI (Strict Scope Lock)
    // =========================================================================

    public SidebarView getSidebarView() {
        return sidebarView;
    }

    public HeaderView getHeaderView() {
        return headerView;
    }

    public FooterView getFooterView() {
        return footerView;
    }

    public StackPane getContentArea() {
        return contentArea;
    }
}
