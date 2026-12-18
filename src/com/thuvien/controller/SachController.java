package com.thuvien.controller;

import com.thuvien.dao.SachDAO;
import com.thuvien.model.Sach;
import com.thuvien.view.pages.quanlysach.IndexSachView;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * SachController - Kết nối dữ liệu bảng sach thông qua SachDAO với các màn hình Quản lý sách.
 */
public class SachController {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private final SachDAO sachDAO = new SachDAO();

    public void loadDanhSachSach(IndexSachView view) {
        if (view == null) return;
        List<Sach> list = sachDAO.getAll();
        List<String[]> rows = new ArrayList<>();
        for (Sach s : list) {
            rows.add(new String[]{
                    s.getMaSach(),
                    s.getTenSach(),
                    String.valueOf(s.getSoLuongTon())
            });
        }
        view.setDanhSachSach(rows);
    }

    public Sach getSachByMa(String maSach) {
        return sachDAO.getById(maSach);
    }

    public boolean luuSachMoi(String tenSach, String ngayXbText, String theLoai,
                              String tacGia, String soLuongText, String viTri) {
        Sach s = new Sach();
        s.setMaSach(sachDAO.generateNextMaSach());
        s.setTenSach(tenSach);
        s.setNgayXuatBan(parseDate(ngayXbText));
        s.setTheLoai(theLoai);
        s.setTacGia(tacGia);
        s.setSoLuongTon(parseIntSafe(soLuongText, 0));
        s.setViTriLuuTru(viTri);
        s.setGiaBan(BigDecimal.ZERO);
        s.setSoLuongDaBan(0);
        return sachDAO.insert(s);
    }

    public boolean capNhatSach(String maSach, String tenSach, String ngayXbText, String theLoai,
                               String tacGia, String soLuongText, String viTri) {
        Sach existing = sachDAO.getById(maSach);
        if (existing == null) {
            return false;
        }
        existing.setTenSach(tenSach);
        existing.setNgayXuatBan(parseDate(ngayXbText));
        existing.setTheLoai(theLoai);
        existing.setTacGia(tacGia);
        existing.setSoLuongTon(parseIntSafe(soLuongText, existing.getSoLuongTon()));
        existing.setViTriLuuTru(viTri);
        return sachDAO.update(existing);
    }

    public boolean xoaSach(String maSach) {
        return sachDAO.delete(maSach);
    }

    public String formatNgay(LocalDate date) {
        return date != null ? date.format(DATE_FORMAT) : "";
    }

    private LocalDate parseDate(String text) {
        if (text == null || text.isBlank()) return null;
        String trimmed = text.trim();
        try {
            return LocalDate.parse(trimmed, DATE_FORMAT);
        } catch (Exception ignored) {
        }
        try {
            return LocalDate.parse(trimmed);
        } catch (Exception ignored) {
        }
        return null;
    }

    private int parseIntSafe(String text, int fallback) {
        if (text == null || text.isBlank()) return fallback;
        try {
            return Math.max(0, Integer.parseInt(text.trim()));
        } catch (NumberFormatException e) {
            return fallback;
        }
    }
}
