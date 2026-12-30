package com.thuvien.dao;

import com.thuvien.model.ChiTietPhieuMuon;
import com.thuvien.model.PhieuMuon;
import com.thuvien.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * PhieuMuonDAO - Lớp truy xuất dữ liệu bảng phieu_muon và chi_tiet_phieu_muon trong database THUVIEN.
 */
public class PhieuMuonDAO {

    private PhieuMuon mapPhieuMuon(ResultSet rs) throws SQLException {
        Date ngayMuonDate = rs.getDate("ngay_muon");
        Date hanTraDate = rs.getDate("han_tra");
        Date ngayTraDate = rs.getDate("ngay_tra_thuc_te");
        return new PhieuMuon(
                rs.getString("ma_phieu"),
                rs.getString("ma_kh"),
                rs.getString("ma_nv"),
                ngayMuonDate != null ? ngayMuonDate.toLocalDate() : null,
                hanTraDate != null ? hanTraDate.toLocalDate() : null,
                ngayTraDate != null ? ngayTraDate.toLocalDate() : null,
                rs.getString("trang_thai")
        );
    }

    private ChiTietPhieuMuon mapChiTiet(ResultSet rs) throws SQLException {
        return new ChiTietPhieuMuon(
                rs.getInt("id"),
                rs.getString("ma_phieu"),
                rs.getString("ma_sach"),
                rs.getInt("so_luong")
        );
    }

    public List<PhieuMuon> getAll() {
        List<PhieuMuon> list = new ArrayList<>();
        String sql = "SELECT ma_phieu, ma_kh, ma_nv, ngay_muon, han_tra, ngay_tra_thuc_te, trang_thai "
                + "FROM phieu_muon ORDER BY ngay_muon DESC, ma_phieu";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapPhieuMuon(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public PhieuMuon getById(String maPhieu) {
        String sql = "SELECT ma_phieu, ma_kh, ma_nv, ngay_muon, han_tra, ngay_tra_thuc_te, trang_thai "
                + "FROM phieu_muon WHERE ma_phieu = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PhieuMuon pm = mapPhieuMuon(rs);
                    pm.setChiTietList(getChiTietByMaPhieu(maPhieu));
                    return pm;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<PhieuMuon> getByMaKh(String maKh) {
        List<PhieuMuon> list = new ArrayList<>();
        String sql = "SELECT ma_phieu, ma_kh, ma_nv, ngay_muon, han_tra, ngay_tra_thuc_te, trang_thai "
                + "FROM phieu_muon WHERE ma_kh = ? ORDER BY ngay_muon DESC, ma_phieu";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maKh);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapPhieuMuon(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<ChiTietPhieuMuon> getChiTietByMaPhieu(String maPhieu) {
        List<ChiTietPhieuMuon> list = new ArrayList<>();
        String sql = "SELECT id, ma_phieu, ma_sach, so_luong FROM chi_tiet_phieu_muon WHERE ma_phieu = ? ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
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

    public boolean insert(PhieuMuon pm) {
        return insert(pm, pm != null ? pm.getChiTietList() : null);
    }

    public boolean insert(PhieuMuon pm, List<ChiTietPhieuMuon> chiTietList) {
        String sqlPhieu = "INSERT INTO phieu_muon (ma_phieu, ma_kh, ma_nv, ngay_muon, han_tra, ngay_tra_thuc_te, trang_thai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlChiTiet = "INSERT INTO chi_tiet_phieu_muon (ma_phieu, ma_sach, so_luong) VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psPhieu = conn.prepareStatement(sqlPhieu)) {
                psPhieu.setString(1, pm.getMaPhieu());
                psPhieu.setString(2, pm.getMaKh());
                psPhieu.setString(3, pm.getMaNv());
                psPhieu.setDate(4, pm.getNgayMuon() != null ? Date.valueOf(pm.getNgayMuon()) : null);
                psPhieu.setDate(5, pm.getHanTra() != null ? Date.valueOf(pm.getHanTra()) : null);
                psPhieu.setDate(6, pm.getNgayTraThucTe() != null ? Date.valueOf(pm.getNgayTraThucTe()) : null);
                psPhieu.setString(7, pm.getTrangThai() != null && !pm.getTrangThai().isBlank() ? pm.getTrangThai() : "DANG_MUON");
                psPhieu.executeUpdate();
            }

            if (chiTietList != null && !chiTietList.isEmpty()) {
                try (PreparedStatement psCt = conn.prepareStatement(sqlChiTiet)) {
                    for (ChiTietPhieuMuon ct : chiTietList) {
                        psCt.setString(1, pm.getMaPhieu());
                        psCt.setString(2, ct.getMaSach());
                        psCt.setInt(3, ct.getSoLuong() > 0 ? ct.getSoLuong() : 1);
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

    public boolean update(PhieuMuon pm) {
        String sql = "UPDATE phieu_muon SET ma_kh = ?, ma_nv = ?, ngay_muon = ?, han_tra = ?, "
                + "ngay_tra_thuc_te = ?, trang_thai = ? WHERE ma_phieu = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pm.getMaKh());
            ps.setString(2, pm.getMaNv());
            ps.setDate(3, pm.getNgayMuon() != null ? Date.valueOf(pm.getNgayMuon()) : null);
            ps.setDate(4, pm.getHanTra() != null ? Date.valueOf(pm.getHanTra()) : null);
            ps.setDate(5, pm.getNgayTraThucTe() != null ? Date.valueOf(pm.getNgayTraThucTe()) : null);
            ps.setString(6, pm.getTrangThai() != null && !pm.getTrangThai().isBlank() ? pm.getTrangThai() : "DANG_MUON");
            ps.setString(7, pm.getMaPhieu());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean capNhatTraSach(String maPhieu, LocalDate ngayTraThucTe, String trangThai) {
        String sql = "UPDATE phieu_muon SET ngay_tra_thuc_te = ?, trang_thai = ? WHERE ma_phieu = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, ngayTraThucTe != null ? Date.valueOf(ngayTraThucTe) : null);
            ps.setString(2, trangThai != null && !trangThai.isBlank() ? trangThai : "DA_TRA");
            ps.setString(3, maPhieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean giaHan(String maPhieu, LocalDate hanTraMoi) {
        String sql = "UPDATE phieu_muon SET han_tra = ? WHERE ma_phieu = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, hanTraMoi != null ? Date.valueOf(hanTraMoi) : null);
            ps.setString(2, maPhieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(String maPhieu) {
        String sql = "DELETE FROM phieu_muon WHERE ma_phieu = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhieu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateNextMaPhieu() {
        String sql = "SELECT ma_phieu FROM phieu_muon WHERE ma_phieu LIKE 'PM%' ORDER BY LENGTH(ma_phieu) DESC, ma_phieu DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String last = rs.getString("ma_phieu");
                String digits = last != null ? last.replaceAll("\\D+", "") : "";
                if (!digits.isEmpty()) {
                    int next = Integer.parseInt(digits) + 1;
                    return String.format("PM%03d", next);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "PM001";
    }
}
