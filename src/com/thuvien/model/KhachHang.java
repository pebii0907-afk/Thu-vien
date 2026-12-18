package com.thuvien.model;

import java.time.LocalDate;

/**
 * KhachHang - Model ánh xạ bảng khach_hang trong database THUVIEN.
 */
public class KhachHang {

    private String maKh;
    private String hoTen;
    private LocalDate ngaySinh;
    private String sdt;
    private String cccd;
    private String email;
    private String diaChiThuongTru;
    private String matKhau;

    public KhachHang() {
    }

    public KhachHang(String maKh, String hoTen, LocalDate ngaySinh, String sdt, String cccd, String email,
                     String diaChiThuongTru, String matKhau) {
        this.maKh = maKh;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.sdt = sdt;
        this.cccd = cccd;
        this.email = email;
        this.diaChiThuongTru = diaChiThuongTru;
        this.matKhau = matKhau;
    }

    public String getMaKh() {
        return maKh;
    }

    public void setMaKh(String maKh) {
        this.maKh = maKh;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getCccd() {
        return cccd;
    }

    public void setCccd(String cccd) {
        this.cccd = cccd;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDiaChiThuongTru() {
        return diaChiThuongTru;
    }

    public void setDiaChiThuongTru(String diaChiThuongTru) {
        this.diaChiThuongTru = diaChiThuongTru;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }
}
