package com.thuvien.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * HoaDonMua - Model ánh xạ bảng hoa_don_mua trong database THUVIEN.
 */
public class HoaDonMua {

    private String maHd;
    private String maKh;
    private String maNv;
    private LocalDateTime ngayMua;
    private BigDecimal tongTien;
    private List<ChiTietHoaDon> chiTietList = new ArrayList<>();

    public HoaDonMua() {
    }

    public HoaDonMua(String maHd, String maKh, String maNv, LocalDateTime ngayMua, BigDecimal tongTien) {
        this.maHd = maHd;
        this.maKh = maKh;
        this.maNv = maNv;
        this.ngayMua = ngayMua;
        this.tongTien = tongTien;
    }

    public String getMaHd() {
        return maHd;
    }

    public void setMaHd(String maHd) {
        this.maHd = maHd;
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

    public LocalDateTime getNgayMua() {
        return ngayMua;
    }

    public void setNgayMua(LocalDateTime ngayMua) {
        this.ngayMua = ngayMua;
    }

    public BigDecimal getTongTien() {
        return tongTien;
    }

    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien;
    }

    public List<ChiTietHoaDon> getChiTietList() {
        return chiTietList;
    }

    public void setChiTietList(List<ChiTietHoaDon> chiTietList) {
        this.chiTietList = chiTietList != null ? chiTietList : new ArrayList<>();
    }
}
