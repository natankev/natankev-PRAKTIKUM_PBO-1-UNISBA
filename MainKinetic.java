/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LiveCoding;
/**
 *
 * @author LENOVO
 */
import java.util.Scanner;

public class MainKinetic {
    
    private double massa;
    private double kecepatan;

    public void setMassa(double massa) {
        this.massa = massa;
    }

    public double getMassa() {
        return massa;
    }

    public void setKecepatan(double kecepatan) {
        this.kecepatan = kecepatan;
    }

    public double getKecepatan() {
        return kecepatan;
    }

    public double hitungEnergiKinetik() {
        return 0.5 * massa * kecepatan * kecepatan;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MainKinetic objek = new MainKinetic();
        
        System.out.print("Masukkan massa (kg): ");
        double massa = input.nextDouble();
        objek.setMassa(massa);

        System.out.print("Masukkan kecepatan (m/s): ");
        double kecepatan = input.nextDouble();
        objek.setKecepatan(kecepatan);

        double hasil = objek.hitungEnergiKinetik();
        System.out.println("Energi Kinetik = " + hasil + " Joule");
    }
}
