package com.loglink.enums;

/**
 * Enumeration containing valid image extensions
 * @author Ray
 *
 */
public enum DocumentExtension {

	PNG("PNG", true, null),
	JPG("JPG", true, null),
	GIF("GIF", true, null),
	PDF("PDF",false, "pdf.jpg"),
	DOC("DOC",false, "msword.jpg"),
	DOCX("DOCX",false, "msword.jpg"),
	XLS("XLS",false, "msexcel.png"),
	XLSX("XLSX",false, "msexcel.png"),
	TXT("TXT",false, "txt.jpg"),
	SQL("SQL",false, "sql.png"),
	EDI("EDI",false, "edi.jpg"),
	CSV("CSV",false, "msexcel.png"),
	PPT("PPT",false, "pptx.png"),
	PPTX("PPTX",false, "pptx.png");
	
	private DocumentExtension(String value, boolean image, String sourceFileName){
		this.value = value;
		this.image = image;
		this.sourceFileName = sourceFileName;
	}
	
	/**
	 * Value enumerated
	 */
	private String value;
	
	/**
	 * Flag to determine whether the extension represents an image
	 */
	private boolean image;
	
	/**
	 * File name to non-image files
	 */	
	private String sourceFileName;
	
	public String getValue(){
		return this.value;
	}
	
	public String getSourceFileName(){
		return this.sourceFileName;
	}
	
	/**
	 * Determine whether the passed extension is valid 
	 * according to enumeration values
	 * @param fileExt
	 * @return
	 */
	public static boolean isKnownImage(String fileExt){
		for(DocumentExtension vExt: values()){
			if(vExt.image && vExt.value.equalsIgnoreCase(fileExt)){
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Determine whether the file extension is
	 * a known extension
	 * @param fileExt
	 */
	public static DocumentExtension getKnownExtension(String fileExt){		
		for(DocumentExtension vExt: values()){
			if(vExt.value.equalsIgnoreCase(fileExt)){
				return vExt;
			}
		}
		return null;
	}
}
