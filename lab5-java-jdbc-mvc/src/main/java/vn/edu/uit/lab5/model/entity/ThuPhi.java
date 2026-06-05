package vn.edu.uit.lab5.model.entity;

public class ThuPhi {
    private String maKB;
    private String maDV;
    private String tenDV;
    private long donGia;
    private int soLuong;
    private long thanhTien;

    public ThuPhi() {
    }

    public ThuPhi(String maKB, String maDV, int soLuong, long thanhTien) {
        this.maKB = maKB;
        this.maDV = maDV;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
    }

    public ThuPhi(String maKB, String maDV, String tenDV, long donGia, int soLuong, long thanhTien) {
        this.maKB = maKB;
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
    }

    public String getMaKB() {
        return maKB;
    }

    public void setMaKB(String maKB) {
        this.maKB = maKB;
    }

    public String getMaDV() {
        return maDV;
    }

    public void setMaDV(String maDV) {
        this.maDV = maDV;
    }

    public String getTenDV() {
        return tenDV;
    }

    public void setTenDV(String tenDV) {
        this.tenDV = tenDV;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(long thanhTien) {
        this.thanhTien = thanhTien;
    }
}
