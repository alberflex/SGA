package Screen.Vendas;

import br.com.alberflex.model.bo.GestaoOpcoesGrade1;
import br.com.alberflex.model.bo.GestaoOpcoesGrade2;
import br.com.alberflex.model.bo.GestaoOpcoesGrade3;
import br.com.alberflex.model.bo.GestaoOpcoesGrade4;
import br.com.alberflex.model.bo.GestaoOpcoesGrade5;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.enumeracao.Grades;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;

/**
 * Panel com as opções de grades do item.
 * @author Israel Murat Corrêa
 * @since 25/02/2021
 */
public class SVEN034scr03PanelOpcoesGrades extends JPanel {
    
    private JScrollPane jScrollPane; 
    private JPanel jPanelOpcoesGrades;
    private final SVEN034scrImportacaoItensOrcamentoFV telaPai;
    private final GestaoOpcoesGrade1 gestaoOpcoesGrade1 = new GestaoOpcoesGrade1();
    private final GestaoOpcoesGrade2 gestaoOpcoesGrade2 = new GestaoOpcoesGrade2();
    private final GestaoOpcoesGrade3 gestaoOpcoesGrade3 = new GestaoOpcoesGrade3();
    private final GestaoOpcoesGrade4 gestaoOpcoesGrade4 = new GestaoOpcoesGrade4();
    private final GestaoOpcoesGrade5 gestaoOpcoesGrade5 = new GestaoOpcoesGrade5();

    public SVEN034scr03PanelOpcoesGrades(SVEN034scrImportacaoItensOrcamentoFV telaPai) {
        initComponents();
        this.telaPai = telaPai;
        resetarJPanel();
    }
    
    private void initComponents() {
        setBounds(0, 0, 160, 520);
        setLayout(null);
        setBorder(new EtchedBorder());
        setBackground(new Color(208, 224, 246));
        jPanelOpcoesGrades = new JPanel();
        jScrollPane = new JScrollPane(jPanelOpcoesGrades);
        jScrollPane.setBounds(0, 0, 159, 519);
        jScrollPane.getVerticalScrollBar().setUnitIncrement(20);
        add(jScrollPane);
        jPanelOpcoesGrades.setPreferredSize(new Dimension(150, 0));
        jPanelOpcoesGrades.setLayout(new FlowLayout(FlowLayout.LEFT, 2, 2));
        jPanelOpcoesGrades.setBackground(new Color(208, 224, 246));
    }
    
    public void criarBotoesOpcoesGrade1(List<AlbGrade> opcoesGrade) {
        gestaoOpcoesGrade1.armazenarOpcoesGrade(opcoesGrade);
        criarBotoes(gestaoOpcoesGrade1.getOpcoesGrade(), Grades.GRADE_1);
    }
    
    public void criarBotoesOpcoesGrade2(List<AlbGrade> opcoesGrade) {
        gestaoOpcoesGrade2.armazenarOpcoesGrade(opcoesGrade);
        criarBotoes(gestaoOpcoesGrade2.getOpcoesGrade(), Grades.GRADE_2);
    }
    
    public void criarBotoesOpcoesGrade3(List<AlbGrade> opcoesGrade) {
        gestaoOpcoesGrade3.armazenarOpcoesGrade(opcoesGrade);
        criarBotoes(gestaoOpcoesGrade3.getOpcoesGrade(), Grades.GRADE_3);
    }
    
    public void criarBotoesOpcoesGrade4(List<AlbGrade> opcoesGrade) {
        gestaoOpcoesGrade4.armazenarOpcoesGrade(opcoesGrade);
        criarBotoes(gestaoOpcoesGrade4.getOpcoesGrade(), Grades.GRADE_4);
    }
    
    public void criarBotoesOpcoesGrade5(List<AlbGrade> opcoesGrade) {
        gestaoOpcoesGrade5.armazenarOpcoesGrade(opcoesGrade);
        criarBotoes(gestaoOpcoesGrade5.getOpcoesGrade(), Grades.GRADE_5);
    }
    
