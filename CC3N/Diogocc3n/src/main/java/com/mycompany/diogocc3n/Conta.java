package com.mycompany.diogocc3n;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alunodev13
 */
public class Conta {
    private double saldo;
    public double saldopub;
    public void creditar (double valor) {
        saldo = saldo + valor;
    }
    public void debitar (double valor) {
        saldo = saldo - valor;
    }
   // Getter
    public double getSaldo() {
        return saldo;
    }

   
    }

    
    
