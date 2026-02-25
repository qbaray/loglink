package com.loglink.app.beans;

import com.loglinkJpa.model.jpa.Customer;
import com.loglinkJpa.model.jpa.LogType;
import com.loglinkJpa.model.jpa.Module;

/**
 * Value object representing which log statuses have been selected to display
 * @author Ray-Lptp
 *
 */
public class LogStatusDisplayBean {
	
	public LogStatusDisplayBean(boolean open, boolean hold, boolean testing, boolean closed, Customer customer, Module module, LogType logType){
		this.open = open;
		this.hold = hold;
		this.testing = testing;
		this.closed = closed;
		this.customer =customer;
		this.module = module;
		this.logType = logType;
	}

	private boolean open;
	
	private boolean hold;
	
	private boolean testing;
	
	private boolean closed;
	
	private Customer customer;
	
	private Module module;
	
	private LogType logType;

	public boolean isOpen() {
		return open;
	}

	public void setOpen(boolean open) {
		this.open = open;
	}

	public boolean isHold() {
		return hold;
	}

	public void setHold(boolean hold) {
		this.hold = hold;
	}

	public boolean isTesting() {
		return testing;
	}

	public void setTesting(boolean testing) {
		this.testing = testing;
	}

	public boolean isClosed() {
		return closed;
	}

	public void setClosed(boolean closed) {
		this.closed = closed;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Module getModule() {
		return module;
	}

	public void setModule(Module module) {
		this.module = module;
	}

	public LogType getLogType() {
		return logType;
	}

	public void setLogType(LogType logType) {
		this.logType = logType;
	}		
}
