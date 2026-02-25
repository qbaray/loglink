package com.loglink.app.logs.filter;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.loglink.app.logs.LogController;
import com.loglink.app.logs.LogForm;
import com.loglink.repositories.LogRepository;
import com.loglink.services.MessageService;
import com.loglink.services.RequestService;
import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;

/**
 * Controller class for Log Filter functionalities
 * @author Ray
 *
 */
@Named
@RequestScoped
public class LogFilterController {

	@Inject
	private LogRepository logRepository;
	
	@Inject
	private LogsFilterDataTable logsFilterDataTable;
	
	@Inject
	private RequestService requestService;
	
	@Inject
	private LogForm logForm;
	
	@Inject
	private MessageService messageService;
	
	@Inject
	private LogController logController;
	
	@Inject
	private LogFilterForm logFilterForm;
	
	/**
	 * Generic function to resolve logs count by status
	 * @param logSTatus
	 * @return
	 */
	private String resolveLogLabelByStatus(LogStatus logSTatus){
		int openCount = logRepository.getCountByStatus(logSTatus);
		return logSTatus.getValue() + " (" + openCount + ")";
	}
	
	/**
	 * Resolve Open Logs check box label
	 * including count
	 * @return
	 */
	public String getOpenLogsLabel(){
		return resolveLogLabelByStatus(LogStatus.OPEN);
	}
	
	/**
	 * Resolve Hold Logs check box label
	 * including count
	 * @return
	 */
	public String getHoldLogsLabel(){
		return resolveLogLabelByStatus(LogStatus.HOLD);
	}
	
	/**
	 * Resolve Test Logs check box label
	 * including count
	 * @return
	 */
	public String getTestLogsLabel(){
		return resolveLogLabelByStatus(LogStatus.TESTING);
	}
	
	/**
	 * Resolve Closed Logs check box label
	 * including count
	 * @return
	 */
	public String getClosedLogsLabel(){
		return resolveLogLabelByStatus(LogStatus.CLOSED);
	}
	
	/**
	 * Invoked when Search Log is clicked
	 */
	public void onSearchLog(){
		try{
			logsFilterDataTable.setValues(logRepository.findAllLogsByUserForSearch());
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * On select searched log clicked
	 */
	public void onSelectSearchedLog(){
		try{
			if(logsFilterDataTable.getSelectedValue()!=null){
				logForm.setSelectedLog(logsFilterDataTable.getSelectedValue());
				logRepository.setupOpenTime(logForm.getSelectedLog());
				logController.loadDetails();
				requestService.sendParamOk(true);
			}else{
				messageService.addErrorMessage("No log has been selected");
				requestService.sendParamOk(false);
			}
		}catch(Exception e){
			messageService.addErrorMessage(e);
		}
	}
	
	/**
	 * Invoked when filter customer changes
	 * @param customer
	 */
	public void onSelectFilterCustomer(Customer customer){
		logFilterForm.setSelectedFilterCustomer(customer);
		logController.refresh();
	}
	
	/**
	 * Invoked when filter module changes
	 * @param customer
	 */
	public void onSelectFilterModule(Module module){
		logFilterForm.setSelectedFilterModule(module);
		logController.refresh();
	}
	
	/**
	 * Invoked when filter type changes
	 * @param customer
	 */
	public void onSelectFilterType(LogType logType){
		logFilterForm.setSelectedFilterType(logType);
		logController.refresh();
	}
}
