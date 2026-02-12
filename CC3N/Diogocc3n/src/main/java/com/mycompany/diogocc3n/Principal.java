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
            Conta c1 = new Conta();
            
            c1.creditar(100);
            c1.debitar(10);
            System.out.println(c1.getSaldo());
}}
