/*
 * Data.java 
 * versão 2
 * Criação: 19/09/2008
 * Atualização: 10/12/2008
 * Desenvolvedor: Vinícius Serpa
 */

package br.com.alberflex.util;

import br.com.alberflex.model.dao.DualDAO;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

public class Data {


    private TimeZone tz = TimeZone.getTimeZone("America/Sao_Paulo");
    private Locale loc = new Locale("pt", "BR");
    private GregorianCalendar calend = new GregorianCalendar(tz, loc);
    private String[] vsMes = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
    private String[] vsSemana = {"Domingo", "Segunda-Feira", "Terça-Feira", "Quarta-Feira", "Quinta-Feira", "Sexta-Feira", "Sábado"};

    /**
    *	Recupera um inteiro indicando o dia da semana.
    *   Começa com 1 para domingo.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna um inteiro indicando o dia da semana.
    */
    public int getDiaSemana() {
        return(calend.get(GregorianCalendar.DAY_OF_WEEK));
    }

    /**
    *	Recupera o dia da semana em português.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna o dia da semana em português.
    */
    public String getDiaSemanaExtenso() {
        return( vsSemana[getDiaSemana()-1] );
    }

    /**
    *	Recupera o dia do mês no formato dd.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna o dia do mes no formato dd.
    */
    public String getDia() {
        SimpleDateFormat df = new SimpleDateFormat("dd");
        return(df.format(calend.getTime()));
    }

    /**
    *	Recupera o mes no formato MM.
    *	@author             Tiago Sutilo
    *	@since 19/01/2008
    *	@version 1
    *	@return             Retorna o mes no formato MM.
    */
   public String getMeses() {
        SimpleDateFormat df = new SimpleDateFormat("MM");
        return(df.format(calend.getTime()));
    }

