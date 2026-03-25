/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import API.sysVariaveis;
import Tabelas.Manufatura.tblPedItensGrade;
import br.com.alberflex.model.dao.AlbGradeDAO;
import br.com.alberflex.model.dao.EstrutGradeDAO;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.EstrutGrade;
import java.awt.Color;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;
import org.apache.batik.dom.util.HashTable;

/**
 *
 * @author fveloso
 */
public class ThrValidaEngenhariaNivelUm extends Observable implements Runnable {

    private JPanel txtResultado;
    private String txtEntregaIni;
    private String txtEntregaFim;
    private String txtPedidoIni;
    private String txtPedidoFim;

    public ThrValidaEngenhariaNivelUm(Observer obs,
            JPanel txtResultado,
            String txtEntregaIni,
            String txtEntregaFim,
            String txtPedidoIni,
            String txtPedidoFim) {
        addObserver(obs);
        this.txtResultado = txtResultado;
        this.txtEntregaIni = txtEntregaIni;
        this.txtEntregaFim = txtEntregaFim;
        this.txtPedidoIni = txtPedidoIni;
        this.txtPedidoFim = txtPedidoFim;
    }

    @Override
    public void run() {
        txtResultado.removeAll();

        notifyObservers(0);
        setChanged();

        tblPedItensGrade pig = new tblPedItensGrade();
        pig.FiltrarPedidoData(txtEntregaIni, txtEntregaFim, txtPedidoIni, txtPedidoFim, sysVariaveis.getCodEmpresa());
        pig.setOrder("pi.num_pedido, pi.cod_item");

        if (pig.Buscar()) {
            for (int i = 0; i < pig.getRows(); i++) {
                texto("***Pedido: " + pig.getInt("num_pedido"), Color.BLUE);
                notifyObservers(i * 100 / pig.getRows());
                setChanged();
                validar(new String[]{pig.getString("cod_item"), pig.getString("cod_grade_1"), pig.getString("cod_grade_2"), pig.getString("cod_grade_3"), pig.getString("cod_grade_4"), pig.getString("cod_grade_5")});
                pig.Proximo();
            }
        }

        notifyObservers(100);
        setChanged();

        txtResultado.revalidate();
        txtResultado.repaint();

    }

