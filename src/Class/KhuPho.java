package Class;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class KhuPho {
    private ArrayList<HoDan> dshd108;

    public KhuPho() {
        dshd108 = new ArrayList<HoDan>(10);
    }

    public void themHoDan(HoDan hoDan108) {
        dshd108.add(hoDan108);
    }

    public void nhapDanhSach(Scanner sc108) {
        HoDan hoDan108;

        System.out.print("Nhap vao so ho dan: ");
        int soHoDan108 = sc108.nextInt();
        sc108.nextLine();

        System.out.println("Nhap vao thong tin cho tung ho dan:");
        for (int i108 = 0; i108 < soHoDan108; i108++) {
            System.out.println("Ho dan thu " + (i108 + 1) + " la:");
            hoDan108 = new HoDan();
            hoDan108.nhapThongTin(sc108);
            themHoDan(hoDan108);
        }
    }

    public void hienThiDanhSach() {
        int n108 = dshd108.size();

        for (int i108 = 0; i108 < n108; i108++) {
            System.out.println("Ho dan thu " + (i108 + 1) + " la:");
            dshd108.get(i108).hienThiThongTin();
        }
    }

    public void timKiemThongTin() {
        Date now108 = new Date();
        int namHienTai108 = now108.getYear() + 1900;

        Nguoi[] dstv108 = null;

        for (HoDan hoDan108 : dshd108) {
            dstv108 = hoDan108.getList();
            for (int i108 = 0; i108 < hoDan108.getSoNguoi(); i108++) {
                if (namHienTai108 - (dstv108[i108].getNgaySinh().getYear() + 1900) == 80) {
                    hoDan108.hienThiThongTin();
                }
            }
        }
    }
}