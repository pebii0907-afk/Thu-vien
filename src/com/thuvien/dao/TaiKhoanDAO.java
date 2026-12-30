package com.thuvien.dao;

import com.thuvien.model.TaiKhoan;
import com.thuvien.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * TaiKhoanDAO - Lớp truy xuất dữ liệu bảng tai_khoan trong database THUVIEN.
 */
public class TaiKhoanDAO {

    private TaiKhoan mapRow(ResultSet rs) throws SQLException {
        Timestamp ngayTaoTs = rs.getTimestamp("ngay_tao");
        return new TaiKhoan(
                rs.getString("ma_nv"),
                rs.getString("ten_dang_nhap"),
                rs.getString("mat_khau"),
                rs.getString("ho_ten"),
                rs.getString("vai_tro"),
                ngayTaoTs != null ? ngayTaoTs.toLocalDateTime() : null
        );
    }

    public List<TaiKhoan> getAll() {
        List<TaiKhoan> list = new ArrayList<>();
        String sql = "SELECT ma_nv, ten_dang_nhap, mat_khau, ho_ten, vai_tro, ngay_tao FROM tai_khoan ORDER BY ma_nv";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public TaiKhoan getById(String maNv) {
        String sql = "SELECT ma_nv, ten_dang_nhap, mat_khau, ho_ten, vai_tro, ngay_tao FROM tai_khoan WHERE ma_nv = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maNv);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public TaiKhoan getByTenDangNhap(String tenDangNhap) {
        String sql = "SELECT ma_nv, ten_dang_nhap, mat_khau, ho_ten, vai_tro, ngay_tao FROM tai_khoan WHERE ten_dang_nhap = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) {
        String sql = "SELECT ma_nv, ten_dang_nhap, mat_khau, ho_ten, vai_tro, ngay_tao "
                + "FROM tai_khoan WHERE ten_dang_nhap = ? AND mat_khau = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDangNhap);
            ps.setString(2, matKhau);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(TaiKhoan tk) {
        String sql = "INSERT INTO tai_khoan (ma_nv, ten_dang_nhap, mat_khau, ho_ten, vai_tro, ngay_tao) "
                + "VALUES (?, ?, ?, ?, ?, COALESCE(?, CURRENT_TIMESTAMP))";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tk.getMaNv());
            ps.setString(2, tk.getTenDangNhap());
            ps.setString(3, tk.getMatKhau());
            ps.setString(4, tk.getHoTen());
            ps.setString(5, tk.getVaiTro() != null && !tk.getVaiTro().isBlank() ? tk.getVaiTro() : "NHAN_VIEN");
            ps.setTimestamp(6, tk.getNgayTao() != null ? Timestamp.valueOf(tk.getNgayTao()) : null);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(TaiKhoan tk) {
        String sql = "UPDATE tai_khoan SET ten_dang_nhap = ?, mat_khau = ?, ho_ten = ?, vai_tro = ? WHERE ma_nv = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tk.getTenDangNhap());
            ps.setString(2, tk.getMatKhau());
            ps.setString(3, tk.getHoTen());
            ps.setString(4, tk.getVaiTro() != null && !tk.getVaiTro().isBlank() ? tk.getVaiTro() : "NHAN_VIEN");
            ps.setString(5, tk.getMaNv());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maNv) {
        String sql = "DELETE FROM tai_khoan WHERE ma_nv = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maNv);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

