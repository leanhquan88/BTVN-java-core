import java.lang.reflect.Array;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void tinhThue(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap so thu nhap: ");
        double thuNhap = scan.nextDouble();
        double tongThue = 0;
        if(thuNhap >0 && thuNhap <= 5){
            System.out.println("Thue phai tra cho khi chiu thue 5%: " + (thuNhap*0.05));
        }
        else if(thuNhap > 5 && thuNhap <= 10){
            tongThue = ((thuNhap - 5)*0.1) + (5 * 0.05);
            System.out.println("Thue phai tra cho khi chiu thue 10%: " + tongThue);
        }
        else if(thuNhap >10 && thuNhap <= 18){
            tongThue = ((thuNhap - 10)*0.15)+5*0.1+5*0.05;
            System.out.println("Thue phai tra cho khi chiu thue 15%: " + tongThue);
        }
        else if(thuNhap >18 && thuNhap <= 32){
            tongThue = ((thuNhap - 18)*0.2)+8*0.15+5*0.1+5*0.05;
            System.out.println("Thue phai tra cho khi chiu thue 20%: " + tongThue);
        }
        else if(thuNhap >32 && thuNhap <= 52){
            tongThue =((thuNhap - 32)*0.25)+14*0.2+8*0.15+5*0.1+5*0.05;
            System.out.println("Thue phai tra cho khi chiu thue 25%: " + tongThue);
        }
        else if(thuNhap >52 && thuNhap <= 80){
            tongThue = ((thuNhap - 52)*0.3)+20*0.25+14*0.2+8*0.15+5*0.1+5*0.05;
            System.out.println("Thue phai tra cho khi chiu thue 30%: " + tongThue);
        }
        else if (thuNhap > 0){
            tongThue = ((thuNhap-80)*0.35)+28*0.3+20*0.25+14*0.2+8*0.15+5*0.1+5*0.05;
            System.out.println("Thue phai tra cho khi chiu thue 35%: " + tongThue);
        }
        else if (thuNhap <= 0){
            System.out.println("Thu nhap phai lon hon 0");
        }

    }
    public static void tinhTienDien(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap so dien tieu thu: ");
        double soDien = scan.nextDouble();
        double tongTien = 0;
        if (soDien < 0) {
            System.out.println("So dien phai lon hon hoac bang 0");
            return;
        }

        if (soDien >= 0 && soDien <= 50) {
            tongTien = soDien * 1500;
            System.out.println("Tien dien (muc 1.500d/kWh): " + tongTien);
        }
        else if (soDien > 50 && soDien <= 100) {
            tongTien = (soDien - 50) * 2000 + 50 * 1500;
            System.out.println("Tien dien (muc 2.000d/kWh): " + tongTien);
        }
        else if (soDien > 100 && soDien <= 200) {
            tongTien = (soDien - 100) * 2500 + 50 * 2000 + 50 * 1500;
            System.out.println("Tien dien (muc 2.500d/kWh): " + tongTien);
        }
        else if (soDien > 200 && soDien <= 300) {
            tongTien = (soDien - 200) * 3000 + 100 * 2500 + 50 * 2000 + 50 * 1500;
            System.out.println("Tien dien (muc 3.000d/kWh): " + tongTien);
        }
        else { // soDien > 300
            tongTien = (soDien - 300) * 3500 + 100 * 3000 + 100 * 2500 + 50 * 2000 + 50 * 1500;
            System.out.println("Tien dien (muc 3.500d/kWh): " + tongTien);
        }
    }
    public static void daoChuoi(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap chuoi: ");
        String chuoi = scan.nextLine();
        String ketQua = "";
        for(int i = chuoi.length() - 1; i >=0; i--){
            ketQua = ketQua + chuoi.charAt(i);
        }
        System.out.println("ket qua dao chuoi la: " + ketQua);

    }
    public static void xoaNguyenAm(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap chuoi: ");
        String str = scan.nextLine();
        String strKetQua = "";
        for (int i = 0; i < str.length(); i++){
            if(str.charAt(i) != 'u' && str.charAt(i) != 'e' && str.charAt(i) != 'o' && str.charAt(i) != 'a' && str.charAt(i) != 'i'){
                strKetQua = strKetQua + str.charAt(i);
            }
        }
        System.out.println("chuoi xoa nguyen am: " + strKetQua);
    }
    public static void soLonThuHai(){
        int[] arrNum = {1, 2, 9, 4, 5, 6, 8};
        int maximum = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < arrNum.length; i++) {
            if (arrNum[i] > maximum) {
                secondMax = maximum;
                maximum = arrNum[i];
            } else if (arrNum[i] > secondMax && arrNum[i] < maximum) {
                secondMax = arrNum[i];
            }
        }
        System.out.println("So lon thu hai la: " + secondMax);
    }

    public static void main(String[] args) {
        tinhThue();
        tinhTienDien();
        daoChuoi();
        xoaNguyenAm();
        soLonThuHai();
    };

}
