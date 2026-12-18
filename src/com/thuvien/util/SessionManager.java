package com.thuvien.util;

import com.thuvien.model.KhachHang;
import com.thuvien.model.TaiKhoan;

/**
 * SessionManager - Lưu thông tin người dùng đang đăng nhập (Nhân viên/Admin hoặc Khách hàng).
 */
public class SessionManager {

    private static TaiKhoan currentTaiKhoan;
    private static KhachHang currentKhachHang;

    private SessionManager() {
    }

    public static void setCurrentTaiKhoan(TaiKhoan taiKhoan) {
        currentTaiKhoan = taiKhoan;
        currentKhachHang = null;
    }

    public static void setCurrentKhachHang(KhachHang khachHang) {
        currentKhachHang = khachHang;
        currentTaiKhoan = null;
    }

    public static TaiKhoan getCurrentTaiKhoan() {
        return currentTaiKhoan;
    }

    public static KhachHang getCurrentKhachHang() {
        return currentKhachHang;
    }

    public static boolean isNhanVien() {
        return currentTaiKhoan != null;
    }

    public static boolean isAdmin() {
        return currentTaiKhoan != null && "ADMIN".equalsIgnoreCase(currentTaiKhoan.getVaiTro());
    }

    public static boolean isKhachHang() {
        return currentKhachHang != null;
    }

    public static String getDisplayName() {
        if (currentTaiKhoan != null) {
            return currentTaiKhoan.getHoTen();
        }
        if (currentKhachHang != null) {
            return currentKhachHang.getHoTen();
        }
        return "Khách";
    }

    public static void clear() {
        currentTaiKhoan = null;
        currentKhachHang = null;
    }
}
