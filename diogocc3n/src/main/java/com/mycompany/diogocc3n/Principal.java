/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diogocc3n;

/**
 *
 * @author alunodev13
 */
public class Principal {

    public static void main(String[] args) {
        
        Conta c1=new Conta(1000,100,20,01);
        Conta c2=new Conta(1000,100,20,01);
        c2.transferir(c1, 400);
        System.out.println(""+c1.getSaldo());
        
        System.out.println("Hello World!");
        
        
    }
}
