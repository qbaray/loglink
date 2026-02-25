package com.loglink.app;

public class ChildPageForm<T> extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * Controller which displays this dialog
	 */
	protected T parentController;

	public T getParentController() {
		return parentController;
	}

	public void setParentController(T parentController) {
		this.parentController = parentController;
	}
	
}
