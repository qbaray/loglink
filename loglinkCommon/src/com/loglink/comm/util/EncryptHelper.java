package com.loglink.comm.util;

import com.common.formatteddata.EncryptedData;

public class EncryptHelper extends EncryptedData{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String data;
	
	public static EncryptHelper getInstance() {
		return new EncryptHelper();
	}
	
	public EncryptHelper(){
        this.data="";
    }
    
    public EncryptHelper(String password) {
        this.data = password;
    }
            
    public String getDataDecrypted (){
        return Decrypt(data);
    }
    
    public String getDataDecrypted (final String data){
        return Decrypt(data);
    }
    
    public String getDataEncrypted(final String data){
        return Encrypt(data);
    }
    
    public String getDataEncrypted (){
        return Encrypt(data);
    }
    public void setDataDecrypted(String pass){
        this.data = Decrypt(pass);
    }
    
    public void setDatadEncrypted(String pass){
        this.data = Encrypt(pass);
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
    
    public static String validatePasswords(String pass1, String pass2){
        String okval=null;
        
        if(pass1 == null || pass1.isEmpty() || pass2 == null || pass2.isEmpty()){
            okval = "Password is required";
        }else{
            if(!pass1.equals(pass2)){
                okval = "Passwords must match";
            }
        }
        
        return okval;
    }
    
    @Override
    public String toString(){
        return this.data;
    }    
}
