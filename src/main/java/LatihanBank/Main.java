/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanBank;

/**
 *
 * @author Ihsaanalf
 */
public class Main {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SA001", 1000.0, 0.05),
            new CheckingAccount("CA001", 2000.0, 500.0),
            new SavingsAccount("SA002", 1500.0, 0.03),
            new CheckingAccount("CA002", 2500.0, 1000.0)
        };

        for (Account acc : accounts) {
            acc.displayInfo();

            // jika SavingsAccount, tambahkan bunga
            if (acc instanceof SavingsAccount) {
                SavingsAccount sa = (SavingsAccount) acc; // casting
                sa.addInterest();
            }

            // jika CheckingAccount, tampilkan info overdraft
            if (acc instanceof CheckingAccount) {
                CheckingAccount ca = (CheckingAccount) acc; // casting
                ca.showOverdraftInfo();
            }

            System.out.println("-----------------------------");
        }
    }
}
