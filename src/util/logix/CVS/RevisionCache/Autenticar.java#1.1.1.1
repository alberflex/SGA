package util.logix;

import API.sysVariaveis;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import sistema.Database;
import util.logix.tabela.Usuario_Senha;

/*
 * Created on 29/09/2005
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */

/**
 * @author fveloso
 *
 * TODO To change the template for this generated type comment go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
public class Autenticar {

	public int Rows = 0;
	public String Cols[] = {"cod_usuario", "senha"};
	private String cod_usuario;
	private String senha;
	private String senha_crypto;
	private Database Db = new Database();
	private ResultSet Res;
	private PreparedStatement Query;
	private List Campos = new ArrayList();
	private int registro = 0;
	
	public Autenticar() {
		this.cod_usuario = "";
		this.senha = "";
                Db.setDatabase(sysVariaveis.getSID());
	}

	public void primeiro() {
		this.registro = 1;
		carrega_valores();
	}

	public void ultimo() {
		this.registro = Rows;
		carrega_valores();
	}
	
	public void proximo() {
		if (this.registro < Rows){
			this.registro++;
			carrega_valores();
		}
	}

	public void anterior() {
		if (this.registro > 1){
			this.registro--;
			carrega_valores();
		}
	}
	
	public int getCol(String coluna){
		int vRes = 0;
		
		for ( int i=0; i < Cols.length; i++ ) {
			if ( Cols[i].equals(coluna) ) {
				vRes = i;
			}
		}
		
		return vRes;
	}

	private void carrega_valores() {
		this.cod_usuario = (String)this.Campos.get(0+((this.registro-1)*this.Cols.length));
		this.senha_crypto = (String)this.Campos.get(1+((this.registro-1)*this.Cols.length));
	}
	
	public void setCod_usuario(String cod_usuario) {
		this.cod_usuario = cod_usuario;
	}

	public String getCod_usuario() {
		return this.cod_usuario;
	}

	public void setSenha(String senha) {
		this.senha = senha; 
	}

	public String getSenha() {
		return this.senha_crypto;
	}

	public boolean SenhaValida() {
		boolean resultado = false;
		Crypto crypto = new Crypto(this.cod_usuario, this.senha);
		
		try {
                    if ( Db.link() == null ) {
                            Db.Conectar();
                    }
                    Usuario_Senha userpass = new Usuario_Senha();
                    userpass.setWhere("cod_usuario = ?");

                    List paramUser = new ArrayList();
                    paramUser.add(this.getCod_usuario());

                    userpass.setParam(paramUser);

                    if ( userpass.Buscar() ) {
                        this.senha_crypto = userpass.getString("senha");
                        if ( this.senha_crypto.equals(crypto.getCrypto())) {
                            resultado = true;
                        }
                    }
		} catch ( Exception ex ) {
			ex.printStackTrace();			
		}

		return resultado;
	}
	
	public boolean Buscar() {
		boolean vRes = false;
		try {
			if ( Db.link() == null ) {
				Db.Conectar();
			}
			
			Query = Db.link().prepareStatement("select * " +
					"from logix.usuario_senha " +
					"order by cod_usuario ");
			
			Res = Query.executeQuery();
			
			this.Rows = 0;
			this.Campos.clear();
			
			while ( Res.next() ) {
				vRes = true;
				this.Rows++;
				this.Campos.add(Res.getString("cod_usuario"));
				this.Campos.add(Res.getString("senha"));
			}
			
			Res.close();
			Query.close();
			
			primeiro();
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return vRes;
	}
	
	public List list() {
		return this.Campos;
	}
}
