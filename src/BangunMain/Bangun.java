/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BangunMain;
import BangunDatar.*;
import BangunRuang.*;
/**
 *
 * @author User
 */
public class Bangun {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang (15, 7);
        System.out.println(" ---Bangun Datar--- ");
        System.out.println(" Luas Persegi Panjang: " + pp.luas());
        System.out.println(" Keliling Persegi Panjang: " + pp.keliling());
        
        Segitiga s = new Segitiga(6, 4, 6, 5, 5);
        System.out.println(" \n Luas Segitiga = " + s.luas());
        System.out.println(" Keliling Segitiga = " + s.keliling());
        
        Lingkaran l = new Lingkaran(5);
        System.out.println(" \n Luas Lingkaran = " + l.luas());
        System.out.println(" Keliling Lingkaran = " + l.keliling());
        
        PersegiEmpat pe = new PersegiEmpat(4);
        System.out.println(" \n Luas Persegi = " + pe.luas());
        System.out.println(" Keliling Persegi = " + pe.keliling());
        
        Balok b = new Balok(5, 3, 4);
        System.out.println(" \n ---Bangun Ruang--- ");
        System.out.println(" Volume Balok = " + b.volume());
        System.out.println(" Luas Permukaan Balok = " + b.luasPermukaan());
        
        Prisma p = new Prisma(6, 3, 6, 2, 5, 10);
        System.out.println(" \n Volume Prisma = " + p.volume());
        System.out.println(" Luas Permukaan Prisma = " + p.luasPermukaan());

        Tabung t = new Tabung(2, 5);
        System.out.println(" \n Volume Tabung = " + t.volume());
        System.out.println(" Luas Permukaan Tabung = " + t.luasPermukaan());

        Kubus k = new Kubus(4);
        System.out.println(" \n Volume Kubus = " + k.volume());
        System.out.println(" Luas Permukaan Kubus = " + k.luasPermukaan());
    }
    
}
