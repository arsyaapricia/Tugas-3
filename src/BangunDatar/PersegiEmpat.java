/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BangunDatar;

/**
 *
 * @author User
 */
public class PersegiEmpat {
    public double sisi;
    
    public PersegiEmpat(double sisi) {
        this.sisi = sisi;
    }
    public double luas() {
        return sisi * sisi;
    }
    public double keliling() {
        return 4 * sisi;
    }
}
