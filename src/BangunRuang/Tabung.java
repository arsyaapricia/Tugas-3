/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BangunRuang;
import BangunDatar.Lingkaran;
/**
 *
 * @author User
 */
public class Tabung extends Lingkaran {
    public double tinggi;
    
    public Tabung(double r, double tinggi) {
        super(r);
        this.tinggi = tinggi;
    }
    public double volume() {
        return super.luas() * tinggi;
    }
    public double luasPermukaan() {
        return 2 * super.luas() + super.keliling() * tinggi;
    }
}
