/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BangunDatar;

/**
 *
 * @author User
 */
public class Lingkaran {
    public double r;
    
    public Lingkaran(double r) {
        this.r = r;
    }
    public double luas() {
        return Math.PI * r * r;
    }
    public double keliling() {
        return 2 * Math.PI * r;
    }
}
