/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cursoealuno;

import javax.swing.JOptionPane;
/**
 *
 * @author alunolab13
 */
public class Principal {
    public static void main(String[] args) {
        
        System.out.println("Insira os Dados do seu Curso:");
        String codcurso = JOptionPane.showInputDialog("Digite o codigo do curso ");
        String nomecurso = JOptionPane.showInputDialog("Digite o nome do curso ");
        
        Curso cc = new Curso(codcurso,nomecurso);
        
        String nomealuno = JOptionPane.showInputDialog("Digite o nome do aluno ");
        int matricula = Integer.parseInt(JOptionPane.showInputDialog("Digite a matricula do aluno "));
        String curso= JOptionPane.showInputDialog("Digite o curso do aluno ");
        Aluno a1 = new Aluno(nomealuno,matricula,cc);
        
        System.out.println(""+a1.getNomeCurso());
    }
}
