/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diogocc3n;
import java.util.*;
/**
 *
 * @author alunodev13
 */
public class Principal {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite a saldo da Conta 1");
        int saldo = sc.nextInt();
        
        System.out.println("Digite a limite da Conta 1");
        int limite = sc.nextInt();
        
        System.out.println("Digite a agencia da Conta 1");
        int agencia = sc.nextInt();
        
        System.out.println("Digite a numero da Conta 1");
        int numero = sc.nextInt();
        
        Conta c1=new Conta(saldo,limite,agencia,numero);
        
        System.out.println("Digite a saldo da Conta 2");
        saldo = sc.nextInt();
        
        System.out.println("Digite a limite da Conta 2");
        limite = sc.nextInt();
        
        System.out.println("Digite a agencia da Conta 2");
        agencia = sc.nextInt();
        
        System.out.println("Digite a numero da Conta 2");
        numero = sc.nextInt();
        
        Conta c2=new Conta(saldo,limite,agencia,numero);
        
        c2.transferir(c1, 400);
        System.out.println(""+c2.getSaldo());
        
        System.out.println("Hello World!");
        
        
    }
}
