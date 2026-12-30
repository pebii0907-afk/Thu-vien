package com.thuvien.model;

import java.math.BigDecimal;

/**
 * ChiTietHoaDon - Model ánh xạ bảng chi_tiet_hoa_don trong database THUVIEN.
 */
public class ChiTietHoaDon {

    private int id;
    private String maHd;
    private String maSach;
    private int soLuong;
    private BigDecimal donGia;
    private BigDecimal thanhTien;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(int id, String maHd, String maSach, int soLuong, BigDecimal donGia, BigDecimal thanhTien) {
        this.id = id;
        this.maHd = maHd;
        this.maSach = maSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }

    public ChiTietHoaDon(String maHd, String maSach, int soLuong, BigDecimal donGia, BigDecimal thanhTien) {
        this.maHd = maHd;
        this.maSach = maSach;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaHd() {
        return maHd;
    }

    public void setMaHd(String maHd) {
        this.maHd = maHd;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getDonGia() {
        return donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia;
    }

    public BigDecimal getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(BigDecimal thanhTien) {
        this.thanhTien = thanhTien;
    }
}
