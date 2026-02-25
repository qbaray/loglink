package com.loglink.app.login;

import java.io.File;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.loglink.enums.AppUrl;
import com.loglink.enums.SessionValue;
import com.loglink.producers.UserProducer;
import com.loglink.repositories.AppSettingRepository;
import com.loglink.repositories.UserRepository;
import com.loglink.repositories.WorkLogRepository;
import com.loglink.services.MessageService;
import com.loglink.session.AppSession;

/**
 * Controller class for log in functionality
 * @author Ray-Lptp
 *
 */
@Named
@RequestScoped
public class LoginController{

	@Inject
	private MessageService messageService;
	
	@Inject
	private LoginForm loginForm;
	
	@Inject
	private UserRepository userRespository;
	
	@Inject
	private UserProducer userProducer;
	
	@Inject
	private WorkLogRepository workLogRepository;
	
	@Inject
	private AppSession appSession;
	
	@Inject
	private AppSettingRepository appSettingRepository;
	
	@Inject
	private UtilService utilService;
	
	/**
	 * Invoked when login button is clicked
	 */
	public void login(){
		try{
			userRespository.validateUser(loginForm.getUserName(), loginForm.getPassword());	
			preLogin();			
			utilService.redirectToURL(AppUrl.LOGS.getUrl());
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Pre login tasks
	 */
	private void preLogin() throws Exception{
		appSession.setCurrentLogsDocsDir(null);
		appSession.setAppSettings(appSettingRepository.findAll());
		UtilService utilService = new UtilService();
		String currDir = utilService.getCurrentDirectory();
		String tempLogDocsDir = currDir + SessionValue.TEMPDIRNAME.getValue() + "/" + SessionValue.LOGDOCSTEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId();
		File dTempLogDocsDir = new File(tempLogDocsDir);
		if(!dTempLogDocsDir.exists()){
			if(!dTempLogDocsDir.mkdirs()){
				throw new Exception("Could not create log documents temporary directory");
			}
		}				
		
		String tempDir = currDir + SessionValue.TEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId();
		File dTempDir = new File(tempDir);
		if(!dTempDir.exists()){
			if(!dTempDir.mkdirs()){
				throw new Exception("Could not create user temporary directory");
			}
		}	
		
		appSession.setCurrentLogsDocsDir(tempLogDocsDir);
		appSession.setCurrentTempUserDir(tempDir);
	}
	
	/**
	 * Execute Logout procedures
	 */
	public void logout() {	 			
		try{
			utilService.emptyDirectory(appSession.getCurrentLogsDocsDir());
			utilService.emptyDirectory(appSession.getCurrentTempUserDir());
		}catch(Exception ex){
			
		}
		
		try{						
			appSession.setCurrentLogsDocsDir(null);
			workLogRepository.registerTimeStopped();
			userProducer.setLoggedUser(null);
			utilService.redirectToURL(AppUrl.USER_LOGIN.getUrl());
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
}
