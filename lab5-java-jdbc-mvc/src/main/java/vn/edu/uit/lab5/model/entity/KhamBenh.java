package vn.edu.uit.lab5.model.entity;

import java.time.LocalDate;

public class KhamBenh {
    private String maKB;
    private String maBN;
    private String maBS;
    private LocalDate ngayKham;
    private String yeuCauKham;
    private String ketLuan;
    private boolean thanhToan;
    private String tenBenhNhan;
    private String tenBacSi;

    public KhamBenh() {
    }

    public KhamBenh(String maKB, String maBN, String maBS, LocalDate ngayKham,
                    String yeuCauKham, String ketLuan, boolean thanhToan) {
        this.maKB = maKB;
        this.maBN = maBN;
        this.maBS = maBS;
        this.ngayKham = ngayKham;
        this.yeuCauKham = yeuCauKham;
        this.ketLuan = ketLuan;
        this.thanhToan = thanhToan;
    }

    public String getMaKB() {
        return maKB;
    }

    public void setMaKB(String maKB) {
        this.maKB = maKB;
    }

    public String getMaBN() {
        return maBN;
    }

    public void setMaBN(String maBN) {
        this.maBN = maBN;
    }

    public String getMaBS() {
        return maBS;
    }

    public void setMaBS(String maBS) {
        this.maBS = maBS;
    }

    public LocalDate getNgayKham() {
        return ngayKham;
    }

    public void setNgayKham(LocalDate ngayKham) {
        this.ngayKham = ngayKham;
    }

    public String getYeuCauKham() {
        return yeuCauKham;
    }

    public void setYeuCauKham(String yeuCauKham) {
        this.yeuCauKham = yeuCauKham;
    }

    public String getKetLuan() {
        return ketLuan;
    }

    public void setKetLuan(String ketLuan) {
        this.ketLuan = ketLuan;
    }

    public boolean isThanhToan() {
        return thanhToan;
    }

    public void setThanhToan(boolean thanhToan) {
        this.thanhToan = thanhToan;
    }

    public String getTenBenhNhan() {
        return tenBenhNhan;
    }

    public void setTenBenhNhan(String tenBenhNhan) {
        this.tenBenhNhan = tenBenhNhan;
    }

    public String getTenBacSi() {
        return tenBacSi;
    }

    public void setTenBacSi(String tenBacSi) {
        this.tenBacSi = tenBacSi;
    }

    @Override
    public String toString() {
        if (tenBenhNhan != null && !tenBenhNhan.isBlank()) {
            return tenBenhNhan;
        }
        return maKB == null ? "" : maKB;
    }
}
