/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.produtoscc3ndiogo;

/**
 *
 * @author alunodev13
 */
public class Bebida extends Produto {
    private int qntestoque;

    public Bebida() {
    }

    public Bebida( int codigo, String nome, double valor,int qntestoque) {
        super(codigo, nome, valor);
        this.qntestoque = qntestoque;
    }

    public int getQntestoque() {
        return qntestoque;
    }

    public void setQntestoque(int qntestoque) {
        this.qntestoque = qntestoque;
    }
    
    public void darEntrada(int quantidade) {
        this.qntestoque += quantidade;
    }
    
    public void darBaixa(int quantidade){
        if(quantidade>this.qntestoque){
            System.out.println("Quantidade insuficiente no estoque, quantidade atual:"+this.qntestoque);
        }
        this.qntestoque -= quantidade;
    }
    
}
