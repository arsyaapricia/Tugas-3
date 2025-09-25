/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BangunRuang;
import BangunDatar.Segitiga;
/**
 *
 * @author User
 */
public class Prisma extends Segitiga {
    public double tinggiPrisma;
    
    public Prisma(double alas, double tinggi, double sisiA, double sisiB, double sisiC, double tinggiPrisma) {
        super(alas, tinggi, sisiA, sisiB, sisiC);
        this.tinggiPrisma = tinggiPrisma;
    }
    public double volume() {
        return super.luas() * tinggiPrisma;
    }
    public double luasPermukaan() {
        return 2 * super.luas() + super.keliling() * tinggiPrisma;
    }

}
