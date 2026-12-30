package com.thuvien.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Sach - Model ánh xạ bảng sach trong database THUVIEN.
 */
public class Sach {

    private String maSach;
    private String tenSach;
    private String tacGia;
    private LocalDate ngayXuatBan;
    private String theLoai;
    private String viTriLuuTru;
    private int soLuongTon;
    private BigDecimal giaBan;
    private int soLuongDaBan;
    private String moTa;
    private String hinhAnh;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, int soLuongTon) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.soLuongTon = soLuongTon;
        this.giaBan = BigDecimal.ZERO;
    }

    public Sach(String maSach, String tenSach, String tacGia, LocalDate ngayXuatBan, String theLoai,
                String viTriLuuTru, int soLuongTon, BigDecimal giaBan, int soLuongDaBan,
                String moTa, String hinhAnh) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.ngayXuatBan = ngayXuatBan;
        this.theLoai = theLoai;
        this.viTriLuuTru = viTriLuuTru;
        this.soLuongTon = soLuongTon;
        this.giaBan = giaBan;
        this.soLuongDaBan = soLuongDaBan;
        this.moTa = moTa;
        this.hinhAnh = hinhAnh;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public LocalDate getNgayXuatBan() {
        return ngayXuatBan;
    }

    public void setNgayXuatBan(LocalDate ngayXuatBan) {
        this.ngayXuatBan = ngayXuatBan;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public String getViTriLuuTru() {
        return viTriLuuTru;
    }

    public void setViTriLuuTru(String viTriLuuTru) {
        this.viTriLuuTru = viTriLuuTru;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public int getSoLuong() {
        return soLuongTon;
    }

    public void setSoLuong(int soLuong) {
        this.soLuongTon = soLuong;
    }

    public BigDecimal getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(BigDecimal giaBan) {
        this.giaBan = giaBan;
    }

    public int getSoLuongDaBan() {
        return soLuongDaBan;
    }

    public void setSoLuongDaBan(int soLuongDaBan) {
        this.soLuongDaBan = soLuongDaBan;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
}
