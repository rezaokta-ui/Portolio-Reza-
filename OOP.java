/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop;

/**
 *
 * @author ASUS
 */
public class OOP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Membuat objek buku1 dari class Buku
        Buku buku1 = new Buku();
        buku1.judul = "cara membuat dimsum";
        buku1.penulis ="Reza oktafiyani";
        buku1.tahun_terbit =2025;
        
        Buku buku2 = new Buku();
        buku2.judul = "cara membuat seblak";
        buku2.penulis ="Resa";
        buku2.tahun_terbit =2024;
        
         Buku buku3 = new Buku();
        buku3.judul = "cara membuat slime";
        buku3.penulis ="dela";
        buku3.tahun_terbit =2020;
        
        // Mnampilkan informasi buku
        buku1.infoBuku();
        buku2.infoBuku();
        buku3.infoBuku();
    }
    
}
