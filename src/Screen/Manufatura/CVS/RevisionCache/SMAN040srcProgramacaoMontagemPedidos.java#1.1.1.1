/*
 * scrPedidoEntrega.java
 *
 * Created on 17 de Agosto de 2006, 09:55
 */
package Screen.Manufatura;

import Screen.Vendas.*;
import API.APICellEditor;
import API.APICellRender;
import API.sysVariaveis;
import Tabelas.tblPedidoEntrega;
import Tabelas.tblPedidoLock;
import Tabelas.tblPedidosItens;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import API.APITableCellRenderer;
import API.APITableModel;
import Tabelas.Pedido;
import Tabelas.tblParametros;
import br.com.alberflex.model.dao.AlbAuditDataProdDAO;
import br.com.alberflex.model.dao.AlbAuditDataVendaDAO;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dao.ProgramacaoMontagemPedidosDAO;
import br.com.alberflex.model.dto.AlbAuditDataProd;
import br.com.alberflex.model.dto.AlbAuditDataVenda;
import java.awt.Color;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import util.Data;

/**
 *
 * @author fveloso
 */
public class SMAN040srcProgramacaoMontagemPedidos extends javax.swing.JInternalFrame {

    List vcampos = new ArrayList();
    APITableModel tblModel = new APITableModel();
    tblPedidoEntrega tblEntrega = new tblPedidoEntrega();
    tblPedidoLock tblPedLock = new tblPedidoLock();
    NumberFormat duasCasasDecimais = NumberFormat.getInstance();
    // Variáveis de totalização
    BigDecimal valPedidoTotal = new BigDecimal(0);
    BigDecimal valPedidoSaldo = new BigDecimal(0);
    int numPedidoTotal = 0;
    int qtdEstofadosTotal = 0;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    ProgramacaoMontagemPedidosDAO dao = new ProgramacaoMontagemPedidosDAO();

    public SMAN040srcProgramacaoMontagemPedidos() {
        tblModel.setColunas(new String[]{"Num.Pedido", "Cliente", "Data Prod.", "Prazo Frete","Prazo Cliente", " "});
        initComponents();
        tblPedidos.setDefaultEditor(Object.class, new APICellEditor());
        tblPedidos.setDefaultRenderer(Object.class, new APICellRender());
        tblPedidos.getTableHeader().setBackground(new Color(255, 255, 204)); //208,224,246
        tblPedidos.setBackground(Color.white);
        txtNovaData.setEnabled(sysVariaveis.getUserGrant("SMAN040", "A"));
        btnConfirmar.setEnabled(sysVariaveis.getUserGrant("SMAN040", "A"));
        duasCasasDecimais.setMinimumFractionDigits(2);
        duasCasasDecimais.setMaximumFractionDigits(2);
        atualiza();
    }

