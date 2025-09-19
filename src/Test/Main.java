package Test;

import java.util.Scanner;

import Class.KhuPho;

public class Main {

    public static void main(String[] args108) {
        Scanner sc108 = new Scanner(System.in);

        KhuPho qlkp108 = new KhuPho();

        qlkp108.nhapDanhSach(sc108);

        System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
        qlkp108.timKiemThongTin();
    }

}