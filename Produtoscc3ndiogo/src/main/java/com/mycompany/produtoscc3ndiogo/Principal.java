/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.produtoscc3ndiogo;

import java.util.Arrays;

/**
 *
 * @author alunodev13
 */
public class Principal {

    public static void main(String[] args) {
        Pizza p1= new Pizza(1,"Marguerita",40.50,"Media",35, Arrays.asList("Frango","Catupiry","Molho de Tomate","Queijo"));
        Bebida b1 = new Bebida(1,"Cerveja",10.70,20);
        b1.darEntrada(40);
        b1.darBaixa(100);
    }
}
