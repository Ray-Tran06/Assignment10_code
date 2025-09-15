package Lec10_AbstractclassAndInterface.OOP_Nguoi;

import java.text.*;
import java.util.*;

public class Nguoi {
    private String HovaTen;
    private Date NgaySinh;
    private String GioiTinh;
    private int CMND;
    
    public Nguoi(){}

    public Nguoi(String HovaTen, Date NgaySinh, String GioiTinh, int CMND) {
        this.HovaTen = HovaTen;
        this.NgaySinh = NgaySinh;
        this.GioiTinh = GioiTinh;
        this.CMND = CMND;
    }

    public String getHovaTen() {
        return HovaTen;
    }

    public void setHovaTen(String HovaTen) {
        this.HovaTen = HovaTen;
    }

    public Date getNgaySinh() {
        return NgaySinh;
    }

    public void setNgaySinh(Date NgaySinh) {
        this.NgaySinh = NgaySinh;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String GioiTinh) {
        this.GioiTinh = GioiTinh;
    }

    public int getCMND() {
        return CMND;
    }

    public void setCMND(int CMND) {
        this.CMND = CMND; 
    }
    public void input()
    {
        try 
        {
            Scanner sc = new Scanner (System.in);
            System.out.println("Nhap thong tin: ");
            System.out.println("Ho va Ten: ");
            setHovaTen(sc.nextLine());
            SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/YYYY");
            System.out.println("Date (dd/MM/yyyy):");
            String NgaySinhString = sc.nextLine();
            setNgaySinh(sdf.parse(NgaySinhString));
            System.out.println("Sex: ");
            setGioiTinh(sc.nextLine());
            System.out.println("CMND: ");
            setCMND(Integer.parseInt(sc.nextLine()));
            
        } catch (ParseException ex) 
        {
            System.out.println("ERROR: " + ex.getMessage());
        }
    }
   
    public void output()
    {
        SimpleDateFormat sdf = new SimpleDateFormat ("DD/MM/YYYY");
        System.out.println("HovaTen= " + getHovaTen() + ", NgaySinh= " + sdf.format(getNgaySinh()) + ", GioiTinh= " + getGioiTinh() + ", CMND= " + getCMND());
    }
}
