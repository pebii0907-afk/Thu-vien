package com.thuvien.model;

/**
 * ChiTietPhieuMuon - Model ánh xạ bảng chi_tiet_phieu_muon trong database THUVIEN.
 */
public class ChiTietPhieuMuon {

    private int id;
    private String maPhieu;
    private String maSach;
    private int soLuong;

    public ChiTietPhieuMuon() {
    }

    public ChiTietPhieuMuon(int id, String maPhieu, String maSach, int soLuong) {
        this.id = id;
        this.maPhieu = maPhieu;
        this.maSach = maSach;
        this.soLuong = soLuong;
    }

    public ChiTietPhieuMuon(String maPhieu, String maSach, int soLuong) {
        this.maPhieu = maPhieu;
        this.maSach = maSach;
        this.soLuong = soLuong;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(String maPhieu) {
        this.maPhieu = maPhieu;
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
}
