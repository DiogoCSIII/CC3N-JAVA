/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diogocc3n;
//import java.util.*;
import javax.swing.JOptionPane;
/**
 *
 * @author alunodev13
 */
public class Principal {

    public static void main(String[] args) {
        
        double saldo = 0, limite = 0;
        int agencia = 0, numero = 0;
         Conta c1=new Conta(saldo,limite,agencia,numero);
         Conta c2=new Conta(saldo,limite,agencia,numero);
         Conta [] contas = {c1,c2};
        
        for (int i = 1; i < 3; i++) {
            
         saldo = Double.parseDouble(JOptionPane.showInputDialog("Digite o Saldo da Conta "+i));
        
         limite = Double.parseDouble(JOptionPane.showInputDialog("Digite o Limite da Conta "+i));
        
         agencia = Integer.parseInt(JOptionPane.showInputDialog("Digite a Agencia da Conta "+i));
        
         numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o Numero da Conta "+i));
             switch (i) {
        case 1:
            c1 = new Conta(saldo,limite,agencia,numero);
            break;
        case 2:
            c2 = new Conta(saldo,limite,agencia,numero);
            break;
            
                }
        }
        
        contas[Integer.parseInt(JOptionPane.showInputDialog("Qual Conta voce quer usar para transferir?"))].transferir(contas[Integer.parseInt(JOptionPane.showInputDialog("Transferir para qual conta?"))], Double.parseDouble(JOptionPane.showInputDialog("Digite o Saldo a ser transferido para a conta 1")));
        
        JOptionPane.showMessageDialog(null, c1.getSaldoDisponivel());
       //esta com problemas, dando saldo insuficiente duas vezes precisa consertar
        
    }
}
