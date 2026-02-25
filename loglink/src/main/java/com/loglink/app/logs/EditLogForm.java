package com.loglink.app.logs;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.loglink.app.ChildPageForm;
import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;
import com.loglinkJpa.model.jpa.User;

/**
 * Form for LogController functionalities
 * @author rdiaz
 *
 */
@Named
@ViewScoped
public class EditLogForm extends ChildPageForm<LogController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of current users in the same group to assign this log to
	 */
	private OptionSelection<User, String> listAssigTo;
	
	/**
	 * Log Reference Number
	 */
	private String refNumber;
	
	/**
	 * List of modules
	 */
	private OptionSelection<Module, String> listModules;
	
	/**
	 * Log Short Description
	 */
	private String shortDescription;
	
	/**
	 * List of Log Types
	 */
	private OptionSelection<LogType, String> listLogTypes;	
	
	/**
	 * List of customers
	 */
	private OptionSelection<Customer, String> listCustomers;
	
	/**
	 * Log description
	 */
	private String descriptionFileName;
	
	/**
	 * Description
	 */
	private String descriptionContent;

	public OptionSelection<User, String> getListAssigTo() {
		return listAssigTo;
	}

	public void setListAssigTo(OptionSelection<User, String> listAssigTo) {
		this.listAssigTo = listAssigTo;
	}

	public String getRefNumber() {
		return refNumber;
	}

	public void setRefNumber(String refNumber) {
		this.refNumber = refNumber;
	}

	public OptionSelection<Module, String> getListModules() {
		return listModules;
	}

	public void setListModules(OptionSelection<Module, String> listModules) {
		this.listModules = listModules;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public OptionSelection<LogType, String> getListLogTypes() {
		return listLogTypes;
	}

	public void setListLogTypes(OptionSelection<LogType, String> listLogTypes) {
		this.listLogTypes = listLogTypes;
	}

	public OptionSelection<Customer, String> getListCustomers() {
		return listCustomers;
	}

	public void setListCustomers(OptionSelection<Customer, String> listCustomers) {
		this.listCustomers = listCustomers;
	}

	public String getDescriptionFileName() {
		return descriptionFileName;
	}

	public void setDescriptionFileName(String descriptionFileName) {
		this.descriptionFileName = descriptionFileName;
	}

	public String getDescriptionContent() {
		return descriptionContent;
	}

	public void setDescriptionContent(String descriptionContent) {
		this.descriptionContent = descriptionContent;
	}
}
