package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
    private String hoTen108;
    private Date ngaySinh108;
    private String ngheNghiep108;

    public Nguoi() {

    }

    public Nguoi(String hoTen108, Date ngaySinh108, String ngheNghiep108) {
        this.hoTen108 = hoTen108;
        this.ngaySinh108 = ngaySinh108;
        this.ngheNghiep108 = ngheNghiep108;
    }

    public void nhapThongTin(Scanner sc108) {
        System.out.print("\tNhap ho ten: ");
        hoTen108 = sc108.nextLine();
        System.out.print("\tNhap ngay sinh: ");
        String strDate108 = sc108.nextLine();
        ngaySinh108 = strToDate(strDate108);
        System.out.print("\tNhap nghe nghiep: ");
        ngheNghiep108 = sc108.nextLine();
    }

    private Date strToDate(String strDate108) {
        Date date108 = null;

        SimpleDateFormat sdf108 = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date108 = sdf108.parse(strDate108);
        } catch (ParseException e108) {
            System.out.println("Loi dinh dang ngay thang!");
        }

        return date108;
    }

    public void hienThiThongTin() {
        System.out.println("\tHo ten: " + hoTen108);
        System.out.println("\tNgay sinh: " + dateToString(ngaySinh108));
        System.out.println("\tNghe nghiep: " + ngheNghiep108);
    }

    private String dateToString(Date date108) {
        SimpleDateFormat sdf108 = new SimpleDateFormat("dd-MM-yyyy");

        String strDate108 = sdf108.format(date108);

        return strDate108;
    }

    public Date getNgaySinh() {
        return ngaySinh108;
    }
}