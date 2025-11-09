/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanBank;

/**
 *
 * @author Ihsaanalf
 */
public class CheckingAccount extends Account {
    double overdraftLimit;

    public CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public void showOverdraftInfo() {
        System.out.println("Checking account " + accNo + " has overdraft limit: " + overdraftLimit);
    }
}