    private void adicionar(int num_pedido, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {

        BigDecimal decValPedido = new BigDecimal(0);
        BigDecimal decValSaldo = new BigDecimal(0);

        if (!vcampos.contains(num_pedido)) {
            List<br.com.alberflex.model.dto.Pedido> lstPed = dao.getPedido(String.valueOf(num_pedido));
            // tblEntrega.Clear();
            // tblEntrega.setDistinct(true);



            for (int i = 0; i < lstPed.size(); i++) {
                br.com.alberflex.model.dto.Pedido p = lstPed.get(i);
                vcampos.add(p.getNumPedido().trim());

                // Soma total de estofados
                Pedido pedido = new Pedido(Integer.valueOf(p.getNumPedido().trim()), codEmpresa);
                qtdEstofadosTotal = qtdEstofadosTotal + pedido.getQtdEstofados();

                // Soma valor do pedido ao valor total e formata casas decimais
                numPedidoTotal++;

                // Recupera valor do pedido do Catálogo
                try {
                    br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                    br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();

                    ped.setCodEmpresa(codEmpresa);
                    ped.setNumPedido(p.getNumPedido());

                    decValSaldo = pedDAO.getValorSaldo(ped);
                    valPedidoSaldo = valPedidoSaldo.add(decValSaldo);

                    decValPedido = pedDAO.getValor(ped);
                    valPedidoTotal = valPedidoTotal.add(decValPedido);
                    String valPedido = " - R$" + duasCasasDecimais.format(decValPedido);
                    vcampos.add(p.getCliente().getNomeCliente() + valPedido);
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

                if (p.getDatPedido() == null) {
                    vcampos.add(" ");
                } else {
                    vcampos.add((new Data()).getData(new Date(Integer.valueOf(p.getDatPedido().split("/")[2]) - 1900, Integer.valueOf(p.getDatPedido().split("/")[1]) - 1, Integer.valueOf(p.getDatPedido().split("/")[0])).getTime(), "dd/MM/yyyy"));

Date dataCliete;
//EXISTE SOLICITAÇAO DE ALTERAÇAO DE DATA DE ENTREGA?
if (dao.existeDataClientePendenteN(Integer.parseInt(p.getNumPedido().trim()))){     
            Data DataCliente = new Data();  
            //PEGA DA DATA DA SOLICITAÇAO PENDENTE "N"
            DataCliente.setData(dao.getDataClientePendente(Integer.parseInt(p.getNumPedido().trim())));
            //DESEJA APROVAR A NOVA DATA DE ENTREGA?
            if (JOptionPane.showConfirmDialog(null, "A data de entrega no cliente "+DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy")+". É inferior ao padrão do sistema. Confirma a alteração?", "Atenção!!!", JOptionPane.YES_NO_OPTION) == 0){    
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "alb_previsao_sven15"   
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"A");
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "PED_ITEM"
                dao.alteraDataPedItem(Integer.parseInt(p.getNumPedido().trim()), DataCliente.getDate());
                //PEGAR DATA APROVADA COM STATUS "A"
                dataCliete = DataCliente.getDate();                      
            }else{
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "R" NA TABELA "alb_previsao_sven15" 
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"R");
                //PEGAR DATA DA TABELA PED_ITEM
                dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
            }      
} else{
        //PEGAR DATA DA TABELA PED_ITEM
        dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
}                               
Data DataFrete = new Data();  
DataFrete.setData(dao.getDataPrazoFrete(dataCliete, Integer.parseInt(p.getNumPedido().trim()), "-"));
vcampos.add(DataFrete.getData(DataFrete.getLong(), "dd/MM/yyyy"));
Data DataCliente = new Data();  
DataCliente.setData(dataCliete);
vcampos.add(DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy"));
                }
                vcampos.add(" ");
                //tblEntrega.Proximo();
            }
        }
        atualiza();
    }

    private void adicionar(int de_pedido, int ate_pedido, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        BigDecimal decValPedido = new BigDecimal(0);
        BigDecimal decValSaldo = new BigDecimal(0);

        // tblEntrega.Clear();
        // tblEntrega.setDistinct(true);
        List<br.com.alberflex.model.dto.Pedido> lstPed = dao.getPedidoIntervalo(String.valueOf(de_pedido), String.valueOf(ate_pedido), cbxOrdem.getSelectedItem().toString().equals("dat_entrega") ? "PRZ_ENTREGA" : cbxOrdem.getSelectedItem().toString());

        for (int i = 0; i < lstPed.size(); i++) {
            br.com.alberflex.model.dto.Pedido p = lstPed.get(i);
            if (!vcampos.contains((new Integer(p.getNumPedido())).toString().trim())) {

                vcampos.add(p.getNumPedido());

                // Soma total de estofados
                Pedido pedido = new Pedido(Integer.valueOf(p.getNumPedido()), codEmpresa);
                qtdEstofadosTotal = qtdEstofadosTotal + pedido.getQtdEstofados();

                // Soma valor do pedido ao valor total e formata casas decimais
                numPedidoTotal++;

                // Recupera valor do pedido do Catálogo
                try {
                    br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                    br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();

                    ped.setCodEmpresa(codEmpresa);
                    ped.setNumPedido(p.getNumPedido());

                    valPedidoTotal = valPedidoTotal.add(pedDAO.getValor(ped));
                    valPedidoSaldo = valPedidoSaldo.add(pedDAO.getValorSaldo(ped));
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

                // Recupera valor do pedido do Catálogo
                try {
                    br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                    br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();

                    ped.setCodEmpresa(codEmpresa);
                    ped.setNumPedido(p.getNumPedido());

                    decValSaldo = pedDAO.getValorSaldo(ped);
                    valPedidoSaldo = valPedidoSaldo.add(decValSaldo);

                    decValPedido = pedDAO.getValor(ped);
                    valPedidoTotal = valPedidoTotal.add(decValPedido);
                    String valPedido = " - R$" + duasCasasDecimais.format(decValPedido);
                    vcampos.add(p.getCliente().getNomeCliente() + valPedido +" DATA DE CLIENTE A SER APROVADO");
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

                if (p.getDatPedido() == null) {
                    vcampos.add(" ");
                } else {
                    vcampos.add((new Data()).getData(new Date(Integer.valueOf(p.getDatPedido().split("/")[2]) - 1900, Integer.valueOf(p.getDatPedido().split("/")[1]) - 1, Integer.valueOf(p.getDatPedido().split("/")[0])).getTime(), "dd/MM/yyyy"));
Date dataCliete;
//EXISTE SOLICITAÇAO DE ALTERAÇAO DE DATA DE ENTREGA?
if (dao.existeDataClientePendenteN(Integer.parseInt(p.getNumPedido().trim()))){     
            Data DataCliente = new Data();  
            //PEGA DA DATA DA SOLICITAÇAO PENDENTE "N"
            DataCliente.setData(dao.getDataClientePendente(Integer.parseInt(p.getNumPedido().trim())));
            //DESEJA APROVAR A NOVA DATA DE ENTREGA?
            if (JOptionPane.showConfirmDialog(null, "A data de entrega no cliente "+DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy")+". É inferior ao padrão do sistema. Confirma a alteração?", "Atenção!!!", JOptionPane.YES_NO_OPTION) == 0){    
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "alb_previsao_sven15"   
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"A");
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "PED_ITEM"
                dao.alteraDataPedItem(Integer.parseInt(p.getNumPedido().trim()), DataCliente.getDate());
                //PEGAR DATA APROVADA COM STATUS "A"
                dataCliete = DataCliente.getDate();                      
            }else{
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "R" NA TABELA "alb_previsao_sven15" 
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"R");
                //PEGAR DATA DA TABELA PED_ITEM
                dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
            }      
} else{
        //PEGAR DATA DA TABELA PED_ITEM
        dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
}                           
Data DataFrete = new Data();  
DataFrete.setData(dao.getDataPrazoFrete(dataCliete, Integer.parseInt(p.getNumPedido().trim()), "-"));
vcampos.add(DataFrete.getData(DataFrete.getLong(), "dd/MM/yyyy"));
Data DataCliente = new Data();  
DataCliente.setData(dataCliete);
vcampos.add(DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy"));
                }
                vcampos.add(" ");
            }
        }
        atualiza();
    }

    private void adicionarEmissaoPedido(String de_data, String ate_data, String codEmpresa) throws ClassNotFoundException, IOException {

        BigDecimal decValPedido = new BigDecimal(0);
        BigDecimal decValSaldo = new BigDecimal(0);

        // tblEntrega.Clear();
        // tblEntrega.setDistinct(true);
        List<br.com.alberflex.model.dto.Pedido> lstPed = dao.getPedidoIntervaloDataEmissao(String.valueOf(de_data), String.valueOf(ate_data), cbxOrdem.getSelectedItem().toString().equals("dat_entrega") ? "PRZ_ENTREGA" : cbxOrdem.getSelectedItem().toString());

        for (int i = 0; i < lstPed.size(); i++) {
            br.com.alberflex.model.dto.Pedido p = lstPed.get(i);
            if (!vcampos.contains(p.getNumPedido().trim())) {
                vcampos.add(p.getNumPedido());

                // Soma total de estofados
                Pedido pedido = new Pedido(Integer.valueOf(p.getNumPedido()), codEmpresa);
                qtdEstofadosTotal = qtdEstofadosTotal + pedido.getQtdEstofados();

                // Soma valor do pedido ao valor total e formata casas decimais
                numPedidoTotal++;

                // Recupera valor do pedido do Catálogo
                try {
                    br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                    br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();

                    ped.setCodEmpresa(codEmpresa);
                    ped.setNumPedido(p.getNumPedido());

                    decValSaldo = pedDAO.getValorSaldo(ped);
                    valPedidoSaldo = valPedidoSaldo.add(decValSaldo);

                    decValPedido = pedDAO.getValor(ped);
                    valPedidoTotal = valPedidoTotal.add(decValPedido);
                    String valPedido = " - R$" + duasCasasDecimais.format(decValPedido);
                    vcampos.add(p.getCliente().getNomeCliente() + valPedido);
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

                if (p.getDatPedido() == null) {
                    vcampos.add(" ");
                } else {
                    vcampos.add((new Data()).getData(new Date(Integer.valueOf(p.getDatPedido().split("/")[2]) - 1900, Integer.valueOf(p.getDatPedido().split("/")[1]) - 1, Integer.valueOf(p.getDatPedido().split("/")[0])).getTime(), "dd/MM/yyyy"));
                }
                vcampos.add(" ");
            }
        }
        atualiza();
    }

    private void adicionar(String de_data, String ate_data, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {

        BigDecimal decValPedido = new BigDecimal(0);
        BigDecimal decValSaldo = new BigDecimal(0);

        // tblEntrega.Clear();
        // tblEntrega.setDistinct(true);
        List<br.com.alberflex.model.dto.Pedido> lstPed = dao.getPedidoIntervaloData(String.valueOf(de_data), String.valueOf(ate_data), cbxOrdem.getSelectedItem().toString().equals("dat_entrega") ? "PRZ_ENTREGA" : cbxOrdem.getSelectedItem().toString());

        for (int i = 0; i < lstPed.size(); i++) {
            br.com.alberflex.model.dto.Pedido p = lstPed.get(i);
            if (!vcampos.contains(p.getNumPedido())) {
                vcampos.add(p.getNumPedido());

                // Soma total de estofados
                Pedido pedido = new Pedido(Integer.valueOf(p.getNumPedido()), codEmpresa);
                qtdEstofadosTotal = qtdEstofadosTotal + pedido.getQtdEstofados();

                // Soma valor do pedido ao valor total e formata casas decimais
                numPedidoTotal++;

                // Recupera valor do pedido do Catálogo
                try {
                    br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                    br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();
                    ped.setNumPedido(p.getNumPedido());
                    decValSaldo = pedDAO.getValorSaldo(ped);
                    valPedidoSaldo = valPedidoSaldo.add(decValSaldo);

                    decValPedido = pedDAO.getValor(ped);
                    valPedidoTotal = valPedidoTotal.add(decValPedido);
                    String valPedido = " - R$" + duasCasasDecimais.format(decValPedido);
                    vcampos.add(p.getCliente().getNomeCliente() + valPedido);
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

                if (p.getDatPedido() == null) {
                    vcampos.add(" ");
                } else {
                    vcampos.add((new Data()).getData(new Date(Integer.valueOf(p.getDatPedido().split("/")[2]) - 1900, Integer.valueOf(p.getDatPedido().split("/")[1]) - 1, Integer.valueOf(p.getDatPedido().split("/")[0])).getTime(), "dd/MM/yyyy"));
Date dataCliete;
//EXISTE SOLICITAÇAO DE ALTERAÇAO DE DATA DE ENTREGA?
if (dao.existeDataClientePendenteN(Integer.parseInt(p.getNumPedido().trim()))){     
            Data DataCliente = new Data();  
            //PEGA DA DATA DA SOLICITAÇAO PENDENTE "N"
            DataCliente.setData(dao.getDataClientePendente(Integer.parseInt(p.getNumPedido().trim())));
            //DESEJA APROVAR A NOVA DATA DE ENTREGA?
            if (JOptionPane.showConfirmDialog(null, "A data de entrega no cliente "+DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy")+". É inferior ao padrão do sistema. Confirma a alteração?", "Atenção!!!", JOptionPane.YES_NO_OPTION) == 0){    
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "alb_previsao_sven15"   
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"A");
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "A" NA TABELA "PED_ITEM"
                dao.alteraDataPedItem(Integer.parseInt(p.getNumPedido().trim()), DataCliente.getDate());
                //PEGAR DATA APROVADA COM STATUS "A"
                dataCliete = DataCliente.getDate();                      
            }else{
                //UPDATE NA APROVAÇAO DA NOVA DATA PARA "R" NA TABELA "alb_previsao_sven15" 
                dao.aparovaOuReprevaDataCliente(Integer.parseInt(p.getNumPedido().trim()),"R");
                //PEGAR DATA DA TABELA PED_ITEM
                dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
            }      
} else{
        //PEGAR DATA DA TABELA PED_ITEM
        dataCliete = dao.getDataClientePedItem(Integer.parseInt(p.getNumPedido().trim()));
}                             
Data DataFrete = new Data();  
DataFrete.setData(dao.getDataPrazoFrete(dataCliete, Integer.parseInt(p.getNumPedido().trim()), "-"));
vcampos.add(DataFrete.getData(DataFrete.getLong(), "dd/MM/yyyy"));
Data DataCliente = new Data();  
DataCliente.setData(dataCliete);
vcampos.add(DataCliente.getData(DataCliente.getLong(), "dd/MM/yyyy"));
                }
                vcampos.add(" ");
            }
        }
        atualiza();
    }

    public void atualiza() {
        try {
            List vtemp = new ArrayList();
            int b = 0;
            boolean gravou;
            String data1, data2;

            // Ordenar registros.
            for (int a = 0; a < vcampos.size(); a = a + 6) {
                if (a == 0) {
                    vtemp.add(vcampos.get(a + 0));
                    vtemp.add(vcampos.get(a + 1));
                    vtemp.add(vcampos.get(a + 2));
                    vtemp.add(vcampos.get(a + 3));
                    vtemp.add(vcampos.get(a + 4));
                    vtemp.add(" ");
                } else {
                    // Define a coluna de ordenação
                    int ord = cbxOrdem.getSelectedIndex();

                    // Início da ordenação
                    gravou = false;
                    for (b = 0; b < vtemp.size(); b = b + 6) {
                        if (ord == 0) {
                            if (Integer.parseInt(vcampos.get(a).toString()) < Integer.parseInt(vtemp.get(b).toString()) && !gravou) {
                                vtemp.add(b + 0, vcampos.get(a + 0));
                                vtemp.add(b + 1, vcampos.get(a + 1));
                                vtemp.add(b + 2, vcampos.get(a + 2));
                                vtemp.add(b + 3, vcampos.get(a + 3));
                                vtemp.add(b + 4, vcampos.get(a + 4));
                                vtemp.add(b + 5, " ");
                                gravou = true;
                            }
                        } else if (ord == 1) {
                            if (vcampos.get(a + 1).toString().trim().compareTo(vtemp.get(b + 1).toString().trim()) < 0 && !gravou) {
                                vtemp.add(b + 0, vcampos.get(a + 0));
                                vtemp.add(b + 1, vcampos.get(a + 1));
                                vtemp.add(b + 2, vcampos.get(a + 2));
                                vtemp.add(b + 3, vcampos.get(a + 3));
                                vtemp.add(b + 4, vcampos.get(a + 4));
                                vtemp.add(b + 5, " ");
                                gravou = true;
                            }
                        } else {
                            if (vcampos.get(a + 2).toString().trim().length() == 10 && !gravou) {
                                data1 = vcampos.get(a + 2).toString().trim().substring(6, 10);
                                data1 += vcampos.get(a + 2).toString().trim().substring(3, 5);
                                data1 += vcampos.get(a + 2).toString().trim().substring(0, 2);
                                data2 = vtemp.get(b + 2).toString().trim().substring(6, 10);
                                data2 += vtemp.get(b + 2).toString().trim().substring(3, 5);
                                data2 += vtemp.get(b + 2).toString().trim().substring(0, 2);
                                if (data1.compareTo(data2) < 0) {
                                    vtemp.add(b + 0, vcampos.get(a + 0));
                                    vtemp.add(b + 1, vcampos.get(a + 1));
                                    vtemp.add(b + 2, vcampos.get(a + 2));
                                    vtemp.add(b + 3, vcampos.get(a + 3));
                                    vtemp.add(b + 4, vcampos.get(a + 4));
                                    vtemp.add(b + 5, " ");
                                    gravou = true;
                                }
                            }
                        }
                    }
                    if (!gravou) {
                        vtemp.add(vcampos.get(a + 0));
                        vtemp.add(vcampos.get(a + 1));
                        vtemp.add(vcampos.get(a + 2));
                        vtemp.add(vcampos.get(a + 3));
                        vtemp.add(vcampos.get(a + 4));
                        vtemp.add("ok");
                    }
                }
            }

            vcampos.clear();
            vcampos = vtemp;
            tblModel.setValores(vcampos);

            // Formata Coluna
            APITableCellRenderer apiCol = new APITableCellRenderer();
            apiCol.setTable(tblPedidos);
            apiCol.setModel(tblModel);
            apiCol.Atualizar();

            for (int m = 0; m <= 5; m++) {
                tblPedidos.getColumnModel().getColumn(m).setCellRenderer(new APICellRender());
            }
            // Exibe aviso caso pedidos > 90, valor > 450.000 ou itens_estofados > 1900
            tblParametros parametros = new tblParametros();
            parametros.Buscar();

            if (parametros.getRows() > 0) {
                if ((new BigDecimal(valPedidoTotal.toString())).compareTo(parametros.getBigDecimal("vr_lim_carreg_diario")) > 0) {
                    JOptionPane.showMessageDialog(null, "Ultrapassou a capacidade máxima de carregamento por valor!");
                } else if (numPedidoTotal > parametros.getInt("qtd_ped_lim_carreg_diario")) {
                    JOptionPane.showMessageDialog(null, "Ultrapassou a capacidade máxima de carregamento por quantidade total!");
                } else if (qtdEstofadosTotal > (parametros.getInt("qtd_lim_estof_semana") / 5)) {
                    JOptionPane.showMessageDialog(null, "Ultrapassou a capacidade máxima de carregamento por quantidade de estofados!");
                }
            }

            // Exibe valor total do pedido
            lblPedidoTotal.setText("R$" + duasCasasDecimais.format(Double.parseDouble(valPedidoTotal.toString())));
            lblPedidoSaldo.setText("R$" + duasCasasDecimais.format(Double.parseDouble(valPedidoSaldo.toString())));
            lblNumPedido.setText(String.valueOf(numPedidoTotal));
            lblEstofadosTotal.setText(String.valueOf(qtdEstofadosTotal));

            tblPedidos.updateUI();
            tblPedidos.repaint();
            tblPedidos.revalidate();

        } catch (Exception exc) {
            exc.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbxOrdem = new javax.swing.JComboBox();
        btnLimpar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        cbxAdicionar = new javax.swing.JComboBox();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtDe = new javax.swing.JTextField();
        txtAte = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtNovaData = new javax.swing.JTextField();
        btnConfirmar = new javax.swing.JButton();
        btnBusca = new javax.swing.JButton();
        pnlPedidos = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        lblPedidoTotal = new javax.swing.JLabel();
        lblNumPedido = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblEstofadosTotal = new javax.swing.JLabel();
        lblPedidoSaldo = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SMAN040 – Programação de Montagem de Pedidos");
        setNextFocusableComponent(txtDe);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel1.setText("Ordenar por:");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(5, 30, 90, 20);

        cbxOrdem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxOrdem.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "num_pedido", "nom_cliente", "dat_entrega" }));
        cbxOrdem.setNextFocusableComponent(txtDe);
        jPanel1.add(cbxOrdem);
        cbxOrdem.setBounds(80, 30, 110, 20);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.setNextFocusableComponent(txtNovaData);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        jPanel1.add(btnLimpar);
        btnLimpar.setBounds(370, 10, 40, 40);

        btnAdicionar.setBackground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnAdicionar.setToolTipText("Adicionar");
        btnAdicionar.setContentAreaFilled(false);
        btnAdicionar.setNextFocusableComponent(btnLimpar);
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        jPanel1.add(btnAdicionar);
        btnAdicionar.setBounds(320, 10, 40, 40);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Adicionar:");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(5, 5, 90, 20);

        cbxAdicionar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxAdicionar.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Pedido", "Grupo de Pedidos", "Período de Entrega", "Emissão do Pedido" }));
        cbxAdicionar.setNextFocusableComponent(cbxOrdem);
        cbxAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxAdicionarActionPerformed(evt);
            }
        });
        jPanel1.add(cbxAdicionar);
        cbxAdicionar.setBounds(80, 5, 110, 20);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel3.setText("De:");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(195, 5, 20, 14);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel4.setText("Até:");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(195, 30, 23, 14);

        txtDe.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtDe.setNextFocusableComponent(txtAte);
        jPanel1.add(txtDe);
        txtDe.setBounds(220, 5, 84, 20);

        txtAte.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtAte.setEnabled(false);
        txtAte.setNextFocusableComponent(btnAdicionar);
        jPanel1.add(txtAte);
        txtAte.setBounds(220, 30, 84, 20);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 51, 153));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Nova Data Produção");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(640, 10, 120, 14);

        txtNovaData.setBackground(new java.awt.Color(255, 255, 204));
        txtNovaData.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtNovaData.setForeground(new java.awt.Color(0, 51, 153));
        txtNovaData.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNovaData.setName(""); // NOI18N
        txtNovaData.setNextFocusableComponent(btnConfirmar);
        jPanel1.add(txtNovaData);
        txtNovaData.setBounds(640, 30, 120, 20);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar Nova Data");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.setNextFocusableComponent(cbxAdicionar);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirmar);
        btnConfirmar.setBounds(780, 10, 40, 40);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setContentAreaFilled(false);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel1.add(btnBusca);
        btnBusca.setBounds(420, 10, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 830, 60);

        pnlPedidos.setBackground(new java.awt.Color(208, 224, 246));
        pnlPedidos.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlPedidos.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        tblPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblPedidos.setModel(tblModel);
        tblPedidos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jScrollPane1.setViewportView(tblPedidos);

        pnlPedidos.add(jScrollPane1);
        jScrollPane1.setBounds(0, 10, 820, 250);

        lblPedidoTotal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblPedidoTotal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pnlPedidos.add(lblPedidoTotal);
        lblPedidoTotal.setBounds(180, 270, 90, 13);

        lblNumPedido.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblNumPedido.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pnlPedidos.add(lblNumPedido);
        lblNumPedido.setBounds(80, 270, 40, 13);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setText("Consultados:");
        pnlPedidos.add(jLabel6);
        jLabel6.setBounds(0, 270, 80, 14);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("Estofados:");
        pnlPedidos.add(jLabel7);
        jLabel7.setBounds(460, 270, 60, 14);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Total:");
        pnlPedidos.add(jLabel8);
        jLabel8.setBounds(140, 270, 33, 14);

        lblEstofadosTotal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlPedidos.add(lblEstofadosTotal);
        lblEstofadosTotal.setBounds(530, 270, 40, 13);

        lblPedidoSaldo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblPedidoSaldo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pnlPedidos.add(lblPedidoSaldo);
        lblPedidoSaldo.setBounds(340, 270, 90, 13);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setText("Saldo:");
        pnlPedidos.add(jLabel9);
        jLabel9.setBounds(300, 270, 36, 14);

        getContentPane().add(pnlPedidos);
        pnlPedidos.setBounds(0, 60, 830, 290);

        setBounds(0, 0, 846, 380);
    }// </editor-fold>//GEN-END:initComponents

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed

