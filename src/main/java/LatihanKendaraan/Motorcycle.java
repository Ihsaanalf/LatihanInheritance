/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanKendaraan;

/**
 *
 * @author Ihsaanalf
 */
public class Motorcycle extends Vehicle {

    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " motorcycle starts with a button.");
    }
}
