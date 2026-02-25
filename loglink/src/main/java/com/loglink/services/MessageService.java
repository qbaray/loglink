package com.loglink.services;

import javax.ejb.Stateless;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

/**
 * Service to display messages to the user
 * @author Ray
 *
 */
@Stateless
public class MessageService {
	
	/*Page messages*/
	public void addInfoMessage(String message){
		addInfoMessage("", message);
	}	
	
	public void addInfoMessage(String title, String message){
		addMessage("appMessages", FacesMessage.SEVERITY_INFO, title, message);
	}		
	
	public void addErrorMessage(Exception e){
		addErrorMessage("", e);
	}	
	
	public void addErrorMessage(String title, Exception e){
		e.printStackTrace();
		String message = (e.getMessage()!=null && !e.getMessage().isEmpty()?e.getMessage():e.toString());
		addErrorMessage(title, message);
	}	
	
	public void addErrorMessage(String message){
		addErrorMessage("", message);
	}	
	
	public void addErrorMessage(String title, String message){
		addMessage("appMessages", FacesMessage.SEVERITY_ERROR, title, message);		
	}	
	
	/*Dialog Messages*/
	public void addDlgInfoMessage(String message){
		addDlgInfoMessage("", message);
	}	
	
	public void addDlgInfoMessage(String title, String message){
		addMessage("dlgMessages", FacesMessage.SEVERITY_INFO, title, message);
	}		
	
	public void addDlgErrorMessage(Exception e){
		addDlgErrorMessage("", e);
	}	
	
	public void addDlgErrorMessage(String title, Exception e){
		e.printStackTrace();
		String message = (e.getMessage()!=null && !e.getMessage().isEmpty()?e.getMessage():e.toString());
		addDlgErrorMessage(title, message);
	}	
	
	public void addDlgErrorMessage(String message){
		addDlgErrorMessage("", message);
	}	
	
	public void addDlgErrorMessage(String title, String message){
		addMessage("dlgMessages", FacesMessage.SEVERITY_ERROR, title, message);		
	}	
	
	private void addMessage(String messageId, FacesMessage.Severity serverity, String title, String message){
		FacesContext.getCurrentInstance().addMessage(messageId, new FacesMessage(serverity, title, message));		
	}		
	
	
}