        tblPedidosItens pedctrl = new tblPedidosItens();

        if (txtNovaData.getText().trim().length() < 10) {
            JOptionPane.showMessageDialog(this, "A data deve estar no formato DD/MM/AAAA", "ERRO!", JOptionPane.ERROR_MESSAGE);
        } else {

            /*tblPedidoEntrega entrega = new tblPedidoEntrega();
             entrega.setOrder(cbxOrdem.getSelectedItem().toString());
             entrega.Filtar(num_pedido, codEmpresa);
             entrega.Buscar();*/

            for (int i = 0; i < tblPedidos.getRowCount(); i++) {
                if (tblPedidos.isRowSelected(i)) {
                    String datControle = "31/12/2999";
                    try {
                        PedidoDAO pedDao = new PedidoDAO();
                        br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                        ped.setCodEmpresa(sysVariaveis.getCodEmpresa());
                        ped.setNumPedido(tblPedidos.getValueAt(i, 0).toString());
                        datControle = pedDao.getPrzEntrega(ped);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");

                    try {

PedidoDAO pDao1 = new PedidoDAO();
DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");

// BUSCANDO A DATA LIMITE DE PRODUÇÃO (DATA NO CLIENTE - PRAZO FRETE) 
String dataPedido1 = datControle;
LocalDate dataPedidoFormadata1 = LocalDate.parse(dataPedido1, format);
Date date2 = java.sql.Date.valueOf(dataPedidoFormadata1);
Data DataEntrega = new Data();  
DataEntrega.setData(date2);
Data DataFreteControle = new Data();  
int prazo = pDao1.getPrazofrete(tblPedidos.getValueAt(tblPedidos.getSelectedRow(), 0).toString());

    //SE O PRAZO ESPECIAL FOR ZERO, TRAZER A DATA DE ENTREGA NO CLIENTE
    if (prazo == 0){
        DataFreteControle.setData(DataEntrega.getDate());
    }else{
        DataFreteControle.setData(pDao1.getdataFreteDiasUtil(date2, prazo,"-")); 
    } 
//DATA NOVA
Data dataNova = new Data();
dataNova.setData(dataNova.getDateSQL(txtNovaData.getText(), "dd/MM/yyyy")); 

if ((dataNova.getTrunc() >= DataFreteControle.getTrunc())) {
   JOptionPane.showMessageDialog(null, "Nova data de produção informada ("+dataNova.getData(dataNova.getLong(), "dd/MM/yyyy")+") não pode ser maior ou igual a data de entrega no cliente ( - ) frete ("+DataFreteControle.getData(DataFreteControle.getLong(), "dd/MM/yyyy")+").","Erro!",JOptionPane.ERROR_MESSAGE);
//}                 
//                        if ((sf.parse(datControle).before(sf.parse(txtNovaData.getText()))) /*|| (sf.parse(datControle).equals(sf.parse(txtNovaData.getText())))*/) { //#44881 - icorrea                    
//                            JOptionPane.showMessageDialog(null, "Nova data deve ser menor ou igual ao prazo de entrega: "+datControle+" do pedido "+tblPedidos.getValueAt(i, 0).toString()+".","Erro!",JOptionPane.ERROR_MESSAGE);
                        } else {

                            int numPedido = Integer.parseInt(tblPedidos.getValueAt(i, 0).toString());
                            boolean ok = true;

                            // Recupera permisão de inclusão do usuário
                            boolean permissaoIncluir = sysVariaveis.getUserGrant("SMAN040", "I");

                            // Data Limite conforme circular de comercialização
                            Data data_limite = new Data();
                            data_limite.setData(pedctrl.getDataLimite(Integer.parseInt(tblPedidos.getValueAt(i, 0).toString()), codEmpresa));

                            // Data definida para entrega
                            Data data = new Data();
                            data.setData(data.getDateSQL(txtNovaData.getText(), "dd/MM/yyyy"));

                            // Recupera datas dos parâmetros alb_sga_parametros
                            tblParametros tblParam = new tblParametros();
                            tblParam.Buscar();
                            Data datCarregProgram = new Data();
                            datCarregProgram.setData(tblParam.getTimestamp("dat_carreg_program"));
                            Data datPcpFechado = new Data();
                            datPcpFechado.setData(tblParam.getTimestamp("dat_pcp_fechado"));
                            int przEntregaMinimo = tblParam.getInt("prz_entrega_minimo");
                            int przEntregaMinimoEspecial = tblParam.getInt("prz_entrega_minimo_especial");

                            // Recupera data do pedido (dat_pedido) e entrega (prz_entrega)
                            tblPedidosItens tblPedido = new tblPedidosItens();
                            tblPedido.Filtrar(numPedido, codEmpresa);
                            tblPedido.Buscar();
                            Data datPedido = new Data();
                            datPedido.setData(tblPedido.getTimestamp("dat_pedido"));
                            Data przEntrega = new Data();
                            przEntrega.setData(tblPedido.getTimestamp("prz_entrega"));


                            try {
                                br.com.alberflex.model.dto.Pedido pedido = new br.com.alberflex.model.dto.Pedido();
                                pedido.setNumPedido(Integer.toString(numPedido));
                                pedido.setCodEmpresa(codEmpresa);
                                /*#37849
                                 * PedidoDAO pDao = new PedidoDAO();
                                 * if (pDao.getIesTipEntrega(pedido) != 1) {
                                 ok = false;
                                 JOptionPane.showMessageDialog(this, "Erro: Pedido " + Integer.toString(numPedido) + " parametrizado para entrega parcial.", "ERRO!", JOptionPane.ERROR_MESSAGE);
                                 }*/
                            } catch (Exception ex) {
                                Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                            }


                            // Se não tiver permissão de incluir passa pelas regras
                            if (!permissaoIncluir) {

                                // Não permite alteração de data se pedidos.dat_pedido <= dat_pcp_fechado
                                if ((datPedido.getTrunc() <= datPcpFechado.getTrunc() && ok)) {
                                    ok = false;
                                    JOptionPane.showMessageDialog(this, "Erro: A data do pedido é inferior à data do PCP: " + datPcpFechado.getDia() + "/" + (datPcpFechado.getMes() + 1) + "/" + datPcpFechado.getAno(), "ERRO!", JOptionPane.ERROR_MESSAGE);
                                }

                                // Não permite alteração se prz_entrega <= dat_carreg_program
                                if ((przEntrega.getTrunc() <= datCarregProgram.getTrunc() && ok) || (permissaoIncluir && ok)) {
                                    ok = false;
                                    JOptionPane.showMessageDialog(this, "Erro: O prazo de entrega é inferior à data Programada: " + datPcpFechado.getDia() + "/" + (datPcpFechado.getMes() + 1) + "/" + datPcpFechado.getAno(), "ERRO!", JOptionPane.ERROR_MESSAGE);
                                }

                                // Não permite alteração se (novo_prazo - pedidos.dat_pedido) < prazo_entrega_minimo
                                int difDias = (int) ((data.getLong() - datPedido.getLong()) / (24 * 60 * 60 * 1000));

                                // Verifica se prazo mínimo do pedido: przEntregaMinimo e przEntregaMinimoEspecial
                                try {

                                    br.com.alberflex.model.dto.Pedido pedido = new br.com.alberflex.model.dto.Pedido();
                                    PedidoDAO pDao = new PedidoDAO();
                                    pedido.setNumPedido(Integer.toString(numPedido));

                                    if (pDao.isEspecial(pedido)) {
                                        if (difDias < przEntregaMinimoEspecial && ok) {
                                            ok = false;
                                            JOptionPane.showMessageDialog(this, "Erro: A diferença de dias é inferior ao limite estipulado para pedidos especiais: " + przEntregaMinimoEspecial, "ERRO!", JOptionPane.ERROR_MESSAGE);
                                        }
                                    } else {
                                        if (difDias < przEntregaMinimo && ok) {
                                            ok = false;
                                            JOptionPane.showMessageDialog(this, "Erro: A diferença de dias é inferior ao limite estipulado para pedidos normais: " + przEntregaMinimo, "ERRO!", JOptionPane.ERROR_MESSAGE);
                                        }
                                    }

                                } catch (ClassNotFoundException ex) {
                                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                                } catch (IOException ex) {
                                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                                } catch (SQLException ex) {
                                    Logger.getLogger(SVEN015scrPrevisaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                                }

                                // Não recebe se data for <= a alb_sga_parametros.dat_carreg_program
                                if (data.getTrunc() <= datCarregProgram.getTrunc()) {
                                    JOptionPane.showMessageDialog(this, "Erro: A data estipulada deve ser superior à data mínima de carregamento: " + datCarregProgram.getDia() + "/" + (datCarregProgram.getMes() + 1) + "/" + datCarregProgram.getAno(), "ERRO!", JOptionPane.ERROR_MESSAGE);
                                    ok = false;
                                }

                            }

                            if (ok) {
                                if (data.getTrunc() > data_limite.getTrunc()) {
                                    if (JOptionPane.showConfirmDialog(null, "Você está alterando a previsão de produção do pedido " + tblPedidos.getValueAt(i, 0).toString() + ",\ncuja data limite para frete é " + DataFreteControle.getData(DataFreteControle.getLong(), "dd/MM/yyyy") + ", para " + data.getData(data.getLong(), "dd/MM/yyyy") + ".\nConfirma Alteração?", "ATENÇÃO!!!", JOptionPane.YES_NO_OPTION) == 0) {
                                        //entrega.setEntrega(codEmpresa, numPedido, txtNovaData.getText(), permissaoIncluir);
                                        dao.updatePrzEntrega(txtNovaData.getText(), String.valueOf(numPedido));
                                        tblPedidos.removeRowSelectionInterval(i, i);
                                        vcampos.set(((i * 6) + 2), txtNovaData.getText());
                                    }
                                } else {
                                    //entrega.setEntrega(codEmpresa, numPedido, txtNovaData.getText(), permissaoIncluir);
                                    dao.updatePrzEntrega(txtNovaData.getText(), String.valueOf(numPedido));
                                    tblPedidos.removeRowSelectionInterval(i, i);
                                    vcampos.set(((i * 6) + 2), txtNovaData.getText());
                                }
                            }

                            // Alteração para incluir  um registro na tabela de log da tela.
                            try {

                                /*AlbAuditDataVenda dtoVenda = new AlbAuditDataVenda();
                                AlbAuditDataVendaDAO daoVenda = new AlbAuditDataVendaDAO();*/
                                
                                AlbAuditDataProd dtoProd = new AlbAuditDataProd();
                                AlbAuditDataProdDAO daoProd = new AlbAuditDataProdDAO();
                                DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                                Date date = new Date();

                                /*dtoVenda.setNum_pedido(numPedido);
                                dtoVenda.setTexto("Alterado a data de produção do pedido " + numPedido + " pelo usuario " + sysVariaveis.getUser() + " no dia " + dateFormat.format(date) + ".");*/
                                dtoProd.setNum_pedido(numPedido);
                                dtoProd.setTexto("Alterada a data de produção do pedido " + numPedido + "para a nova data "+txtNovaData.getText()+". Pelo usuario " + sysVariaveis.getUser() + " no dia " + dateFormat.format(date) + ".");

                                try {

                                    br.com.alberflex.util.Data dat = new br.com.alberflex.util.Data();
                                    //dto.setData(dat.toTimestamp(dateFormat.parse(dateFormat.format(date))));
                                    /*dtoVenda.setData(dat.toTimestamp(date));
                                    dtoVenda.setHora(dat.getHora() + ":" + dat.getMinuto() + ":" + dat.getSegundo());*/
                                    dtoProd.setData(dat.toTimestamp(date));
                                    dtoProd.setHora(dat.getHora() + ":" + dat.getMinuto() + ":" + dat.getSegundo());

                                } catch (Exception ex) {
                                    Logger.getLogger(SMAN040srcProgramacaoMontagemPedidos.class.getName()).log(Level.SEVERE, null, ex);
                                }

                               /* dtoVenda.setUsuario(sysVariaveis.getUser());
                                daoVenda.inserir(dtoVenda);*/
                                dtoProd.setUsuario(sysVariaveis.getUser());
                                daoProd.inserir(dtoProd);
                                JOptionPane.showMessageDialog(null, "Alterado a data de produção do pedido " + numPedido + " pelo usuario " + sysVariaveis.getUser() + " no dia " + dateFormat.format(date) + ".");

                            } catch (ClassNotFoundException ex) {
                                Logger.getLogger(SMAN040srcProgramacaoMontagemPedidos.class.getName()).log(Level.SEVERE, null, ex);
                            } catch (IOException ex) {
                                Logger.getLogger(SMAN040srcProgramacaoMontagemPedidos.class.getName()).log(Level.SEVERE, null, ex);
                            } catch (SQLException ex) {
                                Logger.getLogger(SMAN040srcProgramacaoMontagemPedidos.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Erro ao processar pedidos!","ERROR",JOptionPane.ERROR_MESSAGE);
                    }
                }
            }

            tblPedidos.revalidate();
            tblPedidos.repaint();
            tblPedidos.updateUI();
        }
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        vcampos.clear();
        numPedidoTotal = 0;
        qtdEstofadosTotal = 0;
        valPedidoTotal = new BigDecimal(0);
        valPedidoSaldo = new BigDecimal(0);
        atualiza();
    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
        try {
            if (cbxAdicionar.getSelectedIndex() == 0) {
                adicionar(Integer.parseInt(txtDe.getText()), codEmpresa);
            } else if (cbxAdicionar.getSelectedIndex() == 1) {
                adicionar(Integer.parseInt(txtDe.getText()), Integer.parseInt(txtAte.getText()), codEmpresa);
            } else if (cbxAdicionar.getSelectedIndex() == 2) {
                adicionar(txtDe.getText(), txtAte.getText(), codEmpresa);
            } else if (cbxAdicionar.getSelectedIndex() == 3) {
                adicionarEmissaoPedido(txtDe.getText(), txtAte.getText(), codEmpresa);
            }

            if (tblPedidos.getRowCount() > 0) {
                tblPedidos.setRowSelectionInterval(0, tblPedidos.getRowCount() - 1);


            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SVEN015scrPrevisaoCarregamento.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SVEN015scrPrevisaoCarregamento.class
                    .getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(SMAN040srcProgramacaoMontagemPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void cbxAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxAdicionarActionPerformed

        if (cbxAdicionar.getSelectedIndex() == 0) {
            txtDe.setText("");
            txtAte.setText("");
            txtAte.setEnabled(false);
        } else if (cbxAdicionar.getSelectedIndex() == 1) {
            txtDe.setText("000000");
            txtAte.setText("999999");
            txtAte.setEnabled(true);
        } else if (cbxAdicionar.getSelectedIndex() == 2) {
            txtDe.setText("01/01/2004");
            txtAte.setText((new Data()).getData((new Date()).getTime(), "dd/MM/yyyy"));
            txtAte.setEnabled(true);
        } else if (cbxAdicionar.getSelectedIndex() == 3) {
            txtDe.setText("01/01/2004");
            txtAte.setText((new Data()).getData((new Date()).getTime(), "dd/MM/yyyy"));
            txtAte.setEnabled(true);
        }


    }//GEN-LAST:event_cbxAdicionarActionPerformed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        SVEN015srcConsulta sven15consulta = new SVEN015srcConsulta();
        sven15consulta.setVisible(true);
    }//GEN-LAST:event_btnBuscaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JComboBox cbxAdicionar;
    private javax.swing.JComboBox cbxOrdem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstofadosTotal;
    private javax.swing.JLabel lblNumPedido;
    private javax.swing.JLabel lblPedidoSaldo;
    private javax.swing.JLabel lblPedidoTotal;
    private javax.swing.JPanel pnlPedidos;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JTextField txtAte;
    private javax.swing.JTextField txtDe;
    private javax.swing.JTextField txtNovaData;
    // End of variables declaration//GEN-END:variables
}
