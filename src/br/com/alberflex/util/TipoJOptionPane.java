package br.com.alberflex.util;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 * Define o tipo de JOptionPane, para ser usado nas aplicações
 * @author Israel Murat Corrêa
 * @since  29/10/2020
 */
public class TipoJOptionPane extends JOptionPane {
    
    private final String msg;
    private final int type;
    private String titleErrorMessage;
    private String titleInformationMessage;
    private String titleWarningMessage;
    private String titleQuestionMessage;
    private String titlePlainMessage;

    /**
     * Define a mensagem e o tipo
     * @param msg
     * @param type -> Utilizar como base as constantes de tipo da classe JOptionPane
     */
    public TipoJOptionPane(String msg, int type) {
        this.msg = msg;
        this.type = type;
        // Define os títulos padrão
        titleErrorMessage = "Erro!";
        titleInformationMessage = "Informação!";
        titleWarningMessage = "Alerta!";
        titleQuestionMessage = "Confirma?";
        titlePlainMessage = "";
    }
    
    public void showMessageDialog(Component parentComponent) {
        switch (type) {
            case JOptionPane.ERROR_MESSAGE:
                showMessageDialog(parentComponent, msg, titleErrorMessage, JOptionPane.ERROR_MESSAGE);
                break;
            case JOptionPane.INFORMATION_MESSAGE:
                showMessageDialog(parentComponent, msg, titleInformationMessage, JOptionPane.INFORMATION_MESSAGE);
                break;
            case JOptionPane.WARNING_MESSAGE:
                showMessageDialog(parentComponent, msg, titleWarningMessage, JOptionPane.WARNING_MESSAGE);
                break; 
            case JOptionPane.QUESTION_MESSAGE:
                showMessageDialog(parentComponent, msg, titleQuestionMessage, JOptionPane.QUESTION_MESSAGE);
                break; 
            case JOptionPane.PLAIN_MESSAGE:
                showMessageDialog(parentComponent, msg, titlePlainMessage, JOptionPane.PLAIN_MESSAGE);
                break;
            default:
                break;
        }
    }

    public void setTitleErrorMessage(String titleErrorMessage) {
        this.titleErrorMessage = titleErrorMessage;
    }

    public void setTitleInformationMessage(String titleInformationMessage) {
        this.titleInformationMessage = titleInformationMessage;
    }

    public void setTitleWarningMessage(String titleWarningMessage) {
        this.titleWarningMessage = titleWarningMessage;
    }

    public void setTitleQuestionMessage(String titleQuestionMessage) {
        this.titleQuestionMessage = titleQuestionMessage;
    }

    public void setTitlePlainMessage(String titlePlainMessage) {
        this.titlePlainMessage = titlePlainMessage;
    }
    
}