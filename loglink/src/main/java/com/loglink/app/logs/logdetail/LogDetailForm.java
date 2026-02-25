package com.loglink.app.logs.logdetail;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form class for @{LogDetailController} functionalities
 * @author Ray
 *
 */
@Named
@ViewScoped
public class LogDetailForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Flag to determine whether objects have been loaded
	 */
	private boolean objectsLoaded;
	
	/**
	 * Flag to determine whether notes have been loaded
	 */
	private boolean notesLoaded;
	
	/**
	 * Flag to determine whether attachments have been loaded
	 */
	private boolean attachmentsLoaded;
	
	/**
	 * Flag to determine whether work time has been already loaded
	 */
	private boolean workTimeLoaded;
	
	/**
	 * Tab View active index
	 */
	private int tabActiveIndex;

	public boolean isObjectsLoaded() {
		return objectsLoaded;
	}

	public void setObjectsLoaded(boolean objectsLoaded) {
		this.objectsLoaded = objectsLoaded;
	}

	public boolean isNotesLoaded() {
		return notesLoaded;
	}

	public void setNotesLoaded(boolean notesLoaded) {
		this.notesLoaded = notesLoaded;
	}
	
	public int getTabActiveIndex() {
		return tabActiveIndex;
	}

	public void setTabActiveIndex(int tabActiveIndex) {
		this.tabActiveIndex = tabActiveIndex;
	}

	public boolean isAttachmentsLoaded() {
		return attachmentsLoaded;
	}

	public void setAttachmentsLoaded(boolean attachmentsLoaded) {
		this.attachmentsLoaded = attachmentsLoaded;
	}

	public boolean isWorkTimeLoaded() {
		return workTimeLoaded;
	}

	public void setWorkTimeLoaded(boolean workTimeLoaded) {
		this.workTimeLoaded = workTimeLoaded;
	}			
}
