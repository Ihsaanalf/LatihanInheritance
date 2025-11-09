/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanKendaraan;

/**
 *
 * @author Ihsaanalf
 */
public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("Toyota"),
            new Motorcycle("Honda"),
            new Car("Suzuki"),
            new Motorcycle("Yamaha")
        };

        for (Vehicle v : vehicles) {
            v.start(); 
        }
    }
}

