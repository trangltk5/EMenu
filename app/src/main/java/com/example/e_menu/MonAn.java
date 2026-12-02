package com.example.e_menu;

public class MonAn {

    private String maMon;
    private String tenMon;
    private String moTa;
    private double giaTien;
    private String imgUrl;

    public MonAn(String maMon, String tenMon, String moTa,
                 double giaTien, String imgUrl) {

        this.maMon = maMon;
        this.tenMon = tenMon;
        this.moTa = moTa;
        this.giaTien = giaTien;
        this.imgUrl = imgUrl;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }
}