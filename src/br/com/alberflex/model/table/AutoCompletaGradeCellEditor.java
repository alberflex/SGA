package br.com.alberflex.model.table;

import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.enumeracao.Grades;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.List;
import javax.swing.AbstractCellEditor;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.TableCellEditor;

/**
 * @author Israel Murat Corrêa
 * @since  15/10/2020
 * Retorna JTextField no JTable, autocompletado com a opção de grade.
 */
public class AutoCompletaGradeCellEditor extends AbstractCellEditor implements TableCellEditor {

    protected JTextField jTextField;
    protected final Grades grade;

    /**
     * Define a coluna como JTextField e insere o recurso de autocompletar de acordo com as regras definidas.
     * @param grade - do tipo Enum -> Grades, que referencia à qual grade à coluna pertence.
     */
    public AutoCompletaGradeCellEditor(Grades grade) {
        this.grade = grade;
    }
    
    @Override
    public Object getCellEditorValue() {
        return jTextField.getText();
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {

        OrcamentoItemTM modelTable = (OrcamentoItemTM)table.getModel();
        int numSequencia = (int)table.getValueAt(row, modelTable.getColumnIndex(OrcamentoItemTM.Colunas.NUM_SEQUENCIA));
        ItemProduto itemProd = modelTable.getItemPorSequencia(numSequencia).getItem();
        jTextField = new JTextField();
        jTextField.setSize(table.getColumn(table.getColumnName(column)).getWidth(), 14);
        jTextField.setFont(new Font("Verdana", Font.PLAIN, 10));
        if (value != null) {
            jTextField.setText(value.toString());
        }
        
        // Adiciona listener no jTextField
        jTextField.addKeyListener(new java.awt.event.KeyListener() {
            
            @Override
            public void keyTyped(KeyEvent e) {
            }
            
            @Override
            public void keyPressed(KeyEvent e) {
            }
            
            @Override
            public void keyReleased(KeyEvent e) {
                
                if (e.getKeyCode() != KeyEvent.VK_BACK_SPACE && e.getKeyCode() != KeyEvent.VK_DELETE 
                        && e.getKeyCode() != KeyEvent.VK_ENTER && e.getKeyCode() != KeyEvent.VK_TAB) {
                    
                    List<String> subList = new LinkedList<>();
                    jTextField.setText(jTextField.getText().toUpperCase());
                    String digitado = jTextField.getText();
                    
                    // Busca as opções da grade e adiciona ao list.
                    List<AlbGrade> grades = null;
                    if (grade != null) switch (grade) {
                        case GRADE_1:
                            if (itemProd.getOpcoesGrade1() != null) {
                                grades = itemProd.getOpcoesGrade1();
                            }
                            break;
                        case GRADE_2:
                            if (itemProd.getOpcoesGrade2() != null) {
                                grades = itemProd.getOpcoesGrade2();
                            }
                            break;
                        case GRADE_3:
                            if (itemProd.getOpcoesGrade3() != null) {
                                grades = itemProd.getOpcoesGrade3();
                            }
                            break;
                        case GRADE_4:
                            if (itemProd.getOpcoesGrade4() != null) {
                                grades = itemProd.getOpcoesGrade4();
                            }
                            break;
                        case GRADE_5:
                            if (itemProd.getOpcoesGrade5() != null) {
                                grades = itemProd.getOpcoesGrade5();
                            }
                            break;
                        default:
                            break;
                    }
                    
                    if (grades != null) {
                        // Verifica se a grade digitada ou parte do nome dela é válida.
                        // Caso seja é adicionada ao subList.
                        for (AlbGrade g : grades) {
                            String compara = (g.getCodGrade().length() <= digitado.length() 
                                    ? g.getCodGrade() 
                                    : g.getCodGrade().substring(0, digitado.length()));
                            if (digitado.equals(compara)) {
                                subList.add(g.getCodGrade());
                            }
                        }
                        if (subList.size() > 0) {
                            // Adiciona no jTextField uma sugestão para a grade digitada.
                            String sugestao = subList.get(0).substring(digitado.length());
                            jTextField.setText(digitado + sugestao);
                            jTextField.setSelectionStart(digitado.length());
                        }
                    }
                    
                }
                
            }
            
        });
                
        return jTextField;
        
    }
    
}