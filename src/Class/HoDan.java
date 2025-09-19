package Class;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
    private int soNguoi108;
    private int soNha108;
    private Nguoi[] list108;

    public HoDan() {
        list108 = new Nguoi[10];
    }

    public HoDan(String hoTen108, Date ngaySinh108, String ngheNghiep108, int soNguoi108, int soNha108) {
        super(hoTen108, ngaySinh108, ngheNghiep108);
        this.soNguoi108 = soNguoi108;
        this.soNha108 = soNha108;
    }

    public void nhapThongTin(Scanner sc108) {
        System.out.print("\tNhap so nguoi: ");
        soNguoi108 = sc108.nextInt();
        sc108.nextLine();
        System.out.print("\tNhap so nha: ");
        soNha108 = sc108.nextInt();
        sc108.nextLine();
        System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
        for (int i108 = 0; i108 < soNguoi108; i108++) {
            System.out.println("Nguoi thu " + (i108 + 1) + " la:");
            list108[i108] = new Nguoi();
            list108[i108].nhapThongTin(sc108);
        }
    }

    public void hienThiThongTin() {
        System.out.println("\tSo nguoi: " + soNguoi108);
        System.out.println("\tSo nha: " + soNha108);
        System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
        for (int i108 = 0; i108 < soNguoi108; i108++) {
            System.out.println("Nguoi thu " + (i108 + 1) + " la:");
            list108[i108].hienThiThongTin();
        }
    }

    public Nguoi[] getList() {
        return list108;
    }

    public int getSoNguoi() {
        return soNguoi108;
    }
}