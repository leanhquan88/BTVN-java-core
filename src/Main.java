import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // **BAI TAP CAP DO 1**
    // BAI 3
  public static void tongSoChan() {
      Scanner scan = new Scanner(System.in);
      System.out.println("Moi ban nhap so n: ");
      int  n = scan.nextInt();
      int tongChan = 0;
      for(int i = 0; i <= n ; i++){
          if(i % 2 == 0){
              tongChan = tongChan + i;
          }
      }
      System.out.println("tong so chan tu 0 den n = " + tongChan);
  }
    // BAI 4
    public static void demTuChuoi() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap câu: ");
        String str = scan.nextLine();
        int soLuongTu = 0;
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ' '){
               soLuongTu++;
            }
        }
        System.out.println("so luong tu co trong chuoi la: " + (soLuongTu + 1) );
    }
    // BAI 5
    public static void chuCaiDauChuoi() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap câu: ");
        String str = scan.nextLine();
        String chuCaiDau= " ";
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ' '){
               chuCaiDau +=  str.charAt(i+1) + " ";
            }
        }
        System.out.println("chu cai dau cua chuoi la:" + str.charAt(0) + chuCaiDau );
    }
   // **BAI TAP CAP DO 2**
    // BAI 1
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
    // BAI 5
    public static void chuoiDoiXung() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Moi ban nhap chuoi: ");
        String str = scan.nextLine();
        String chuoiDaoNguoc= "";
        for (int i = str.length() - 1; i >= 0; i--){
            chuoiDaoNguoc += str.charAt(i);
        }
        if (chuoiDaoNguoc.equals(str)){
            System.out.println("chuoi doi xung");
        }
        else{
            System.out.println("chuoi khong doi xung");
        }
    }
    public static void main(String[] args) {
        tongSoChan();
        demTuChuoi();//
        chuCaiDauChuoi();
        tinhThue();
        chuoiDoiXung();
    }

}
