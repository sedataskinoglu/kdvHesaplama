import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //degiskenler
        double tutar ;

        //kullanicidan veri alma
        Scanner input=new Scanner(System.in);
        System.out.print("Tutari giriniz:");
        tutar=input.nextDouble();

        if (tutar < 1000){
            double kdvOrani = 0.18;
            double kdvTutari = tutar * kdvOrani;
            double kdvliTutar = tutar + kdvTutari;
            System.out.println("Kdvli tutar:" + kdvliTutar);

        }else{
            double kdvOrani= 0.8;
            double kdvTutari = tutar * kdvOrani;
            double kdvliTutar = tutar + kdvTutari;
            System.out.println("Kdvli tutar:" + kdvliTutar);
        }

    }
}