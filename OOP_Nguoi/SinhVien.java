/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec10_AbstractclassAndInterface.OOP_Nguoi;

import java.util.Date;
import java.util.Scanner;

public class SinhVien extends Nguoi {
    private String maSinhVien;
    private String renLuyen;

    public SinhVien(String maSinhVien, String renLuyen, String HovaTen, Date NgaySinh, String GioiTinh, int CMND) {
        super(HovaTen, NgaySinh, GioiTinh, CMND);
        this.maSinhVien = maSinhVien;
        this.renLuyen = renLuyen;
    }

    public SinhVien() {}

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getRenLuyen() {
        return renLuyen;
    }

    public void setRenLuyen(String renLuyen) {
        this.renLuyen = renLuyen;
    }
    @Override
    public void input()
    {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Ma sinh vien: ");
        setMaSinhVien(sc.nextLine());
        System.out.println("Ren luyen: ");
        setRenLuyen(sc.nextLine());
    }
     @Override
     public void output()
    {
        super.output();
        System.out.println("maSinhVien= " + getMaSinhVien() + ", renLuyen= " + getRenLuyen());
    }
    public void danhGiaRenLuyen()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Danh gia ren luyen: \nChon 1-gioi, 2-kha, 3-trung binh, 4-yeu");
        int danhGia = Integer.parseInt(sc.nextLine());
        switch (danhGia) {
            case 1:
                System.out.println("Gioi");
            case 2:
                System.out.println("Kha");
            case 3:
                System.out.println("Trung Binh");
            case 4:
                System.out.println("Yeu");    
                break;
            default:
                System.out.println("Chon sai");
        }
    }
}
