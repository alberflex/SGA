/*
 * Impressora.java
 *
 * Created on 26 de Janeiro de 2007, 08:54
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package br.com.alberflex.util;

import java.awt.Graphics;
import java.awt.PrintJob;
import java.awt.Toolkit;
import java.awt.Frame;
import java.util.List;
import java.awt.Font;
import javax.swing.JOptionPane;

public class Impressora {

    // Imprime saída em formato padrão
    public void imprimir(List texto) {
        // cria um frame temporário, onde será desenhado o texto a ser impresso
        Frame f = new Frame("Frame temporário");
        f.pack();
        // pega o Toolkit do Frame
        Toolkit tk = f.getToolkit();
        // Pega os serviços de impressão existentes no computador.
        PrintJob pj = tk.getPrintJob(f, "print" , null);
        // Aqui se inicia a impressão
        if (pj != null) {
            
            for(int i = 0; i < texto.size(); i+=30) {
                Graphics g = pj.getGraphics();
                g.setFont(new Font("Courier New", Font.PLAIN, 12));
                g.drawString( "[SISTEMA DE GESTÃO ALBERFLEX]" , 50, 30);
                g.setFont(new Font("Courier New", Font.PLAIN, 9));
                int y = 70;
                for(int j = i; j < i + 30; j++) {
                    if(j < texto.size()) {
                        g.drawString(texto.get(j).toString(), 50, y);
                        y += 20;
                    }
                }
                g.dispose();
            }
            
            // encerra a impressão
            pj.end();
        }
        // desfaz o frame temporário
        f.dispose();
    }

    // Imprime List em tamanho de fonte definida por parâmetro.
    // Pode apresentar falhas em alguns tamanhos de fontes.
    public void imprimir(List texto, String titulo, int FontSize) {
        
        /*
         * Configuração ideal para fonte tamanho 7
         * LinhasPagina = 60
         * EspacoLinhas = 10
         */
        
        int LinhasPagina;
        int EspacoLinhas;
        int Pagina = 1;
        
        // Fonte deve estar entre 6 e 20
        if (FontSize < 6 || FontSize > 20) {
            JOptionPane.showMessageDialog(null, "Tamanho de Fonte não permitido!");
        } else {
            
            // Calcula o número de linhas por página de acordo com o tamanho da fonte (retrato)
            /*
            if (FontSize <= 10) {
                LinhasPagina = 55;
                EspacoLinhas = 10;
            } else if (FontSize <= 15) {
                LinhasPagina = 50;
                EspacoLinhas = 15;
            } else {
                LinhasPagina = 30;
                EspacoLinhas = 20;
            }
            */
            
            // Calcula o número de linhas por página de acordo com o tamanho da fonte (paisagem)
            if (FontSize <= 10) {
                LinhasPagina = 43;
                EspacoLinhas = 10;
            } else if (FontSize <= 15) {
                LinhasPagina = 38;
                EspacoLinhas = 15;
            } else {
                LinhasPagina = 19;
                EspacoLinhas = 20;
            }
            
            // cria um frame temporário, onde será desenhado o texto a ser impresso
            Frame f = new Frame("Frame temporário");
            f.pack();

            // pega o Toolkit do Frame
            Toolkit tk = f.getToolkit();

            // Pega os serviços de impressão existentes no computador.
            PrintJob pj = tk.getPrintJob(f, "print" , null);            
            
            // Cria uma página formatada para paisagem
            // PageFormat landscape = pj.defaultPage();
            // landscape.setOrientation(PageFormat.LANDSCAPE);
            
            // Aqui se inicia a impressão
            if (pj != null) {

                for(int i = 0; i < texto.size(); i += LinhasPagina) {
                    Graphics g = pj.getGraphics();
                    g.setFont(new Font("Courier New", Font.PLAIN, FontSize + 2));
                    g.drawString( "[SISTEMA DE GESTÃO ALBERFLEX | " + titulo + "]" , 50, 20);
                    g.setFont(new Font("Courier New", Font.PLAIN, FontSize));
                    
                    int y = 70;
                    for(int j = i; j < i + LinhasPagina; j++) {
                        if(j < texto.size()) {
                            g.drawString(texto.get(j).toString(), 50, y);
                            y += EspacoLinhas;                            
                        }
                    }
                    g.drawString("pagina " + Pagina, 50, y + 50);
                    Pagina++;
                    g.dispose();
                }

                // encerra a impressão
                pj.end();
            }
            // desfaz o frame temporário
            f.dispose();
        }
                
        
    }
    
    public void imprimir(List texto, String titulo, int FontSize, int linhas) {
        
        /*
         * Configuração ideal para fonte tamanho 7
         * LinhasPagina = 60
         * EspacoLinhas = 10
         */
        
        int LinhasPagina;
        int EspacoLinhas;
        int Pagina = 1;
        
        // Fonte deve estar entre 6 e 20
        if (FontSize < 6 || FontSize > 20) {
            JOptionPane.showMessageDialog(null, "Tamanho de Fonte não permitido!");
        } else {
            
            // Calcula o número de linhas por página de acordo com o tamanho da fonte (retrato)
            /*
            if (FontSize <= 10) {
                LinhasPagina = 55;
                EspacoLinhas = 10;
            } else if (FontSize <= 15) {
                LinhasPagina = 50;
                EspacoLinhas = 15;
            } else {
                LinhasPagina = 30;
                EspacoLinhas = 20;
            }
            */
            
            // Calcula o número de linhas por página de acordo com o tamanho da fonte (paisagem)
            LinhasPagina = linhas;
            EspacoLinhas = 12;            
            
            // cria um frame temporário, onde será desenhado o texto a ser impresso
            Frame f = new Frame("Frame temporário");
            f.pack();

            // pega o Toolkit do Frame
            Toolkit tk = f.getToolkit();

            // Pega os serviços de impressão existentes no computador.
            PrintJob pj = tk.getPrintJob(f, "print" , null);            
            
            // Cria uma página formatada para paisagem
            // PageFormat landscape = pj.defaultPage();
            // landscape.setOrientation(PageFormat.LANDSCAPE);
            
            // Aqui se inicia a impressão
            if (pj != null) {

                for(int i = 0; i < texto.size(); i += LinhasPagina) {
                    Graphics g = pj.getGraphics();
                    g.setFont(new Font("Courier New", Font.PLAIN, FontSize + 2));
                    g.drawString( "[SISTEMA DE GESTÃO ALBERFLEX | " + titulo + "]" , 50, 20);
                    g.setFont(new Font("Courier New", Font.PLAIN, FontSize));
                    
                    int y = 70;
                    for(int j = i; j < i + LinhasPagina; j++) {
                        if(j < texto.size()) {
                            g.drawString(texto.get(j).toString(), 50, y);
                            y += EspacoLinhas;                            
                        }
                    }
                    g.drawString("pagina " + Pagina, 50, y + 50);
                    Pagina++;
                    g.dispose();
                }

                // encerra a impressão
                pj.end();
            }
            // desfaz o frame temporário
            f.dispose();
        }
                
        
    }
    
}



