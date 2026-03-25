/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Gerencial;

import br.com.alberflex.model.thread.ThrCarregarImagemAtividades;
import br.com.alberflex.model.dao.SolAtividadesGruposDAO;
import br.com.alberflex.model.dao.SolAtividadesUsuariosDAO;
import br.com.alberflex.model.dto.SolAtividadesGrupos;
import br.com.alberflex.model.dto.SolAtividadesUsuarios;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import util.Data;

/**
 *
 * @author fveloso
 */
public class SGER008scrAnaliseAtividadesVideo extends javax.swing.JInternalFrame implements Observer {

    private ThrCarregarImagemAtividades carregaImagens;
    private Thread thrImagens;
    private ImageIcon imagem;
    private int imagemSelecionada;
    private boolean play;

    /**
     * Creates new form SGER007scrAnaliseAtividades
     */
    public SGER008scrAnaliseAtividadesVideo() {
        initComponents();
        Data data = new Data();
        dtcData.setDate(data.getDate());
        imagemSelecionada = 0;
        play = false;

        carregaImagens = new ThrCarregarImagemAtividades(this);
        thrImagens = new Thread(carregaImagens);

        carregarGrupos();
    }

    private void travar(boolean travar) {
        pnlGrupos.setVisible(!travar);
        pnlEquipe.setVisible(!travar);
        pnlSelecao.setVisible(!travar);
        btnPrimeiro.setEnabled(!travar);
        btnAnterior.setEnabled(!travar);
        btnProximo.setEnabled(!travar);
        btnUltimo.setEnabled(!travar);
    }

    private void startThread() {
        String usuario = "";

        for (int i = 1; i < pnlEquipe.getComponentCount() && usuario.equals(""); i++) {
            if (((JRadioButton) pnlEquipe.getComponent(i)).isSelected()) {
                usuario = ((JRadioButton) pnlEquipe.getComponent(i)).getName();
            }
        }

        carregaImagens.shutdown();
        while (carregaImagens.isAtivo()) {
            carregaImagens.shutdown();
        }

        if (!usuario.equals("")) {
            carregaImagens.setData(dtcData.getDate());
            carregaImagens.setNumeroVideo(imagemSelecionada);
            carregaImagens.setPlay(play);
            carregaImagens.setTodos(rbtTodos.isSelected());
            carregaImagens.setUsuario(usuario);

            thrImagens = new Thread(carregaImagens);
            thrImagens.start();
        }
    }