    private void validar(String[] item) {
        boolean erro = false;
        ItemDAO itemDao = new ItemDAO();
        AlbGradeDAO albGradeDao = new AlbGradeDAO();
        EstrutGrade estrutGrade = new EstrutGrade();
        EstrutGradeDAO estrutGradeDao = new EstrutGradeDAO();
        HashTable acabSubst = new HashTable();

        String textoCompl = "";

        String[] numGrade = new String[5];
        AlbGrade[] gradeModelo = new AlbGrade[5];
        AlbGrade[] gradeItem = new AlbGrade[5];

        //Mensagem na caixa de Texto
        texto("Analisando Item: " + item[0] + " " + item[1] + " " + item[2] + " " + item[3] + " " + item[4] + " " + item[5], null);

        //Identificar Número de Grades
        numGrade = itemDao.getNumGrades(sysVariaveis.getCodEmpresa(), item[0]);

        //Identificar cor padrão
        for (int i = 0; (i < 5 && !numGrade[i].equals("0")); i++) {
            try {
                gradeModelo[i] = albGradeDao.getRegistroCorPadrao(sysVariaveis.getCodEmpresa(), numGrade[i], item[i + 1]);
                gradeItem[i] = albGradeDao.getRegistro(sysVariaveis.getCodEmpresa(), numGrade[i], item[i + 1]);

                if (gradeModelo[i] == null || gradeItem[i] == null) {
                    erro = true;
                }

                if (item[i + 1].trim().equals(gradeModelo[i].getCodGrade().trim())) {
                    textoCompl = "";
                } else {
                    textoCompl = " -> Substituição de acabamento de " + gradeItem[i].getCor_grd_duplicador() + " por " + gradeItem[i].getCod_preco_base();
                    acabSubst.put(gradeItem[i].getCor_grd_duplicador().trim(), gradeItem[i].getCod_preco_base().trim());
                }
                texto("     Grade " + item[i + 1] + " - Grade Modelo: " + gradeModelo[i].getCodGrade() + textoCompl, null);
            } catch (Exception ex) {
                texto("     " + ex.toString(), Color.red);
                erro = true;
            }
        }

        if (!erro) {
            try {
                List<EstrutGrade> listaItem = estrutGradeDao.getComponPrimeiroNivel(sysVariaveis.getCodEmpresa(), item);
                List<EstrutGrade> listaModelo = estrutGradeDao.getComponPrimeiroNivel(sysVariaveis.getCodEmpresa(),
                        new String[]{item[0],
                            numGrade[0].equals("0") ? " " : gradeModelo[0].getCodGrade(),
                            numGrade[1].equals("0") ? " " : gradeModelo[1].getCodGrade(),
                            numGrade[2].equals("0") ? " " : gradeModelo[2].getCodGrade(),
                            numGrade[3].equals("0") ? " " : gradeModelo[3].getCodGrade(),
                            numGrade[4].equals("0") ? " " : gradeModelo[4].getCodGrade()
                        });
                int registrosItem = listaItem.size();
                int registrosModelo = listaModelo.size();

                int contItem = 0;
                int contModelo = 0;

                if (registrosModelo == 0) {
                    texto("     Não existe estrutura no modelo.", Color.RED);
                } else {
                    if (registrosModelo == 0) {
                        texto("     Não existe estrutura no Item.", Color.RED);
                    } else {
                        while (contModelo < registrosModelo || contItem < registrosItem) {

                            if (contModelo == registrosModelo) {
                                contModelo = registrosModelo - 1;
                            }

                            if (contItem == registrosItem) {
                                contItem = registrosItem - 1;
                            }

                            String itemFixoModelo = listaModelo.get(contModelo).getItemCompon().getCodItem().trim().substring(0, listaModelo.get(contModelo).getItemCompon().getCodItem().trim().length() - 2);
                            String itemFixoItem = listaItem.get(contItem).getItemCompon().getCodItem().trim().substring(0, listaItem.get(contItem).getItemCompon().getCodItem().trim().length() - 2);

                            if (itemFixoItem.trim().compareTo(itemFixoModelo.trim()) != 0) {
                                if (itemFixoItem.trim().compareTo(itemFixoModelo.trim()) > 0) {
                                    texto("     Item " + itemFixoItem + " não existe no modelo.", Color.RED);
                                } else {
                                    texto("     Item " + itemFixoModelo + " não encontrado no item.", Color.RED);
                                }
                            } else {
                                if (!listaModelo.get(contModelo).getItemCompon().getCodItem().trim().equals(codigoComponentePadrao(listaItem.get(contItem).getItemCompon().getCodItem(), acabSubst))) {
                                    texto("          Acabamento em desacordo com modelo. Procurado: " + listaModelo.get(contModelo).getItemCompon().getCodItem() + " - Encontrado: " + listaItem.get(contItem).getItemCompon().getCodItem(), Color.RED);
                                } else {
                                    if (listaModelo.get(contModelo).getQtdNecessaria() != listaItem.get(contItem).getQtdNecessaria()) {
                                        texto("          Quantidade Divergente. Item: " + listaItem.get(contItem).getItemCompon().getCodItem() + " - Procurado: " + listaModelo.get(contModelo).getQtdNecessaria() + " - Encontrado: " + listaItem.get(contItem).getQtdNecessaria(), Color.RED);
                                    } else {
                                        texto("          Modelo: " + listaModelo.get(contModelo).getItemCompon().getCodItem() + " - Item: " + listaItem.get(contItem).getItemCompon().getCodItem() + " - OK", null);
                                    }
                                }
                            }
                            contModelo++;
                            contItem++;
                        }
                    }
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private String codigoComponentePadrao(String codigo, HashTable acabSubst) {
        String result = codigo;
        String acab = codigo.trim().substring(codigo.trim().length() - 2, codigo.trim().length());
        if (acabSubst.get(acab) != null) {
            result = codigo.trim().substring(0, codigo.trim().length() - 2) + acabSubst.get(acab);
        }
        return result;
    }

    public void texto(String txt, Color color) {
        JLabel lbl = new JLabel(txt);
        if (color != null) {
            lbl.setForeground(color);
        }
        txtResultado.add(lbl);
    }
}
