package com.thuvien.model;

import java.time.LocalDateTime;

/**
 * TaiKhoan - Model ánh xạ bảng tai_khoan trong database THUVIEN.
 */
public class TaiKhoan {

    private String maNv;
    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String vaiTro;
    private LocalDateTime ngayTao;

    public TaiKhoan() {
    }

    public TaiKhoan(String maNv, String tenDangNhap, String matKhau, String hoTen, String vaiTro, LocalDateTime ngayTao) {
        this.maNv = maNv;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
        this.ngayTao = ngayTao;
    }

    public String getMaNv() {
        return maNv;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }

    public LocalDateTime getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(LocalDateTime ngayTao) {
        this.ngayTao = ngayTao;
    }
}
