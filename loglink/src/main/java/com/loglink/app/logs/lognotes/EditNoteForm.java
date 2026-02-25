package com.loglink.app.logs.lognotes;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import com.loglink.app.PageForm;

/**
 * Form class for Edit Notes fields
 * @author Ray
 *
 */
@Named
@ViewScoped
public class EditNoteForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String noteFileName;
	
	private String noteContent;
	
	/**
	 * Index being editing
	 */
	private int editIndex;
	

	public String getNoteFileName() {
		return noteFileName;
	}

	public void setNoteFileName(String noteFileName) {
		this.noteFileName = noteFileName;
	}

	public String getNoteContent() {
		return noteContent;
	}

	public void setNoteContent(String noteContent) {
		this.noteContent = noteContent;
	}

	public int getEditIndex() {
		return editIndex;
	}

	public void setEditIndex(int editIndex) {
		this.editIndex = editIndex;
	}
}
