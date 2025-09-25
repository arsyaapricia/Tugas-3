/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BangunRuang;
import BangunDatar.PersegiEmpat;
/**
 *
 * @author User
 */
public class Kubus extends PersegiEmpat {
    public Kubus(double sisi) {
        super(sisi);
    }
    public double volume() {
        return sisi * sisi;
    }
    public double luasPermukaan() {
        return 6 * super.luas();
    }
}
    
