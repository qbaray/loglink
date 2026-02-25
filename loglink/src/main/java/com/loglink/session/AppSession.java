package com.loglink.session;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Map;

import javax.enterprise.context.SessionScoped;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

import org.joda.time.DateTime;
import org.primefaces.context.RequestContext;

import com.loglinkJpa.model.enums.AppSettings;

/**
 * Controller for session functionalities
 * @author Ray
 *
 */
@Named
@SessionScoped
public class AppSession implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Application Settings
	 */
	private Map<AppSettings, String> appSettings;

	/**
	 * Current directory to Logs documents for the current user
	 */
	private String currentLogsDocsDir;
	
	/**
	 * Current temporary directory
	 */
	private String currentTempUserDir;
	
	private String clientTime;

	/*Get the client Time*/
	public DateTime getClientDateTime() throws ParseException{
		RequestContext.getCurrentInstance().execute("setClientTime();");
		DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
		return new DateTime(df.parse(this.clientTime));
	}
	
	public String getClientTime() {
		return clientTime;
	}	

	public void setClientTime(String clientTime) {
		this.clientTime = clientTime;
	}	
	
	public Map<AppSettings, String> getAppSettings() {
		return appSettings;
	}

	public void setAppSettings(Map<AppSettings, String> appSettings) {
		this.appSettings = appSettings;
	}

	public String getCurrentLogsDocsDir() {
		return currentLogsDocsDir;
	}

	public void setCurrentLogsDocsDir(String currentLogsDocsDir) {
		this.currentLogsDocsDir = currentLogsDocsDir;
	}		
	
	/**
	 * Keep session alive
	 */
	public void keepUserSessionAlive() {		
	    FacesContext context = FacesContext.getCurrentInstance();
	    HttpServletRequest request = (HttpServletRequest) context.getExternalContext().getRequest();
	    request.getSession();
	}

	public String getCurrentTempUserDir() {
		return currentTempUserDir;
	}

	public void setCurrentTempUserDir(String currentTempUserDir) {
		this.currentTempUserDir = currentTempUserDir;
	}	
}
