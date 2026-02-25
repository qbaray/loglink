package com.loglink.app.beans;

import java.io.File;

/**
 * Bean representing Log Attachment data
 * @author rdiaz
 *
 */
public class LogAttachmentBean {

	public LogAttachmentBean(File document){
		this.document = document;
		this.filePath = document.getPath();
		this.fileName = document.getName();
		this.displayFileName = document.getName();
		processFileName();		
	}
	
	/**
	 * Process file name and determine right length to display
	 */
	private void processFileName(){
		if(this.displayFileName.length()>MAX_FILENAME_LENGTH){			
			int dotPos = this.displayFileName.lastIndexOf(".");
			int extLength = 0;
			if(dotPos>0){
				extLength = this.displayFileName.substring(dotPos + 1, this.displayFileName.length()).length();
			}
			this.displayFileName = this.displayFileName.substring(0, MAX_FILENAME_LENGTH-extLength-3) + "..." + this.displayFileName.substring(dotPos + 1, this.displayFileName.length());
		}
	}
	
	private final int MAX_FILENAME_LENGTH = 25;
	
	/**
	 * File object to the attached file
	 */
	private File document;
	
	/**
	 * File name. This variable's length will be restricted to
	 * MAX_FILENAME_LENGTH
	 */
	private String displayFileName;
		
	/**
	 * The file name
	 */
	private String fileName;
	
	/**
	 * Complete file path
	 */
	private String filePath;

	public File getDocument() {
		return document;
	}

	public void setDocument(File document) {
		this.document = document;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getDisplayFileName() {
		return displayFileName;
	}

	public void setDisplayFileName(String displayFileName) {
		this.displayFileName = displayFileName;
	}				
}
