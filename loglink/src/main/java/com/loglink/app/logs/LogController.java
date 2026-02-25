package com.loglink.app.logs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.DateTimeService;
import com.common.service.UtilService;
import com.loglink.app.PageController;
import com.loglink.app.beans.LogStatusDisplayBean;
import com.common.standard.OptionSelection;
import com.loglink.app.logs.filter.LogFilterForm;
import com.loglink.app.logs.logdetail.LogDetailForm;
import com.loglink.enums.LogDescriptionEditorStyle;
import com.loglink.enums.SessionValue;
import com.loglink.producers.UserProducer;
import com.loglink.repositories.CustomerRepository;
import com.loglink.repositories.LogNoteRepository;
import com.loglink.repositories.LogRepository;
import com.loglink.repositories.LogTypeRepository;
import com.loglink.repositories.ModuleRepository;
import com.loglink.repositories.WorkLogRepository;
import com.loglink.services.MessageService;
import com.loglink.session.AppSession;
import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.LogNote;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;
import com.loglinkJpa.model.jpa.User;
import com.loglinkJpa.model.jpa.WorkLog;

/**
 * Controller class for Logs functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogController extends PageController{

	@Inject
	private LogForm logForm;
	
	@Inject
	private LogRepository logRepository;
	
	@Inject
	private LogsDataTable logsDataTable;
	
	@Inject
	private DateTimeService dateTimeService;	
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private WorkLogRepository workLogRepository;
	
	@Inject
	private CustomerRepository customerRepository;
	
	@Inject
	private ModuleRepository moduleRepository;
	
	@Inject
	private LogTypeRepository logTypeRepository;		
	
	@Inject
	private LogDetailForm logDetailForm;
	
	@Inject
	private EditLogForm editLogForm;
	
	@Inject
	private UserProducer userProducer;
	
	@Inject
	private LogFilterForm logFilterForm;
	
	/**
	 * Delete after descriptions and notes have been copied over
	 */
	@Inject
	private AppSession appSession;
	
	/**
	 * Delete after descriptions and notes have been copied over
	 */
	@Inject
	private LogNoteRepository logNoteRepository;
	
	@Override
	public void initializeForm() {
		if(logForm.isInitialized()){
			return;
		}
		
		if(!checkUserLoggedin()){
			return;
		}				
		
		logForm.setViewOpen(true);
		logForm.setViewClosed(false);
		logForm.setViewTesting(false);
		logForm.setViewHold(false);
		logForm.setSelectedLog(null);
		logForm.setDisplaySelectedLogPanel(false);
		
		logForm.setLogStatus(new  OptionSelection<LogStatus, String>());
		
		for(LogStatus logStatus: LogStatus.values()){
			logForm.getLogStatus().addOption(logStatus, logStatus.getValue());
		}		
		
		try{
			WorkLog workLog = workLogRepository.findWorking();
			logForm.setWorkingLog(workLog!=null?workLog.getLog():null);
			if(logForm.getWorkingLog()!=null){
				logForm.setSelectedLog(logForm.getWorkingLog());
				logForm.getSelectedLog().setWorking(true);
				loadDetails();
			}
			logForm.setLogDescriptionEditorClass(LogDescriptionEditorStyle.CLASSNOCONTROLS);
			
			logFilterForm.setFilterCustomers(customerRepository.findAll());
			logFilterForm.setSelectedFilterCustomer(null);
			logFilterForm.setFilterModules(moduleRepository.findAll());
			logFilterForm.setSelectedFilterModule(null);
			logFilterForm.setFilterTypes(logTypeRepository.findAll());
			logFilterForm.setSelectedFilterType(null);
			
			refresh();			
			logForm.setInitialized(true);
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}		
	}

	@Override
	public void refresh() {
		LogStatusDisplayBean logStatusDisplay = 
				new LogStatusDisplayBean(logForm.isViewOpen(),
										 logForm.isViewHold(),
										 logForm.isViewTesting(),
										 logForm.isViewClosed(),
										 logFilterForm.getSelectedFilterCustomer(),
										 logFilterForm.getSelectedFilterModule(),
										 logFilterForm.getSelectedFilterType());
		
		try{
		
			logsDataTable.setValues(logRepository.findByStatus(logStatusDisplay));
			
			if(logForm.getWorkingLog()!=null){
				int workingIndex = -1;
				for(int i=0; i<logsDataTable.getValues().size(); i++){
					if(logsDataTable.getValues().get(i).equals(logForm.getWorkingLog())){
						workingIndex = i;
						break;
					}
				}
				
				if(workingIndex >= 0){
					logsDataTable.getValues().remove(workingIndex);
				}
			}
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Calculate how many days a log has been open
	 * @param dateOpen
	 * @return
	 */
	public int resolveDatysOpen(Date dateOpen){		
		try{
			return dateTimeService.daysBetweenDates(dateOpen, appSession.getClientDateTime().toDate());
		}catch(Exception e){
			messageService.addErrorMessage(e);
			return -999;
		}
	}			
	
	/**
	 * Resolve Title of Open Logs Panel
	 * @return
	 */
	public String getPanelOpenTitle(){
		String panelTitle = "";
		
		if(logForm.isViewOpen()){
			panelTitle = LogStatus.OPEN.getValue();
		}
		
		if(logForm.isViewHold()){
			if(!panelTitle.isEmpty()){
				panelTitle += " / ";
			}
			panelTitle += LogStatus.HOLD.getValue();
		}
		
		if(logForm.isViewTesting()){
			if(!panelTitle.isEmpty()){
				panelTitle += " / ";
			}
			panelTitle += LogStatus.TESTING.getValue();
		}
		
		if(logForm.isViewClosed()){
			if(!panelTitle.isEmpty()){
				panelTitle += " / ";
			}
			panelTitle += LogStatus.CLOSED.getValue();
		}		
		
		return panelTitle;
	}
	
	public void test(){
		
	}
	
	/**
	 * Invoked when selected log starts
	 */
	public void onStartSelected(){
		try{
			if(logForm.getWorkingLog()!=null){
				logsDataTable.getValues().add(logForm.getWorkingLog());
				workLogRepository.registerTimeStopped();
				logRepository.setupOpenTime(logForm.getWorkingLog());
				logRepository.update(logForm.getWorkingLog());
			}
			
			logForm.getSelectedLog().setWorking(true);
			logForm.setWorkingLog(logForm.getSelectedLog());
			logsDataTable.getValues().remove(logForm.getSelectedLog());
			workLogRepository.registerTimeStarted(logForm.getWorkingLog());		
						
			if(logForm.getWorkingLog().getStatus()!=LogStatus.OPEN){
				logForm.getWorkingLog().setStatus(LogStatus.OPEN);								
			}						
			
			logRepository.update(logForm.getWorkingLog());
			
			logForm.setSelectedLog(logForm.getWorkingLog());
			loadDetails();
			logForm.setDisplaySelectedLogPanel(false);
			
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Invoked when log starts
	 */
	public void onStart(int index){				
		try{
			if(logForm.getWorkingLog()!=null){
				logsDataTable.getValues().add(logForm.getWorkingLog());				
				workLogRepository.registerTimeStopped();
				logRepository.setupOpenTime(logForm.getWorkingLog());
			}
			
			logForm.setWorkingLog(logsDataTable.getValues().get(index));
			logsDataTable.getValues().remove(index);
			workLogRepository.registerTimeStarted(logForm.getWorkingLog());						
			
			if(logForm.getWorkingLog().getStatus()!=LogStatus.OPEN){
				logForm.getWorkingLog().setStatus(LogStatus.OPEN);								
			}						
			
			logRepository.update(logForm.getWorkingLog());
			
			logForm.setSelectedLog(logForm.getWorkingLog());
			logForm.getSelectedLog().setWorking(true);
			loadDetails();
			logForm.setDisplaySelectedLogPanel(false);
			
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Invoked when Log stops
	 */
	public void onStop(){
		try{
			workLogRepository.registerTimeStopped();
			logForm.getWorkingLog().setWorking(false);
			logRepository.setupOpenTime(logForm.getWorkingLog());
			logsDataTable.getValues().add(logForm.getWorkingLog());
			logsDataTable.sortByLastModified();
			if(Objects.equals(logForm.getWorkingLog(), logForm.getSelectedLog())){
				logForm.setSelectedLog(null);
			}
			
			logRepository.update(logForm.getWorkingLog());
			
			logForm.setWorkingLog(null);			
			loadDetails();
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Set the selected log passing the Log
	 * @param log
	 * @throws Exception 
	 */
	public void setTheSelectedLog(Log log) throws Exception{
		logForm.setSelectedLog(log);
		loadDetails();
	}
	
	/**
	 * Set selected log
	 * @throws Exception 
	 */
	public void loadDetails(int index) throws Exception{
		logForm.setSelectedLog(logsDataTable.getValues().get(index));
		logForm.getSelectedLog().setWorking(false);
		loadDetails();
	}
	
	/**
	 * Load Details of selected's parent log
	 * @throws Exception 
	 */
	public void loadSelectedParentDetails() throws Exception{	
		Log newSelected = logForm.getSelectedLog().getParentLog();
		newSelected.setParentLog(logRepository.getParentLog(newSelected));		
		logForm.setSelectedLog(newSelected);		
		loadDetails();
	}
	
	/**
	 * Set selected log
	 * @throws Exception 
	 */
	public void loadWorkingDetails() throws Exception{
		logForm.setSelectedLog(logForm.getWorkingLog());
		loadDetails();
	}
	
	/**
	 * Load Details of selected log
	 * @throws Exception 
	 */
	public void loadDetails() throws Exception{
		if(logForm.getSelectedLog()!=null){
			logForm.setCustomers(new OptionSelection<Customer, String>());
			logForm.getCustomers().addList(customerRepository.findAll(), "customer");
			logForm.getCustomers().setSelectedValue(logForm.getSelectedLog().getCustomer());
			
			logForm.setModules(new OptionSelection<Module, String>());
			logForm.getModules().addList(moduleRepository.findAll(), "module");
			logForm.getModules().setSelectedValue(logForm.getSelectedLog().getModule());
			
			logForm.setLogTypes(new OptionSelection<LogType, String>());
			logForm.getLogTypes().addList(logTypeRepository.findAll(), "logType");
			logForm.getLogTypes().setSelectedValue(logForm.getSelectedLog().getLogType());
			
			logForm.getLogStatus().setSelectedValue(logForm.getSelectedLog().getStatus());					
			
			logDetailForm.setTabActiveIndex(0);
			logDetailForm.setObjectsLoaded(false);
			logDetailForm.setNotesLoaded(false);
			logDetailForm.setAttachmentsLoaded(false);
			logDetailForm.setWorkTimeLoaded(false);
						
			logForm.getSelectedLog().setChildrenLogs(logRepository.findAllChildren(logForm.getSelectedLog()));
			UtilService utilService = new UtilService();
			logForm.getSelectedLog().setDescriptionContent(utilService.readTextFileContent(logRepository.getLogDescriptionFileName(logForm.getSelectedLog()), false));
			
			if(Objects.equals(logForm.getSelectedLog(), logForm.getWorkingLog())){
				logForm.setDisplaySelectedLogPanel(false);
			}else{
				logForm.setDisplaySelectedLogPanel(true);
			}			
			
			logForm.setLogDescriptionEditorClass(LogDescriptionEditorStyle.CLASSNOCONTROLS);
		}
	}
	
	/**
	 * Get a list of Log Status except current one
	 * @param currentStatus
	 * @return
	 */
	public List<LogStatus> resolveLogStatusChange(LogStatus currentStatus){
		List<LogStatus> lStatus = new ArrayList<>();
		
		for(LogStatus lgStatus: LogStatus.values()){
			if(!lgStatus.equals(currentStatus)){
				lStatus.add(lgStatus);
			}
		}
		
		return lStatus;
	}
	
	/**
	 * Invoked when a different status is picked for a log
	 */
	public void changeLogStatus(Log log, LogStatus newStatus){						
		try{
			logRepository.setupOpenTime(log);
			
			if(log.getOpenTimeHHMMSS()!=null){
				throw new Exception("Log has open time. Please close all open working time before changeing its status");
			}
			
			log.setStatus(newStatus);
			
			if(Objects.equals(log, logForm.getWorkingLog())){
				throw new Exception("Cannot change status of a working Log. Please stop this log before changing its status");
			}
			
			logRepository.update(log);
			
			if(log.equals(logForm.getSelectedLog())){
				logForm.getSelectedLog().setStatus(log.getStatus());
				logForm.getLogStatus().setSelectedValue(log.getStatus());
			}
			
			refresh();
			messageService.addInfoMessage("Log Status has been successfully changed");
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}	
	
	/**
	 * 
	 */
	public void onNewLog(){
		try{
			editLogForm.setParentController(this);
			
			editLogForm.setListAssigTo(new OptionSelection<User, String>());	
			editLogForm.getListAssigTo().addOption(userProducer.getLoggedUser(), userProducer.getLoggedUser().getFullName());
			editLogForm.getListAssigTo().setSelectedValue(userProducer.getLoggedUser());
			
			editLogForm.setRefNumber("");
			
			editLogForm.setListModules(new OptionSelection<Module, String>());
			editLogForm.getListModules().addList(moduleRepository.findAll(), "module");
			
			editLogForm.setShortDescription("");
			
			editLogForm.setListLogTypes(new OptionSelection<LogType, String>());
			editLogForm.getListLogTypes().addList(logTypeRepository.findAll(), "logType");
			
			editLogForm.setListCustomers(new OptionSelection<Customer, String>());
			editLogForm.getListCustomers().addList(customerRepository.findAll(), "customer");
			
			editLogForm.setDescriptionFileName("");
			editLogForm.setDescriptionContent("");
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Delete after descriptions and notes have been copied
	 */
	public void copyDescsNotes(){
		try{
			List<Log> listLogs = logRepository.findAllLogs();
						
			for(Log log: listLogs){			
				String descFilePath = logRepository.getLogDescriptionFileNameDeletAfterCopying(log);
				logRepository.copyToDescriptionFileDeleteAfterCopiedAll(descFilePath, log);
				//log.setDescriptionFileName(new File(descFilePath).getName());
				//logRepository.update(log);
			}
			
			List<LogNote> listNotes = logNoteRepository.findAllAll();
			
			for(LogNote note: listNotes){
				String noteFilePath = logNoteRepository.getLogNoteFileNameDeleteAfterCopying(note);
				logNoteRepository.copyToLogNoteFileDeleteAfterCopiedAll(noteFilePath, note);
				//note.setNoteFileName(new File(noteFilePath).getName());
				//logNoteRepository.update(note);
			}
			
			logForm.setTextCopyDescNotes("Done. Copied " + listLogs.size() + " descriptions and " + listNotes.size() + " notes");
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}		
	}
	
	/**
	 * Generate and open HTML file
	 * Used to maximize notes and log description
	 * @param content
	 */
	public void generateHTMLToOpen(String content){
		String fileContent = "<HTML>";
		fileContent += "<BODY>";
		fileContent += content;
		fileContent += "</BODY>";
		fileContent += "</HTML>";
		
		String tempFile = appSession.getCurrentTempUserDir();
		
		if(!tempFile.endsWith("/")){
			tempFile += "/";
		}
		
		tempFile += "maxtext.html";
		UtilService utilService = new UtilService();
		try{
			utilService.copyTextToFile(tempFile, fileContent, true);
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Resolve the URL path to the generated HTML file
	 */
	public String resolveURLHTMLFile(){
		String tempDir = SessionValue.TEMPDIRNAME.getValue() + "/" + userProducer.getLoggedUser().getId() + "/maxtext.html";
		return tempDir;
	}		
}
