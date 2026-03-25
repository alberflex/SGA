package br.com.alberflex.controller;

import API.sysVariaveis;
import Screen.Vendas.SVEN003scrCadDescRevenda;
import br.com.alberflex.model.bo.DescontoRevendaBO;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.DescontoRevenda;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Usuario;
import br.com.alberflex.util.Data;
import br.com.alberflex.util.TipoJOptionPane;
import java.math.BigDecimal;
import java.util.Observable;
import java.util.Observer;

/**
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 * Controlador da classe ...model.dto.DescontoRevenda
 */
public class DescontoRevendaController implements Observer {

    private final SVEN003scrCadDescRevenda view;
    private final DescontoRevendaBO boDescRev;

    public DescontoRevendaController(SVEN003scrCadDescRevenda view) {
        this.view = view;
        boDescRev = new DescontoRevendaBO(this);
    }
    
    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof String) {
            boDescRev.setContinuarProcesso(view.confirmarOperacao((String)arg));
        }
        if (arg instanceof Exception) {
            view.informarErro(((Exception)arg).getMessage());
        }
        if (arg instanceof TipoJOptionPane) {
            view.exibirMensagem((TipoJOptionPane)arg);
        }
    }
    
    public void salvarDesconto(String codCliente, String desconto) throws Exception {
        boDescRev.salvar(criarEntidade(codCliente, desconto));
    }
    
    public DescontoRevenda consultar(String codCliente) throws Exception {
        if (codCliente == null || codCliente.trim().isEmpty()) {
            throw new Exception("Cliente deve ser preenchido!");
        } 
        return boDescRev.consultarPorCliente(new Cliente(codCliente));
    }
    
    private DescontoRevenda criarEntidade(String codCliente, String desconto) throws Exception {
        String erros = "";
        BigDecimal percDesc = null;
        Cliente cliente = null;
        // Validações
        if (codCliente.trim().length() != 15) {
            erros += "Código do Cliente Inválido!\n";
        } else {
            cliente = new Cliente(codCliente);
            if (!boDescRev.validarCliente(cliente)) {
                erros += "Cliente não está cadastrado ou não está ativo!\n";
            }
        }
        if (desconto.trim().length() == 0) {
            erros += "Percentual de Desconto Inválido!\n";
        } else {
            try {
                percDesc = new BigDecimal(desconto.replace(",", ".").trim());
                if (percDesc.intValue() < 0) {
                    erros += "Percentual de Desconto Inválido!\n";
                }
            } catch ( Exception exp ) {
                erros += "Percentual de Desconto Inválido!\n";
            }    
        }
        if (erros.trim().isEmpty()) {
            try {
                // retorna entidade criada
                return new DescontoRevenda(new Empresa(sysVariaveis.getCodEmpresa()), 
                        cliente, 
                        percDesc, DescontoRevenda.TiposVersao.ATUAL.getAbrev(), 
                        Data.getDataHoraBanco(), 
                        new Usuario(sysVariaveis.getUser()));
            } catch (Exception e) {
                // retorna erro
                throw new Exception("Erro ao instanciar DescontoRevenda!");
            }
        } else {
            // retorna erros da validação.
            throw new Exception(erros);
        }
    }
    
}
