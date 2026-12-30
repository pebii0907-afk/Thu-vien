package com.thuvien.dao;

import com.thuvien.model.KhachHang;
import com.thuvien.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * KhachHangDAO - Lớp truy xuất dữ liệu bảng khach_hang trong database THUVIEN.
 */
public class KhachHangDAO {

    private KhachHang mapRow(ResultSet rs) throws SQLException {
        Date ngaySinhDate = rs.getDate("ngay_sinh");
        return new KhachHang(
                rs.getString("ma_kh"),
                rs.getString("ho_ten"),
                ngaySinhDate != null ? ngaySinhDate.toLocalDate() : null,
                rs.getString("sdt"),
                rs.getString("cccd"),
                rs.getString("email"),
                rs.getString("dia_chi_thuong_tru"),
                rs.getString("mat_khau")
        );
    }

    public List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT ma_kh, ho_ten, ngay_sinh, sdt, cccd, email, dia_chi_thuong_tru, mat_khau "
                + "FROM khach_hang ORDER BY ma_kh";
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

    public KhachHang getById(String maKh) {
        String sql = "SELECT ma_kh, ho_ten, ngay_sinh, sdt, cccd, email, dia_chi_thuong_tru, mat_khau "
                + "FROM khach_hang WHERE ma_kh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKh);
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

    public KhachHang dangNhap(String taiKhoan, String matKhau) {
        String sql = "SELECT ma_kh, ho_ten, ngay_sinh, sdt, cccd, email, dia_chi_thuong_tru, mat_khau "
                + "FROM khach_hang WHERE (ma_kh = ? OR ho_ten = ? OR email = ? OR sdt = ?) AND mat_khau = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, taiKhoan);
            ps.setString(2, taiKhoan);
            ps.setString(3, taiKhoan);
            ps.setString(4, taiKhoan);
            ps.setString(5, matKhau);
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

    public List<KhachHang> search(String keyword) {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT ma_kh, ho_ten, ngay_sinh, sdt, cccd, email, dia_chi_thuong_tru, mat_khau "
                + "FROM khach_hang "
                + "WHERE ma_kh LIKE ? OR ho_ten LIKE ? OR sdt LIKE ? OR cccd LIKE ? OR email LIKE ? "
                + "ORDER BY ma_kh";
        String pattern = "%" + (keyword != null ? keyword.trim() : "") + "%";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, pattern);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(KhachHang kh) {
        String sql = "INSERT INTO khach_hang (ma_kh, ho_ten, ngay_sinh, sdt, cccd, email, dia_chi_thuong_tru, mat_khau) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kh.getMaKh());
            ps.setString(2, kh.getHoTen());
            ps.setDate(3, kh.getNgaySinh() != null ? Date.valueOf(kh.getNgaySinh()) : null);
            ps.setString(4, kh.getSdt());
            ps.setString(5, kh.getCccd());
            ps.setString(6, kh.getEmail());
            ps.setString(7, kh.getDiaChiThuongTru());
            ps.setString(8, kh.getMatKhau());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(KhachHang kh) {
        String sql = "UPDATE khach_hang SET ho_ten = ?, ngay_sinh = ?, sdt = ?, cccd = ?, email = ?, "
                + "dia_chi_thuong_tru = ?, mat_khau = ? WHERE ma_kh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kh.getHoTen());
            ps.setDate(2, kh.getNgaySinh() != null ? Date.valueOf(kh.getNgaySinh()) : null);
            ps.setString(3, kh.getSdt());
            ps.setString(4, kh.getCccd());
            ps.setString(5, kh.getEmail());
            ps.setString(6, kh.getDiaChiThuongTru());
            ps.setString(7, kh.getMatKhau());
            ps.setString(8, kh.getMaKh());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maKh) {
        String sql = "DELETE FROM khach_hang WHERE ma_kh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKh);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateNextMaKh() {
        String sql = "SELECT ma_kh FROM khach_hang WHERE ma_kh LIKE 'KH%' ORDER BY LENGTH(ma_kh) DESC, ma_kh DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String last = rs.getString("ma_kh");
                String digits = last != null ? last.replaceAll("\\D+", "") : "";
                if (!digits.isEmpty()) {
                    int next = Integer.parseInt(digits) + 1;
                    return String.format("KH%02d", next);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "KH01";
    }
}
