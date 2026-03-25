package br.com.alberflex.model.bo;

import br.com.alberflex.model.dto.AlbGrade;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Classe abstrata de gerenciamento das opções de grades de produtos, da entidade AlbGrade.
 * @author Israel Murat Corrêa
 * @since 02/03/2021
 */
public abstract class GestaoOpcoesGrade {
    
    protected boolean exibeGradesPadrao;
    protected int qtdItensSelecao;
    protected List<AlbGrade> opcoesGrade;
    protected int qtdItensSelecaoAnterior;
    
    public void resetarOpcoesGrade() {
        opcoesGrade = new LinkedList<>();
        qtdItensSelecao = 0;
    }
    
    public void armazenarOpcoesGrade(List<AlbGrade> opcoesGradeSelecao) {
        if (opcoesGrade.isEmpty() && qtdItensSelecao == 1)
            opcoesGrade.addAll(opcoesGradeSelecao);
        else if (qtdItensSelecao > 1)
            refinarGradesEmComum(opcoesGradeSelecao);
    }

    protected void refinarGradesEmComum(List<AlbGrade> gradesSelecao) {
        Iterator<AlbGrade> itGradesA = opcoesGrade.iterator();
        while (itGradesA.hasNext()) {
            AlbGrade gradeA = itGradesA.next();
            if (!isGradeEmComum(gradeA, gradesSelecao)) {
                itGradesA.remove();
            }
        }
    }
    
    private boolean isGradeEmComum(AlbGrade gradeArmazenada, List<AlbGrade> gradesSelecao) {
        if (gradesSelecao.stream().anyMatch(gradeS -> (gradeArmazenada.equals(gradeS)))) {
            return true;
        }
        return false;
    }

    public boolean isExibeGradesPadrao() {
        return exibeGradesPadrao;
    }

    public void setQtdItensSelecao(int qtdItensSelecao) {
        this.qtdItensSelecao = qtdItensSelecao;
    }

    public List<AlbGrade> getOpcoesGrade() {
        return opcoesGrade;
    }
    
}
