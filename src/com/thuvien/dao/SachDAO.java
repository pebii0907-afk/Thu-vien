package com.thuvien.dao;

import com.thuvien.model.Sach;
import com.thuvien.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * SachDAO - Lớp truy xuất dữ liệu bảng sach trong database THUVIEN.
 */
public class SachDAO {

    private static final String SELECT_COLS =
            "ma_sach, ten_sach, tac_gia, ngay_xuat_ban, the_loai, vi_tri_luu_tru, "
                    + "so_luong_ton, gia_ban, so_luong_da_ban, mo_ta, hinh_anh";

    private Sach mapRow(ResultSet rs) throws SQLException {
        Date ngayXb = rs.getDate("ngay_xuat_ban");
        return new Sach(
                rs.getString("ma_sach"),
                rs.getString("ten_sach"),
                rs.getString("tac_gia"),
                ngayXb != null ? ngayXb.toLocalDate() : null,
                rs.getString("the_loai"),
                rs.getString("vi_tri_luu_tru"),
                rs.getInt("so_luong_ton"),
                rs.getBigDecimal("gia_ban"),
                rs.getInt("so_luong_da_ban"),
                rs.getString("mo_ta"),
                rs.getString("hinh_anh")
        );
    }

    public List<Sach> getAll() {
        List<Sach> list = new ArrayList<>();
        String sql = "SELECT " + SELECT_COLS + " FROM sach ORDER BY ma_sach";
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

    public Sach getById(String maSach) {
        String sql = "SELECT " + SELECT_COLS + " FROM sach WHERE ma_sach = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSach);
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

    public List<Sach> search(String keyword) {
        List<Sach> list = new ArrayList<>();
        String sql = "SELECT " + SELECT_COLS + " FROM sach "
                + "WHERE ma_sach LIKE ? OR ten_sach LIKE ? OR tac_gia LIKE ? OR the_loai LIKE ? "
                + "ORDER BY ma_sach";
        String pattern = "%" + (keyword != null ? keyword.trim() : "") + "%";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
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

    public boolean insert(Sach sach) {
        String sql = "INSERT INTO sach (ma_sach, ten_sach, tac_gia, ngay_xuat_ban, the_loai, vi_tri_luu_tru, "
                + "so_luong_ton, gia_ban, so_luong_da_ban, mo_ta, hinh_anh) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sach.getMaSach());
            ps.setString(2, sach.getTenSach());
            ps.setString(3, sach.getTacGia());
            ps.setDate(4, sach.getNgayXuatBan() != null ? Date.valueOf(sach.getNgayXuatBan()) : null);
            ps.setString(5, sach.getTheLoai());
            ps.setString(6, sach.getViTriLuuTru());
            ps.setInt(7, sach.getSoLuongTon());
            ps.setBigDecimal(8, sach.getGiaBan() != null ? sach.getGiaBan() : BigDecimal.ZERO);
            ps.setInt(9, sach.getSoLuongDaBan());
            ps.setString(10, sach.getMoTa());
            ps.setString(11, sach.getHinhAnh());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Sach sach) {
        String sql = "UPDATE sach SET ten_sach = ?, tac_gia = ?, ngay_xuat_ban = ?, the_loai = ?, "
                + "vi_tri_luu_tru = ?, so_luong_ton = ?, gia_ban = ?, so_luong_da_ban = ?, "
                + "mo_ta = ?, hinh_anh = ? WHERE ma_sach = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sach.getTenSach());
            ps.setString(2, sach.getTacGia());
            ps.setDate(3, sach.getNgayXuatBan() != null ? Date.valueOf(sach.getNgayXuatBan()) : null);
            ps.setString(4, sach.getTheLoai());
            ps.setString(5, sach.getViTriLuuTru());
            ps.setInt(6, sach.getSoLuongTon());
            ps.setBigDecimal(7, sach.getGiaBan() != null ? sach.getGiaBan() : BigDecimal.ZERO);
            ps.setInt(8, sach.getSoLuongDaBan());
            ps.setString(9, sach.getMoTa());
            ps.setString(10, sach.getHinhAnh());
            ps.setString(11, sach.getMaSach());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maSach) {
        String sql = "DELETE FROM sach WHERE ma_sach = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSach);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatKhiMua(String maSach, int soLuongMua) {
        String sql = "UPDATE sach SET so_luong_ton = GREATEST(so_luong_ton - ?, 0), "
                + "so_luong_da_ban = so_luong_da_ban + ? WHERE ma_sach = ? AND so_luong_ton >= ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, soLuongMua);
            ps.setInt(2, soLuongMua);
            ps.setString(3, maSach);
            ps.setInt(4, soLuongMua);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateNextMaSach() {
        String sql = "SELECT ma_sach FROM sach ORDER BY LENGTH(ma_sach) DESC, ma_sach DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String last = rs.getString("ma_sach");
                String digits = last != null ? last.replaceAll("\\D+", "") : "";
                if (!digits.isEmpty()) {
                    int next = Integer.parseInt(digits) + 1;
                    return String.format("S%02d", next);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "S01";
    }
}
