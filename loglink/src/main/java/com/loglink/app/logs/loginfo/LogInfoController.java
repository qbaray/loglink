package com.loglink.app.logs.loginfo;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.loglink.app.logs.LogController;
import com.loglink.app.logs.LogForm;
import com.loglink.app.logs.filter.LogsFilterDataTable;
import com.loglink.enums.LogDescriptionEditorStyle;
import com.loglink.interfaces.TransactionalController;
import com.loglink.repositories.LogRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.Log;

/**
 * Controller class for Log Info functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogInfoController implements TransactionalController<Log>{

	@Inject
	private LogForm logForm;
	
	@Inject
	private LogRepository logRepository;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private LogsFilterDataTable logsFilterDataTable;
	
	@Inject
	private RequestService requestService;
	
	@Inject
	private LogController logController;
	
	@Override
	public void save() {
		LogStatus prevStatus = logForm.getSelectedLog().getStatus();
		Log newLog = createModelObject();
		LogStatus currentStatus = newLog.getStatus();						
		
		try{									
			if(!prevStatus.equals(currentStatus)){
				if(logForm.getSelectedLog().isWorking()){
					throw new Exception("Cannot change status of a working Log. Please stop this log before changing its status");
				}
				
				if(logForm.getSelectedLog().getOpenTimeHHMMSS()!=null){
					throw new Exception("Log has open time. Please close all open working time before changeing its status");
				}
			}
			
			logForm.getSelectedLog().setStatus(newLog.getStatus());	
			logRepository.update(newLog);
			UtilService utilService = new UtilService();
			utilService.copyTextToFile(logRepository.getLogDescriptionFileName(newLog), newLog.getDescriptionContent(), true);
			logController.refresh();
			messageService.addInfoMessage("Log has been updated");
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}

	@Override
	public Log createModelObject() {	
		Log newLog = logForm.getSelectedLog().createCopy();
		
		newLog.setCustomer(logForm.getCustomers().getSelectedValue());
		newLog.setModule(logForm.getModules().getSelectedValue());
		newLog.setLogType(logForm.getLogTypes().getSelectedValue());
		newLog.setStatus(logForm.getLogStatus().getSelectedValue());
		newLog.setShortDescription(logForm.getSelectedLog().getShortDescription());
		newLog.setDescriptionFileName(logForm.getSelectedLog().getDescriptionFileName());
		newLog.setDescriptionContent(logForm.getSelectedLog().getDescriptionContent());
		
		return newLog;
	}
	
	/**
	 * Invoked when Select Parent Log is clicked
	 */
	public void onSelectParentLog(){
		try{
			logsFilterDataTable.setValues(logRepository.findAllForParentList(logForm.getSelectedLog()));
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Set the selected parent log to the current selected log
	 */
	public void setNewParentLog(){
		logForm.getSelectedLog().setParentLog(logsFilterDataTable.getSelectedValue());
		try{
			logRepository.update(logForm.getSelectedLog());
			requestService.sendParamOk(true);
		}catch(Exception e){
			requestService.sendParamOk(false);
			messageService.addDlgErrorMessage(e);
		}
	}
	
	/**
	 * Remove parent log from selected log
	 */
	public void removeParentLog(){
		logForm.getSelectedLog().setParentLog(null);
		try{
			logRepository.update(logForm.getSelectedLog());
			requestService.sendParamOk(true);
		}catch(Exception e){			
			requestService.sendParamOk(false);
			messageService.addDlgErrorMessage(e);
		}
	}
	
	/**
	 * Toggle Class for Log Description Editor
	 */
	public void toggleLogDescriptionEditorClass(){
		if(logForm.getLogDescriptionEditorClass().equals(LogDescriptionEditorStyle.CLASSNOCONTROLS)){
			logForm.setLogDescriptionEditorClass(LogDescriptionEditorStyle.CLASSWITHCONTROLS);
		}else{
			logForm.setLogDescriptionEditorClass(LogDescriptionEditorStyle.CLASSNOCONTROLS);
		}
	}
}
