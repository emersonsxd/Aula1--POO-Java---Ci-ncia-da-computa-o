//Emerson Arruda Maia
//Feito em: 12/08/2025
//Primeira aula JAVA(POO)


package com.mycompany.aula01;
        

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;

public class Aula01 {

    public static void main(String[] args) {
        JFrame janela = new  JFrame();
        JLabel texto = new JLabel("olá mundo",SwingConstants.CENTER);
        JFrame janela02= new JFrame();
        JButton botao = new JButton();
        
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
        janela.setSize(800,600);
        janela.setLocationRelativeTo(null);
        janela.setTitle("Quebrando a maldição");
       
        janela.add(texto);
    
        janela02.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela02.setVisible(true);
        janela02.setSize(800,800);
        
        botao.setSize(50,50);
        janela02.add(botao);
    }
}
