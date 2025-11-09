/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanShape;

/**
 *
 * @author Ihsaanalf
 */
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Triangle(4, 5),
            new Rectangle(6, 3),
            new Circle(2.5)
        };

        double totalArea = 0;
        for (Shape s : shapes) {
            double a = s.area();
            System.out.println(s.getClass().getSimpleName() + " area: " + a);
            totalArea += a;
        }

        System.out.println("---------------------");
        System.out.println("Total area: " + totalArea);
    }
}
