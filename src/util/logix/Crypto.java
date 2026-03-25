/*
 * Created on 29/09/2005
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package util.logix;

/**
 * @author fveloso
 *
 * TODO To change the template for this generated type comment go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
public class Crypto {
	
	private String vUser;
	private String vPassword;
	
	public Crypto(String vUser, String vPassword) {
		this.vUser = vUser;
		this.vPassword = vPassword;
	}
	
	private String getCryptoUser() {
		String vCryptoUser = "";
		char[] vUser = this.vUser.toCharArray();
		int ascii;
		for (int i=vUser.length; i>0; i--) {
			
			ascii = (int)vUser[i-1];
			if ( ascii < 10 ) {
				vCryptoUser += "00" + ascii;
			} else {
				if ( ascii < 100 ) {
					vCryptoUser += "0" + ascii;
				} else {
					vCryptoUser += ascii;
				}
			}
		}
		return vCryptoUser;
	}

	private String getCryptoPass() {
		char[] vPass = this.vPassword.toCharArray();
		int ascii;
		String vCryptoPass;
		vCryptoPass = "";

		for (int i=0; i<vPass.length; i++) {
			
			ascii = (int)vPass[i];
			if ( ascii < 10 ) {
				vCryptoPass += "00" + ascii;
			} else {
				if ( ascii < 100 ) {
					vCryptoPass += "0" + ascii;
				} else {
					vCryptoPass += ascii;
				}
			}
		}
		return vCryptoPass;
	}
	
	public String getCrypto() {
		char[] vUser = getCryptoUser().toCharArray();
		char[] vPass = getCryptoPass().toCharArray();
		String vTmpUser;
		String vTmpPass;
		String vCrypto = "";
		int vValor;

		for (int i=0; i < 22; i+=3) {
			if ( i > (vUser.length-1) ) {
				vTmpUser = "000";
			} else {
				vTmpUser = "";
				vTmpUser += vUser[i];
				vTmpUser += vUser[i+1];
				vTmpUser += vUser[i+2];
			}
			
			if ( i > (vPass.length-1) ) {
				vTmpPass = "000";
			} else {
				vTmpPass = "";
				vTmpPass += vPass[i];
				vTmpPass += vPass[i+1];
				vTmpPass += vPass[i+2];
			}
			
			vValor = Integer.parseInt(vTmpUser) + Integer.parseInt(vTmpPass); 
			
			if ( vValor < 10 ) {
				vCrypto += "00" + vValor;
			} else {
				if ( vValor < 100 ) {
					vCrypto += "0" + vValor;
				} else {
					vCrypto += vValor;
				}
			}
		}

		return vCrypto;
	}

}
