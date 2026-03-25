package util.logix.tabela;

import API.sysVariaveis;
import sistema.Tabela;

public class Usuarios extends Tabela {
	public Usuarios() {
		setTabelas("logix.usuarios");
		setCampos(new String[]{"cod_usuario","nom_funcionario","e_mail"});
		setTipos(new String[]{STRING, STRING, STRING} );
                setVarchar2CharSID(sysVariaveis.getSID());
	}
	
	public String getCodigo() {
		return this.getString("cod_usuario");
	}
	
	public String getNome() {
		return this.getString("nom_funcionario");
	}
	
	public String getEmail() {
		return getString("e_mail");
	}
}
