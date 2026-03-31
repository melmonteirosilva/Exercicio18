/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio18;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class Exercicio18 {

    public static void main(String[] args) {
        double desconto = 0, preco;
        String categoria, nome;
        
        nome = JOptionPane.showInputDialog("Digite o Nome");
        
        

        categoria = JOptionPane.showInputDialog("""
                                            insira as categorias para os descontos
                                             a - 10%
                                             b - 15%
                                             c - 20%
                                             d - 25%
                                             e - 50%""");

        preco = Double.parseDouble(JOptionPane.showInputDialog("Digite o Preço: "));
        char categoriachar = categoria.charAt(0);

        switch (categoriachar) {
            case 'a':
                desconto = 0.10;
                JOptionPane.showMessageDialog(null,nome + ", o valor final é: " + (preco - (preco * desconto)));
                break;
            case 'b':
                desconto = 0.15;
                JOptionPane.showMessageDialog(null,nome + ", o valor final é: " + (preco - (preco * desconto)));
                break;
            case 'c':
                desconto = 0.20;
                JOptionPane.showMessageDialog(null,nome + ", o valor final é: " + (preco - (preco * desconto)));
                break;
            case 'd':
                desconto = 0.25;
                JOptionPane.showMessageDialog(null,nome + ", o valor final é: " + (preco - (preco * desconto)));
                break;
            case 'e':
                desconto = 0.50;
                JOptionPane.showMessageDialog(null,nome + ", o valor final é: " + (preco - (preco * desconto)));
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida! ");
        }
    }
}
