package com.thuvien.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * PhieuMuon - Model ánh xạ bảng phieu_muon trong database THUVIEN.
 */
public class PhieuMuon {

    private String maPhieu;
    private String maKh;
    private String maNv;
    private LocalDate ngayMuon;
    private LocalDate hanTra;
    private LocalDate ngayTraThucTe;
    private String trangThai;
    private List<ChiTietPhieuMuon> chiTietList = new ArrayList<>();

    public PhieuMuon() {
    }

    public PhieuMuon(String maPhieu, String maKh, String maNv, LocalDate ngayMuon, LocalDate hanTra,
                     LocalDate ngayTraThucTe, String trangThai) {
        this.maPhieu = maPhieu;
        this.maKh = maKh;
        this.maNv = maNv;
        this.ngayMuon = ngayMuon;
        this.hanTra = hanTra;
        this.ngayTraThucTe = ngayTraThucTe;
        this.trangThai = trangThai;
    }

    public String getMaPhieu() {
        return maPhieu;
    }

    public void setMaPhieu(String maPhieu) {
        this.maPhieu = maPhieu;
    }

    public String getMaKh() {
        return maKh;
    }

    public void setMaKh(String maKh) {
        this.maKh = maKh;
    }

    public String getMaNv() {
        return maNv;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }

    public LocalDate getNgayMuon() {
        return ngayMuon;
    }

    public void setNgayMuon(LocalDate ngayMuon) {
        this.ngayMuon = ngayMuon;
    }

    public LocalDate getHanTra() {
        return hanTra;
    }

    public void setHanTra(LocalDate hanTra) {
        this.hanTra = hanTra;
    }

    public LocalDate getNgayTraThucTe() {
        return ngayTraThucTe;
    }

    public void setNgayTraThucTe(LocalDate ngayTraThucTe) {
        this.ngayTraThucTe = ngayTraThucTe;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public List<ChiTietPhieuMuon> getChiTietList() {
        return chiTietList;
    }

    public void setChiTietList(List<ChiTietPhieuMuon> chiTietList) {
        this.chiTietList = chiTietList != null ? chiTietList : new ArrayList<>();
    }
}
