package com.loglink.enums;

public enum DataTableSettings {
	
	START_ROWS("10"),
	ROWS_PER_PAGE_TEMPLATE("10,20,40"),
	PAGINATOR_TEMPLATE("{CurrentPageReport}  {FirstPageLink} {PreviousPageLink} {PageLinks} {NextPageLink} {LastPageLink} {RowsPerPageDropdown}");
	
	private DataTableSettings(String value){
		this.value = value;
	}
	
	private String value;
	
	public String getValue(){
		return this.value;
	}
}
