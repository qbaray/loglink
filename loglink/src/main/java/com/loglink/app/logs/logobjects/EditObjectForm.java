package com.loglink.app.logs.logobjects;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form class for Edit Object fields
 * @author Ray
 *
 */
@Named
@ViewScoped
public class EditObjectForm extends PageForm{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String objectName;
	
	private String objectNotes;
	
	/**
	 * Index being editing
	 */
	private int editIndex;

	public String getObjectName() {
		return objectName;
	}

	public void setObjectName(String objectName) {
		this.objectName = objectName;
	}

	public String getObjectNotes() {
		return objectNotes;
	}

	public void setObjectNotes(String objectNotes) {
		this.objectNotes = objectNotes;
	}

	public int getEditIndex() {
		return editIndex;
	}

	public void setEditIndex(int editIndex) {
		this.editIndex = editIndex;
	}	
}
