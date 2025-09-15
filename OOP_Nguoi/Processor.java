/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec10_AbstractclassAndInterface.OOP_Nguoi;

import java.util.Scanner;

public class Processor {
    public static void main(String [] args)
    {
        int tieptuc = 1;
        do 
        {            
            Scanner sc = new Scanner(System.in);
            System.out.println("Ban muon nhap thong tin cho ai ? 1-Sinh vien, 2-Giao vien: ");
            int luaChon = Integer.parseInt(sc.nextLine());
            if (luaChon == 1) 
            {
                SinhVien sinhVien = new SinhVien();
                sinhVien.input();
                sinhVien.danhGiaRenLuyen();
                sinhVien.output();
            }else
            if (luaChon == 2)
            {
                GiaoVien giaoVien = new GiaoVien();
                giaoVien.input();
                giaoVien.xepLoaiThiDua();
                giaoVien.output();
            }
            else
            {
                System.out.println("Nhap sai");
            }
            System.out.println("\nTiep tuc? 1-Co, 0-Khong");
            tieptuc = Integer.parseInt(sc.nextLine());
        } while (tieptuc != 0);
    }
}
