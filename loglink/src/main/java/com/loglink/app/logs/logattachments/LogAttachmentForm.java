package com.loglink.app.logs.logattachments;

import javax.faces.view.ViewScoped;
import javax.inject.Named;

import org.primefaces.model.UploadedFile;

import com.loglink.app.PageForm;

@Named
@ViewScoped
public class LogAttachmentForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String outputLabelText;
	
	private UploadedFile uploadFile;

	public String getOutputLabelText() {
		return outputLabelText;
	}

	public void setOutputLabelText(String outputLabelText) {
		this.outputLabelText = outputLabelText;
	}

	public UploadedFile getUploadFile() {
		return uploadFile;
	}

	public void setUploadFile(UploadedFile uploadFile) {
		this.uploadFile = uploadFile;
	}

}
