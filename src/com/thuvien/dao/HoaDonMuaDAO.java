package com.thuvien.dao;

import com.thuvien.model.ChiTietHoaDon;
import com.thuvien.model.HoaDonMua;
import com.thuvien.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * HoaDonMuaDAO - Lớp truy xuất dữ liệu bảng hoa_don_mua và chi_tiet_hoa_don trong database THUVIEN.
 */
public class HoaDonMuaDAO {

    private HoaDonMua mapHoaDon(ResultSet rs) throws SQLException {
        Timestamp ngayMuaTs = rs.getTimestamp("ngay_mua");
        return new HoaDonMua(
                rs.getString("ma_hd"),
                rs.getString("ma_kh"),
                rs.getString("ma_nv"),
                ngayMuaTs != null ? ngayMuaTs.toLocalDateTime() : null,
                rs.getBigDecimal("tong_tien")
        );
    }

    private ChiTietHoaDon mapChiTiet(ResultSet rs) throws SQLException {
        return new ChiTietHoaDon(
                rs.getInt("id"),
                rs.getString("ma_hd"),
                rs.getString("ma_sach"),
                rs.getInt("so_luong"),
                rs.getBigDecimal("don_gia"),
                rs.getBigDecimal("thanh_tien")
        );
    }

    public List<HoaDonMua> getAll() {
        List<HoaDonMua> list = new ArrayList<>();
        String sql = "SELECT ma_hd, ma_kh, ma_nv, ngay_mua, tong_tien FROM hoa_don_mua ORDER BY ngay_mua DESC, ma_hd";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapHoaDon(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public HoaDonMua getById(String maHd) {
        String sql = "SELECT ma_hd, ma_kh, ma_nv, ngay_mua, tong_tien FROM hoa_don_mua WHERE ma_hd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maHd);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    HoaDonMua hd = mapHoaDon(rs);
                    hd.setChiTietList(getChiTietByMaHd(maHd));
                    return hd;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<HoaDonMua> getByMaKh(String maKh) {
        List<HoaDonMua> list = new ArrayList<>();
        String sql = "SELECT ma_hd, ma_kh, ma_nv, ngay_mua, tong_tien FROM hoa_don_mua WHERE ma_kh = ? ORDER BY ngay_mua DESC, ma_hd";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKh);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapHoaDon(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<ChiTietHoaDon> getChiTietByMaHd(String maHd) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        String sql = "SELECT id, ma_hd, ma_sach, so_luong, don_gia, thanh_tien FROM chi_tiet_hoa_don WHERE ma_hd = ? ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maHd);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapChiTiet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(HoaDonMua hd) {
        return insert(hd, hd != null ? hd.getChiTietList() : null);
    }

    public boolean insert(HoaDonMua hd, List<ChiTietHoaDon> chiTietList) {
        String sqlHoaDon = "INSERT INTO hoa_don_mua (ma_hd, ma_kh, ma_nv, ngay_mua, tong_tien) "
                + "VALUES (?, ?, ?, COALESCE(?, CURRENT_TIMESTAMP), ?)";
        String sqlChiTiet = "INSERT INTO chi_tiet_hoa_don (ma_hd, ma_sach, so_luong, don_gia, thanh_tien) "
                + "VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psHd = conn.prepareStatement(sqlHoaDon)) {
                psHd.setString(1, hd.getMaHd());
                psHd.setString(2, hd.getMaKh());
                psHd.setString(3, hd.getMaNv());
                psHd.setTimestamp(4, hd.getNgayMua() != null ? Timestamp.valueOf(hd.getNgayMua()) : null);
                psHd.setBigDecimal(5, hd.getTongTien() != null ? hd.getTongTien() : BigDecimal.ZERO);
                psHd.executeUpdate();
            }

            if (chiTietList != null && !chiTietList.isEmpty()) {
                try (PreparedStatement psCt = conn.prepareStatement(sqlChiTiet)) {
                    for (ChiTietHoaDon ct : chiTietList) {
                        int soLuong = ct.getSoLuong() > 0 ? ct.getSoLuong() : 1;
                        BigDecimal donGia = ct.getDonGia() != null ? ct.getDonGia() : BigDecimal.ZERO;
                        BigDecimal thanhTien = ct.getThanhTien() != null
                                ? ct.getThanhTien()
                                : donGia.multiply(BigDecimal.valueOf(soLuong));

                        psCt.setString(1, hd.getMaHd());
                        psCt.setString(2, ct.getMaSach());
                        psCt.setInt(3, soLuong);
                        psCt.setBigDecimal(4, donGia);
                        psCt.setBigDecimal(5, thanhTien);
                        psCt.addBatch();
                    }
                    psCt.executeBatch();
                }
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            DBConnection.closeConnection(conn);
        }
        return false;
    }

    public boolean update(HoaDonMua hd) {
        String sql = "UPDATE hoa_don_mua SET ma_kh = ?, ma_nv = ?, ngay_mua = ?, tong_tien = ? WHERE ma_hd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hd.getMaKh());
            ps.setString(2, hd.getMaNv());
            ps.setTimestamp(3, hd.getNgayMua() != null ? Timestamp.valueOf(hd.getNgayMua()) : null);
            ps.setBigDecimal(4, hd.getTongTien() != null ? hd.getTongTien() : BigDecimal.ZERO);
            ps.setString(5, hd.getMaHd());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maHd) {
        String sql = "DELETE FROM hoa_don_mua WHERE ma_hd = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maHd);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateNextMaHd() {
        String sql = "SELECT ma_hd FROM hoa_don_mua WHERE ma_hd LIKE 'HD%' ORDER BY LENGTH(ma_hd) DESC, ma_hd DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String last = rs.getString("ma_hd");
                String digits = last != null ? last.replaceAll("\\D+", "") : "";
                if (!digits.isEmpty()) {
                    int next = Integer.parseInt(digits) + 1;
                    return String.format("HD%03d", next);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "HD001";
    }
}