    /**
    *	Recupera o ano no formato yyyy.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna o ano no formato yyyy.
    */
    public String getAno() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy");
        return(df.format(calend.getTime()));
    }

    /**
    *	Recupera a Hora no formato HH.
    *	@author             Tiago Antunes
    *	@since 19/01/2008
    *	@version 1
    *	@return             Retorna a hora no formato HH.
    */
    public String getHora() {
        SimpleDateFormat df = new SimpleDateFormat("HH");
        return(df.format(calend.getTime()));
    }

    /**
    *	Recupera a Minuto no formato mm.
    *	@author             Tiago Sutilo
    *	@since 19/01/2008
    *	@version 1
    *	@return             Retorna o minuto no formato mm.
    */
    public String getMinuto() {
        SimpleDateFormat df = new SimpleDateFormat("mm");
        return(df.format(calend.getTime()));
    }

    /**
    *	Recupera o segundo no formato ss.
    *	@author             Tiago Sutilo
    *	@since 19/01/2008
    *	@version 1
    *	@return             Retorna o segundo no formato ss.
    */
     public String getSegundo() {
        SimpleDateFormat df = new SimpleDateFormat("ss");
        return(df.format(calend.getTime()));
    }


    /**
    *	Recupera o mês do ano como um número inteiro.
    *   Inicia em zero para Janeiro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna o mês do ano como um número inteiro.
    */
    public int getMes() {
        return (int)calend.get(GregorianCalendar.MONTH);
    }



    /**
    *	Recupera o mês do ano como um número inteiro.
    *   Se o parâmetro início for definido como diferente de zero, então Janeiro começa como 1.
    *   Caso contrário Janeiro começa como zero.
    *   Esse método foi criado para corrigir o problema do getMes(), mantendo a compatibilidade.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param inicio       Determina se Janeiro começará como 0 ou como 1
    *	@return             Retorna o mês do ano como um número inteiro.
    */
    public int getMes(int inicio) {
        if ( inicio < 0 || inicio > 1 ) inicio = 1;
        return ((int)calend.get(GregorianCalendar.MONTH) + inicio);
    }

    /**
    *	Recupera o mês do ano por extenso, em português.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna o mês do ano por extenso, em português.
    */
    public String getMesExtenso() {
        return( vsMes[getMes()] );
    }    

     /**
    *	Recupera uma String contendo a data completa.
    *   Exemplo: Segunda-Feira, 05 de Janeiro de 2009
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna uma String contendo a data completa.
    */
    public String getDataCompleta() {
        String vtData = getDiaSemanaExtenso() + ", " + getDia() + " de ";
        vtData += getMesExtenso() + " de " + getAno();
        return(vtData);
    }

     /**
    *	Recupera a data completa do ano como um número inteiro.
    *   Exemplo: Segunda-Feira, 19 de Janeiro de 2009
    *	@author             Tiago Sutilo
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna a data completa do ano como um número inteiro.
    */
  
    public String getDataGeral(){
        String grData = getDia() + "/" + getMeses() + "/" + getAno() + " " + getHora()+ ":" + getMinuto() + ":" + getSegundo();
        return(grData);
    }

     /**
    *	Recupera a hora completa como um número inteiro.
    *   Exemplo: Segunda-Feira, 19 de Janeiro de 2009
    *	@author             Tiago Sutilo
    *	@since 19/01/2008
    *	@version 1
    *	@return             Retorna a hora completa como um número inteiro.
    */

    public String getHoraGeral(){
        String grData = getHora()+ ":" + getMinuto() + ":" + getSegundo();
        return(grData);
    }

    /**
    *	Recupera um objeto Date.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@return             Retorna um objeto Date.
    */
    public java.util.Date getDate() {
        return(calend.getTime());
    }   

    /**
    *	Define a data do objeto Data a partir de um objeto Date recebido como parâmetro.    
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1    
    */
    public void setData(java.util.Date d) {
        calend.setTime(d);
    }

    /**
    *	Define a data do objeto Data a partir de um objeto Timestamp recebido como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    */
    public void setData (Timestamp d) {
        calend.setTime(d);
    }

    /**
    *	Define a data do objeto Data a partir de um objeto long recebido como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    */
    public void setData(long data) {
            java.util.Date dta = new java.util.Date();
            dta.setTime(data);
            calend.setTime(dta);
    }    

    /**
    *	Soma dias a um Date passado como parâmetro e o retorna.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param d            Objeto Date que será utilizado para soma
    *	@param dias         Inteiro que indica os dias a serem somados ao objeto Date
    *	@return             Retorna um Date.
    */
    public java.util.Date getSomaDias(java.util.Date d, int dias) {
        long vdias = dias;
        vdias *= 86400000;
        d.setTime(d.getTime() + vdias);
        return d;
    }

    /**
    *	Recupera a data em Milisegundos
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1    
    *	@return             Retorna um long contendo a data em Milisegundos.
    */
    public long getMilisegundos() {
        return (calend.getTimeInMillis());
    }

    /**
    *	Retorna uma String baseada numa Data Sql passada como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param data         Data Sql (java.sql.Date())
    *	@param formato      Formato que a String de retorno irá assumir. Ex: dd/MM/yyyy
    *	@return             Retorna um Date.
    */
    public String toString(java.sql.Date data, String formato) {

        String datStr;

        try {
            SimpleDateFormat sdf = new SimpleDateFormat(formato);
            datStr = sdf.format(data);
            if ( datStr == null ) datStr = " ";
        } catch ( Exception ex ) {
            datStr = " ";
        }        

        return datStr;
    }

    /**
    *	Recupera um timestamp de um objeto Date passado como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param d            Objeto Date que será convertido para timestamp
    *	@return             Retorna um timestamp de um objeto Date.
    */
    public Timestamp toTimestamp(java.util.Date d) {
        return new Timestamp(d.getTime());
    }


    public long getLong() {
		return ( calend.getTimeInMillis() );
    }

    /**
    *	Recupera uma Data SQL de um objeto Date passado como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param data         Objeto Date que será convertido Data Sql
    *	@return             Retorna uma Data SQL de um objeto Date.
    */
    public java.sql.Date toSQLDate(java.util.Date d) {
        try {
            return new java.sql.Date(d.getTime());
        } catch(Exception ex) {
        }
        return null;
    }

    /**
    *	Recupera uma Data SQL de uma String passada como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param data         String que será convertido Data Sql
    *	@param formato      Formato de data da String passada. Ex: dd/MM/yyyy
    *	@return             Retorna uma Data SQL de uma String.
    */
    public java.sql.Date toSQLDate(String data, String formato) {
        java.sql.Date d;
        try {
                SimpleDateFormat sdf = new SimpleDateFormat(formato);
                java.util.Date tmp_data = sdf.parse(data);
                d = new java.sql.Date(tmp_data.getTime());
        } catch ( Exception ex ) {
                d = null;
        }

        return d;
    }


    /**
    *	Recupera uma String de data de um long passado como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param data         Log que será convertido para String
    *	@param formato      Formato que a String de retorno irá assumir. Ex: dd/MM/yyyy
    *	@return             Retorna uma String num formato de data passado como parâmetro.
    */
    public String toString(long data, String formato) {
        String d;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(formato);
            java.util.Date tmp_data = new java.util.Date();
            tmp_data.setTime(data);
            sdf.setLenient(false);
            d = sdf.format(tmp_data);
        } catch ( Exception ex ) {
            d = " ";
        }

        if ( d == null ) {
            d = " " ;
        }

        return d;
    }

    /**
    *	Recupera um Date de uma data passada como parâmetro, separadamente.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param dia          Dia que o objeto Date irá assumir
    *	@param mes          Mês que o objeto Date irá assumir
    *   @param ano          Ano que o objeto Date irá assumir
    *	@return             Retorna um objeto Date definido pelos parâmetros.
    */
    public static java.util.Date toDate(int dia, int mes, int ano) {
        try {
            Calendar cal = new GregorianCalendar(ano, mes - 1, dia);
            return cal.getTime();
        } catch(Exception ex) {
        }
        return null;
    }

    /**
    *	Recupera um SQL Date de uma data passada como parâmetro, separadamente.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param dia          Dia que o objeto Date irá assumir
    *	@param mes          Mês que o objeto Date irá assumir
    *   @param ano          Ano que o objeto Date irá assumir
    *	@return             Retorna um objeto SQL Date definido pelos parâmetros.
    */
    public static java.sql.Date toSQLDate(int dia, int mes, int ano) {
        java.util.Date d = toDate(dia, mes, ano);
        try {
            return new java.sql.Date(d.getTime());
        } catch(Exception ex) {
        }
        return null;
    }

    /**
    *	Retorna um objeto Date de uma String passada como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param str          String da data. Exemplo: 10/12/2008 00:00:00
    *	@return             Objeto Date.
    */
    public static java.util.Date toDate(String str) {
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        ParsePosition pos = new ParsePosition(0);
        java.util.Date dt = df.parse(str,pos) ;

        return dt;
    }

    /**
    *	Recupera um array de um objeto Date passado como parâmetro.
    *	@author             Vinicius Serpa
    *	@since 10/12/2008
    *	@version 1
    *	@param d            Objeto Date que será transformado em Array
    *	@return             Array. Posição 0 indica o dia, 1 indica o mês e 2 o ano.
    */
    public static int[] toArray(java.util.Date d) {
        int[] info = {0, 0, 0};
        try {
            Calendar cal = new GregorianCalendar();
            cal.setTime(d);
            info[0] = cal.get(Calendar.DATE);
            info[1] = cal.get(Calendar.MONTH) + 1;
            info[2] = cal.get(Calendar.YEAR);
        } catch(Exception ex) {
        }
        return info;
    }
    
    /**
    *	Retorna uma objeto java.util.Date de uma String passada como parâmetro
    *	@author             Israel Murat Corrêa
    *	@since 13/02/2019
    *	@version 1
    *	@param dataString   String da data. Ex.: 13/02/2019
    *	@return             Objeto java.util.Date.
    */
    public java.util.Date toUtilDate(String dataString) {
        java.util.Date returnData = null;
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);
            returnData = sdf.parse(dataString);
        } catch (ParseException e) {
            System.err.println("Data inválida");
            returnData = null;
        }
        
        return returnData;
        
    }
    
    /**
     *	Recupera a data e hora atual do banco de dados
     *	@author             Israel Murat Corrêa
     *	@since 01/11/2019
     *	@version 1
     *	@return             Retorna Timestamp
     */
    public static Timestamp getDataHoraBanco() {
        Timestamp dataHora = new DualDAO().getDataHoraHoje();
        return dataHora;
    }
    
    /**
     *	Recupera a data atual do banco de dados
     *	@author             Israel Murat Corrêa
     *	@since 30/04/2019
     *	@version 1
     *	@return             Retorna java.util.Date
     */
    public static java.util.Date getDataBanco() {
        java.util.Date Data = new DualDAO().getDataBanco();
        return Data;
    }
    
    /**
     *	Recupera o horário atual do banco de dados
     *	@author             Israel Murat Corrêa
     *	@since 30/01/2020
     *	@version 1
     *	@return             Retorna String
     */
    public static String getHorarioBanco() {
        Timestamp dataHora = new DualDAO().getDataHoraHoje();
        SimpleDateFormat df = new SimpleDateFormat("HH:mm:ss");
        return(df.format(dataHora.getTime()));
    }
    
    /**
     * @param dataHora
     * @return - String com o horário da data informada. 
     */
    public static String dataHoraToString(Timestamp dataHora) {
        //Timestamp dataHora = (Timestamp)data;
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        df.setLenient(false);
        return(df.format(dataHora));
    }

}
