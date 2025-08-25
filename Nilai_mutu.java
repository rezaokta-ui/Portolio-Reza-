/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nilai_mutu;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Nilai_mutu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int nilai;
        Scanner input= new Scanner (System.in);
        System.out.println("masukan Nilai Kamu");
        nilai=input.nextInt();
        
    if (nilai >=80 && nilai <=100){
        System.out.println("Anda mendapatkan nilaiA");
    }
    else if (nilai >=70 && nilai <=79){
        System.out.println("anda mendapatkan nilai B");
    }
    else if (nilai >=60 && nilai <=69){
        System.out.println("anda mendapatkan nilai C");
    }
    else if (nilai >=50 && nilai <=59){
        System.out.println("anda mendapatkan nilai D");
}
else {
    System.out.println ("nilai tidak terdaftar");
        }
   }
}




