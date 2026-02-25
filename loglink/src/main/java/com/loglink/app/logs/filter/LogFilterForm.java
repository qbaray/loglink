package com.loglink.app.logs.filter;

import java.util.List;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;
import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;

/**
 * Form class for @{LogFilterController} functionalities
 * @author Ray
 *
 */
@Named
@ViewScoped
public class LogFilterForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Flag to determine whether filter panel is open or not
	 */
	private boolean filterPanelOpen;
	
	/**
	 * List of customers to filter
	 */
	private List<Customer> filterCustomers;
	
	/**
	 * The selected customer to filter
	 */
	private Customer selectedFilterCustomer;
	
	/**
	 * List of modules to filter
	 */
	private List<Module> filterModules;
	
	/**
	 * The selected module to filter
	 */
	private Module selectedFilterModule;
	
	/**
	 * List of log types to filter
	 */
	private List<LogType> filterTypes;
	
	/**
	 * The selected log type to filter
	 */
	private LogType selectedFilterType;

	public boolean isFilterPanelOpen() {
		return filterPanelOpen;
	}

	public void setFilterPanelOpen(boolean filterPanelOpen) {
		this.filterPanelOpen = filterPanelOpen;
	}

	public List<Customer> getFilterCustomers() {
		return filterCustomers;
	}

	public void setFilterCustomers(List<Customer> filterCustomers) {
		this.filterCustomers = filterCustomers;
	}

	public Customer getSelectedFilterCustomer() {
		return selectedFilterCustomer;
	}

	public void setSelectedFilterCustomer(Customer selectedFilterCustomer) {
		this.selectedFilterCustomer = selectedFilterCustomer;
	}

	public List<Module> getFilterModules() {
		return filterModules;
	}

	public void setFilterModules(List<Module> filterModules) {
		this.filterModules = filterModules;
	}

	public Module getSelectedFilterModule() {
		return selectedFilterModule;
	}

	public void setSelectedFilterModule(Module selectedFilterModule) {
		this.selectedFilterModule = selectedFilterModule;
	}

	public List<LogType> getFilterTypes() {
		return filterTypes;
	}

	public void setFilterTypes(List<LogType> filterTypes) {
		this.filterTypes = filterTypes;
	}

	public LogType getSelectedFilterType() {
		return selectedFilterType;
	}

	public void setSelectedFilterType(LogType selectedFilterType) {
		this.selectedFilterType = selectedFilterType;
	}		
}
