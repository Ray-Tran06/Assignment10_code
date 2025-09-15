
package Lec10_AbstractclassAndInterface.OOP_Nguoi;

import java.util.*;

public class GiaoVien extends Nguoi
{
    private String maGiaoVien;
    private String xepLoaiThiDua;
    public GiaoVien(){}

    public GiaoVien(String maGiaoVien, String xepLoaiThiDua, String HovaTen, Date NgaySinh, String GioiTinh, int CMND) {
        super(HovaTen, NgaySinh, GioiTinh, CMND);
        this.maGiaoVien = maGiaoVien;
        this.xepLoaiThiDua = xepLoaiThiDua;
    }

    public String getMaGiaoVien() {
        return maGiaoVien;
    }

    public void setMaGiaoVien(String maGiaoVien) {
        this.maGiaoVien = maGiaoVien;
    }

    public String getXepLoaiThiDua() {
        return xepLoaiThiDua;
    }

    public void setXepLoaiThiDua(String xepLoaiThiDua) {
        this.xepLoaiThiDua = xepLoaiThiDua;
    }
    
    @Override
    public void input()
    {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.println("Ma giao vien: ");
        setMaGiaoVien(sc.nextLine());
        System.out.println("Xep loai thi dua: ");
        setXepLoaiThiDua(sc.nextLine());
    }
    @Override
    public void output()
    {
        super.output();
        System.out.println("maGiaoVien= " + getMaGiaoVien() + ", xepLoaiThiDua= " + getXepLoaiThiDua());
    }
    public void xepLoaiThiDua()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon xep loai thi dua: \n1-loai A, 2-loai B, 3-loai C");
        int danhGia = Integer.parseInt(sc.nextLine());
        switch (danhGia) {
            case 1:
                System.out.println("Thi dua loai A");
            case 2:
                System.out.println("Thi dua loai B");
            case 3:
                System.out.println("Thi dua loai C");
                break;
            default:
                System.out.println("Chon sai");
        }
    }
}
