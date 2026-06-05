package vn.edu.uit.lab5.model.entity;

import java.time.LocalDate;

public class BenhNhan {
    private String maBN;
    private String tenBN;
    private LocalDate ngaySinh;
    private String diaChi;
    private String dienThoai;
    private boolean gioiTinh;

    public BenhNhan() {
    }

    public BenhNhan(String maBN, String tenBN, LocalDate ngaySinh, String diaChi, String dienThoai, boolean gioiTinh) {
        this.maBN = maBN;
        this.tenBN = tenBN;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.dienThoai = dienThoai;
        this.gioiTinh = gioiTinh;
    }

    public String getMaBN() {
        return maBN;
    }

    public void setMaBN(String maBN) {
        this.maBN = maBN;
    }

    public String getTenBN() {
        return tenBN;
    }

    public void setTenBN(String tenBN) {
        this.tenBN = tenBN;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }
}