    private void criarBotoes(List<AlbGrade> opcoesGrade, Grades grade) {
        definirTituloOpcaoGrade(grade);
        for (AlbGrade albGrade : opcoesGrade) {
            JButton jButtonOpcaoGrade = new JButton(albGrade.getCodGrade());
            // Regra de nome -> separados por "_": nome_numero-grade
            jButtonOpcaoGrade.setName("jButtonGrade_" + grade.getNumGrade());
            jButtonOpcaoGrade.setFont(new Font("Verdana", Font.PLAIN, 9));
            jButtonOpcaoGrade.setForeground(Color.BLACK);
            jButtonOpcaoGrade.setToolTipText(albGrade.getCodGrade() + " - " + albGrade.getDes_tip_grade());
            jButtonOpcaoGrade.setPreferredSize(new Dimension(jButtonOpcaoGrade.getPreferredSize().width, 16));
            jButtonOpcaoGrade.addActionListener((ActionEvent evt) -> jButtonOpcaoGradeActionPerformed(evt));
            jPanelOpcoesGrades.setPreferredSize(new Dimension(
                    jPanelOpcoesGrades.getPreferredSize().width, jPanelOpcoesGrades.getPreferredSize().height + 16)
            );
            jPanelOpcoesGrades.add(jButtonOpcaoGrade);
        }
    }
    
    private void definirTituloOpcaoGrade(Grades grade) {
        JLabel jLabelTitulo = new JLabel("Opções grade " + grade.getNumGrade());
        jLabelTitulo.setFont(new Font("Verdana", Font.BOLD, 10));
        jLabelTitulo.setPreferredSize(new Dimension(jPanelOpcoesGrades.getPreferredSize().width, 12));
        jLabelTitulo.setForeground(Color.BLACK);
        jPanelOpcoesGrades.setPreferredSize(new Dimension(
                jPanelOpcoesGrades.getPreferredSize().width, jPanelOpcoesGrades.getPreferredSize().height + 12)
        );
        jPanelOpcoesGrades.add(jLabelTitulo);
    }
    
    public final void resetarJPanel() {
        limparJPanelOpcoesGrades();
        gestaoOpcoesGrade1.resetarOpcoesGrade();
        gestaoOpcoesGrade2.resetarOpcoesGrade();
        gestaoOpcoesGrade3.resetarOpcoesGrade();
        gestaoOpcoesGrade4.resetarOpcoesGrade();
        gestaoOpcoesGrade5.resetarOpcoesGrade();
    }
    
    public void updateJPanelOpcoesGrades() {
        jPanelOpcoesGrades.repaint();
        jPanelOpcoesGrades.updateUI();
        jPanelOpcoesGrades.revalidate();
    }
    
    public void limparJPanelOpcoesGrades() {
        jPanelOpcoesGrades.removeAll();
        jPanelOpcoesGrades.setPreferredSize(new Dimension(150, 0));
        updateJPanelOpcoesGrades();
    }
    
    private void jButtonOpcaoGradeActionPerformed(ActionEvent evt) {
        String grade = ((JButton)evt.getSource()).getText();
        int numGrade = Integer.parseInt(((JButton)evt.getSource()).getName().split("_")[1]);
        telaPai.atualizarGrade(grade, numGrade);
    }

    public void setQtdItensSelecao(int qtdItensSelecao) {
        gestaoOpcoesGrade1.setQtdItensSelecao(qtdItensSelecao);
        gestaoOpcoesGrade2.setQtdItensSelecao(qtdItensSelecao);
        gestaoOpcoesGrade3.setQtdItensSelecao(qtdItensSelecao);
        gestaoOpcoesGrade4.setQtdItensSelecao(qtdItensSelecao);
        gestaoOpcoesGrade5.setQtdItensSelecao(qtdItensSelecao);
    }
    
}
