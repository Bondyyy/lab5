package vn.edu.uit.lab5.model.entity;

public class BacSi {
    private String maBS;
    private String tenBS;

    public BacSi() {
    }

    public BacSi(String maBS, String tenBS) {
        this.maBS = maBS;
        this.tenBS = tenBS;
    }

    public String getMaBS() {
        return maBS;
    }

    public void setMaBS(String maBS) {
        this.maBS = maBS;
    }

    public String getTenBS() {
        return tenBS;
    }

    public void setTenBS(String tenBS) {
        this.tenBS = tenBS;
    }

    @Override
    public String toString() {
        return tenBS == null ? "" : tenBS;
    }
}