    private void carregarGrupos() {
        //Remover Componentes
        for (int i = pnlGrupos.getComponentCount() - 1; i > 0; i--) {
            pnlGrupos.remove(i);
        }

        //incluir componentes;
        List<SolAtividadesGrupos> grupos = new LinkedList<SolAtividadesGrupos>();
        grupos = (new SolAtividadesGruposDAO()).getGrupos();

        for (int i = 0; i < grupos.size(); i++) {
            JCheckBox chk = new JCheckBox();
            chk.setFont(new java.awt.Font("Verdana", 0, 10));
            chk.setText(grupos.get(i).getDenGrupo());
            chk.setName(grupos.get(i).getCodGrupo());
            chk.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    gruposActionPerformed(evt);
                }
            });

            pnlGrupos.add(chk);
        }
        revalidate();
        repaint();
    }

    private void gruposActionPerformed(java.awt.event.ActionEvent evt) {
        carregarEquipe();
    }

    private void equipeActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void carregarEquipe() {
        //Remover Componentes
        for (int i = pnlEquipe.getComponentCount() - 1; i > 0; i--) {
            pnlEquipe.remove(i);
        }

        //Grupos selecionados
        List<String> lstGrupos = new LinkedList<String>();
        for (int i = 1; i < pnlGrupos.getComponentCount(); i++) {
            if (((JCheckBox) pnlGrupos.getComponent(i)).isSelected()) {
                lstGrupos.add(((JCheckBox) pnlGrupos.getComponent(i)).getName());
            }
        }

        if (lstGrupos.size() > 0) {
            //incluir componentes;
            List<SolAtividadesUsuarios> usuarios = new LinkedList<SolAtividadesUsuarios>();
            usuarios = (new SolAtividadesUsuariosDAO()).getUsuarios(lstGrupos);

            for (int i = 0; i < usuarios.size(); i++) {
                JRadioButton rbt = new JRadioButton();
                rbt.setFont(new java.awt.Font("Verdana", 0, 10));
                rbt.setText(usuarios.get(i).getNomUsuario().trim() + " ("+usuarios.get(i).getCodUsuario()+")");
                rbt.setName(usuarios.get(i).getCodUsuario());
                rbt.setSelected(true);
                rbt.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        equipeActionPerformed(evt);
                    }
                });

                grpBtnEquipe.add(rbt);
                pnlEquipe.add(rbt);
            }
        }
        revalidate();
        repaint();

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpBtnTipoListagem = new javax.swing.ButtonGroup();
        grpBtnEquipe = new javax.swing.ButtonGroup();
        mnuPopupGrupos = new javax.swing.JPopupMenu();
        mnuPopupGruposMarcarTodos = new javax.swing.JMenuItem();
        mnuPopupGruposDesmarcarTodos = new javax.swing.JMenuItem();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlGrupos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlEquipe = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        pnlSelecao = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        rbtUltima = new javax.swing.JRadioButton();
        rbtTodos = new javax.swing.JRadioButton();
        jPanel4 = new javax.swing.JPanel();
        dtcData = new com.toedter.calendar.JDateChooser();
        jScrollPane6 = new javax.swing.JScrollPane();
        pnlBotoes = new javax.swing.JPanel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnPlay = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lblImagem = new javax.swing.JLabel();

        mnuPopupGruposMarcarTodos.setText("Marcar Todos");
        mnuPopupGruposMarcarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuPopupGruposMarcarTodosActionPerformed(evt);
            }
        });
        mnuPopupGrupos.add(mnuPopupGruposMarcarTodos);

        mnuPopupGruposDesmarcarTodos.setText("Desmarcar Todos");
        mnuPopupGruposDesmarcarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuPopupGruposDesmarcarTodosActionPerformed(evt);
            }
        });
        mnuPopupGrupos.add(mnuPopupGruposDesmarcarTodos);

        setClosable(true);
        setTitle("Controle de Atividades");
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameClosing(evt);
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });
        getContentPane().setLayout(null);

        pnlGrupos.setBackground(new java.awt.Color(255, 255, 255));
        pnlGrupos.setAutoscrolls(true);
        pnlGrupos.setComponentPopupMenu(mnuPopupGrupos);
        pnlGrupos.setLayout(new javax.swing.BoxLayout(pnlGrupos, javax.swing.BoxLayout.Y_AXIS));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Grupos");
        pnlGrupos.add(jLabel1);

        jScrollPane1.setViewportView(pnlGrupos);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 0, 350, 90);

        pnlEquipe.setBackground(new java.awt.Color(255, 255, 255));
        pnlEquipe.setLayout(new javax.swing.BoxLayout(pnlEquipe, javax.swing.BoxLayout.Y_AXIS));

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel2.setText("Equipe");
        pnlEquipe.add(jLabel2);

        jScrollPane2.setViewportView(pnlEquipe);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(350, 0, 350, 90);

        pnlSelecao.setBackground(new java.awt.Color(255, 255, 255));
        pnlSelecao.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Listar Atividade", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel3.setLayout(null);

        rbtUltima.setBackground(new java.awt.Color(255, 255, 255));
        grpBtnTipoListagem.add(rbtUltima);
        rbtUltima.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtUltima.setSelected(true);
        rbtUltima.setText("Atual");
        rbtUltima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtUltimaActionPerformed(evt);
            }
        });
        jPanel3.add(rbtUltima);
        rbtUltima.setBounds(10, 20, 100, 23);

        rbtTodos.setBackground(new java.awt.Color(255, 255, 255));
        grpBtnTipoListagem.add(rbtTodos);
        rbtTodos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rbtTodos.setText("Todas");
        rbtTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtTodosActionPerformed(evt);
            }
        });
        jPanel3.add(rbtTodos);
        rbtTodos.setBounds(10, 40, 90, 23);

        pnlSelecao.add(jPanel3);
        jPanel3.setBounds(10, 10, 120, 70);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Início", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 0, 10))); // NOI18N
        jPanel4.setLayout(null);

        dtcData.setEnabled(false);
        dtcData.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        dtcData.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dtcDataPropertyChange(evt);
            }
        });
        jPanel4.add(dtcData);
        dtcData.setBounds(10, 25, 150, 20);

        pnlSelecao.add(jPanel4);
        jPanel4.setBounds(140, 10, 170, 70);

        jScrollPane5.setViewportView(pnlSelecao);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(700, 0, 320, 90);

        pnlBotoes.setBackground(new java.awt.Color(255, 255, 255));
        pnlBotoes.setLayout(null);

        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first.png"))); // NOI18N
        btnPrimeiro.setAlignmentY(0.0F);
        btnPrimeiro.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnPrimeiro.setContentAreaFilled(false);
        btnPrimeiro.setFocusPainted(false);
        btnPrimeiro.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnPrimeiro.setMaximumSize(new java.awt.Dimension(15, 15));
        btnPrimeiro.setMinimumSize(new java.awt.Dimension(15, 15));
        btnPrimeiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrimeiroActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnPrimeiro);
        btnPrimeiro.setBounds(5, 50, 25, 25);

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/previous.png"))); // NOI18N
        btnAnterior.setAlignmentY(0.0F);
        btnAnterior.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.setFocusPainted(false);
        btnAnterior.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnAnterior.setMaximumSize(new java.awt.Dimension(15, 15));
        btnAnterior.setMinimumSize(new java.awt.Dimension(15, 15));
        btnAnterior.setPreferredSize(new java.awt.Dimension(15, 15));
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnAnterior);
        btnAnterior.setBounds(33, 50, 25, 25);

        btnPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/play.png"))); // NOI18N
        btnPlay.setAlignmentY(0.0F);
        btnPlay.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnPlay.setContentAreaFilled(false);
        btnPlay.setFocusPainted(false);
        btnPlay.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnPlay.setMaximumSize(new java.awt.Dimension(15, 15));
        btnPlay.setMinimumSize(new java.awt.Dimension(15, 15));
        btnPlay.setPreferredSize(new java.awt.Dimension(15, 15));
        btnPlay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlayActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnPlay);
        btnPlay.setBounds(45, 10, 30, 30);

        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/next.png"))); // NOI18N
        btnProximo.setAlignmentY(0.0F);
        btnProximo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnProximo.setContentAreaFilled(false);
        btnProximo.setFocusPainted(false);
        btnProximo.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnProximo.setMaximumSize(new java.awt.Dimension(15, 15));
        btnProximo.setMinimumSize(new java.awt.Dimension(15, 15));
        btnProximo.setPreferredSize(new java.awt.Dimension(15, 15));
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnProximo);
        btnProximo.setBounds(61, 50, 25, 25);

        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/last.png"))); // NOI18N
        btnUltimo.setAlignmentY(0.0F);
        btnUltimo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnUltimo.setContentAreaFilled(false);
        btnUltimo.setFocusPainted(false);
        btnUltimo.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnUltimo.setMaximumSize(new java.awt.Dimension(100, 100));
        btnUltimo.setMinimumSize(new java.awt.Dimension(0, 0));
        btnUltimo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUltimoActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnUltimo);
        btnUltimo.setBounds(90, 50, 25, 25);

        jScrollPane6.setViewportView(pnlBotoes);

        getContentPane().add(jScrollPane6);
        jScrollPane6.setBounds(1020, 0, 120, 90);

        jPanel1.setLayout(new java.awt.BorderLayout());

        lblImagem.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N
        lblImagem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImagem.setText("SEM VIDEO");
        lblImagem.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(lblImagem, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 90, 1140, 530);

        setBounds(10, 10, 1156, 651);
    }// </editor-fold>//GEN-END:initComponents

    private void rbtTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtTodosActionPerformed
        dtcData.setEnabled(true);
        pnlBotoes.setEnabled(true);
        imagemSelecionada = 0;
    }//GEN-LAST:event_rbtTodosActionPerformed

    private void rbtUltimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtUltimaActionPerformed
        dtcData.setDate((new Data()).getDate());
        imagemSelecionada = 0;
        dtcData.setEnabled(false);
        pnlBotoes.setEnabled(false);
    }//GEN-LAST:event_rbtUltimaActionPerformed

    private void formInternalFrameClosing(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosing
        carregaImagens.shutdown();
    }//GEN-LAST:event_formInternalFrameClosing

    private void dtcDataPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dtcDataPropertyChange
    }//GEN-LAST:event_dtcDataPropertyChange

    private void exibirImagem() {
        ImageIcon icon = new ImageIcon(imagem.getImage().getScaledInstance(lblImagem.getWidth(), lblImagem.getHeight(), 100));
        lblImagem.setIcon(icon);
        repaint();
    }

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        imagemSelecionada = 0;
        startThread();
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        if (imagemSelecionada > 0) {
            imagemSelecionada--;
            startThread();
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        imagemSelecionada++;
        startThread();
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        imagemSelecionada = 99999999;
        startThread();
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void btnPlayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlayActionPerformed
        play = !play;
        carregaImagens.setPlay(play);
        if (play) {
            btnPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/pause.png"))); // NOI18N
        } else {
            btnPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/play.png"))); // NOI18N
        }
        travar(play);
        startThread();
    }//GEN-LAST:event_btnPlayActionPerformed

    private void mnuPopupGruposMarcarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuPopupGruposMarcarTodosActionPerformed
        for ( int i=0; i<pnlGrupos.getComponentCount(); i++ ) {
            if ( pnlGrupos.getComponent(i) instanceof JCheckBox ) {
               ((JCheckBox)pnlGrupos.getComponent(i)).setSelected(true);
            }
        }
        carregarEquipe();
    }//GEN-LAST:event_mnuPopupGruposMarcarTodosActionPerformed

    private void mnuPopupGruposDesmarcarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuPopupGruposDesmarcarTodosActionPerformed
        for ( int i=0; i<pnlGrupos.getComponentCount(); i++ ) {
            if ( pnlGrupos.getComponent(i) instanceof JCheckBox ) {
               ((JCheckBox)pnlGrupos.getComponent(i)).setSelected(false);
            }
        }
        carregarEquipe();
    }//GEN-LAST:event_mnuPopupGruposDesmarcarTodosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnPlay;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnUltimo;
    private com.toedter.calendar.JDateChooser dtcData;
    private javax.swing.ButtonGroup grpBtnEquipe;
    private javax.swing.ButtonGroup grpBtnTipoListagem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JLabel lblImagem;
    private javax.swing.JPopupMenu mnuPopupGrupos;
    private javax.swing.JMenuItem mnuPopupGruposDesmarcarTodos;
    private javax.swing.JMenuItem mnuPopupGruposMarcarTodos;
    private javax.swing.JPanel pnlBotoes;
    private javax.swing.JPanel pnlEquipe;
    private javax.swing.JPanel pnlGrupos;
    private javax.swing.JPanel pnlSelecao;
    private javax.swing.JRadioButton rbtTodos;
    private javax.swing.JRadioButton rbtUltima;
    // End of variables declaration//GEN-END:variables

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof ImageIcon) {
            lblImagem.setText("");
            imagem = (ImageIcon) arg;
            exibirImagem();
        }

        if (arg instanceof Integer) {
            if ((Integer) arg == -1) {
                lblImagem.setText("SEM VIDEO");
                lblImagem.setIcon(null);
            } else {
                if ((Integer) arg == -2) {
                    play = false;
                    if (play) {
                        btnPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/pause.png"))); // NOI18N
                    } else {
                        btnPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/play.png"))); // NOI18N
                    }
                    travar(play);
                } else {
                    imagemSelecionada = (Integer) arg;
                }
            }
        }


    }
}
