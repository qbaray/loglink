package com.loglink.app.logs;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;
import com.common.standard.OptionSelection;
import com.loglink.enums.LogDescriptionEditorStyle;
import com.loglinkJpa.model.enums.LogStatus;
import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.Log;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;

/**
 * Form class for @{LogController} functionalities
 * @author Ray
 *
 */
@Named
@ViewScoped
public class LogForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	/**
	 * Title of panel which contains Open/Closed/Rejected logs
	 */
	private String panelOpenTile;
	
	/**
	 * Flag to display Open logs
	 */
	private boolean viewOpen;
	
	/**
	 * Flag to display Closed logs
	 */
	private boolean viewClosed;
	
	/**
	 * Flag to display On Hold logs
	 */
	private boolean viewHold;
	
	/**
	 * Flag to display Cancelled logs
	 */
	private boolean viewTesting;	
	
	/**
	 * Log working now
	 */
	private Log workingLog;
	
	/**
	 * Selected Log to display Details
	 */
	private Log selectedLog;
	
	/**
	 * List of Customers
	 */
	private OptionSelection<Customer, String> customers;
	
	/**
	 * List of Modules
	 */
	private OptionSelection<Module, String> modules;
	
	/**
	 * List of Log Types
	 */
	private OptionSelection<LogType, String> logTypes;
	
	/**
	 * List of Log Status
	 */
	private OptionSelection<LogStatus, String> logStatus;		
	
	/**
	 * Delete after updating descriptions and notes
	 */
	private String textCopyDescNotes;
	
	/**
	 * Flag to determine whether to display the selected log panel
	 */
	private boolean displaySelectedLogPanel;
	
	/**
	 * Class for Log Description Editor
	 */
	private LogDescriptionEditorStyle logDescriptionEditorClass;

	public String getPanelOpenTile() {
		return panelOpenTile;
	}

	public void setPanelOpenTile(String panelOpenTile) {
		this.panelOpenTile = panelOpenTile;
	}

	public boolean isViewOpen() {
		return viewOpen;
	}

	public void setViewOpen(boolean viewOpen) {
		this.viewOpen = viewOpen;
	}

	public boolean isViewClosed() {
		return viewClosed;
	}

	public void setViewClosed(boolean viewClosed) {
		this.viewClosed = viewClosed;
	}

	public boolean isViewTesting() {
		return viewTesting;
	}

	public void setViewTesting(boolean viewTesting) {
		this.viewTesting = viewTesting;
	}

	public boolean isViewHold() {
		return viewHold;
	}

	public void setViewHold(boolean viewHold) {
		this.viewHold = viewHold;
	}

	public Log getWorkingLog() {
		return workingLog;
	}

	public void setWorkingLog(Log workingLog) {
		this.workingLog = workingLog;
	}

	public Log getSelectedLog() {
		return selectedLog;
	}

	public void setSelectedLog(Log selectedLog) {
		this.selectedLog = selectedLog;
	}

	public OptionSelection<Customer, String> getCustomers() {
		return customers;
	}

	public void setCustomers(OptionSelection<Customer, String> customers) {
		this.customers = customers;
	}

	public OptionSelection<Module, String> getModules() {
		return modules;
	}

	public void setModules(OptionSelection<Module, String> modules) {
		this.modules = modules;
	}

	public OptionSelection<LogType, String> getLogTypes() {
		return logTypes;
	}

	public void setLogTypes(OptionSelection<LogType, String> logTypes) {
		this.logTypes = logTypes;
	}

	public OptionSelection<LogStatus, String> getLogStatus() {
		return logStatus;
	}

	public void setLogStatus(OptionSelection<LogStatus, String> logStatus) {
		this.logStatus = logStatus;
	}

	public boolean isDisplaySelectedLogPanel() {
		return displaySelectedLogPanel;
	}

	public void setDisplaySelectedLogPanel(boolean displaySelectedLogPanel) {
		this.displaySelectedLogPanel = displaySelectedLogPanel;
	}

	public String getTextCopyDescNotes() {
		return textCopyDescNotes;
	}

	public void setTextCopyDescNotes(String textCopyDescNotes) {
		this.textCopyDescNotes = textCopyDescNotes;
	}

	public LogDescriptionEditorStyle getLogDescriptionEditorClass() {
		return logDescriptionEditorClass;
	}

	public void setLogDescriptionEditorClass(LogDescriptionEditorStyle logDescriptionEditorClass) {
		this.logDescriptionEditorClass = logDescriptionEditorClass;
	}		
}
