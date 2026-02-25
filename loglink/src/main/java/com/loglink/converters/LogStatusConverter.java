package com.loglink.converters;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.enums.LogStatus;

@FacesConverter("logStatusConverter")
public class LogStatusConverter extends AbstractEnumConverter<LogStatus> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
		return find(arg2);
	}

	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
		return ((LogStatus)arg2).getValue();
	}

	@Override
	protected LogStatus find(String key){
		for(LogStatus logStatus: LogStatus.values()){
			if(logStatus.getValue().equals(key)){
				return logStatus;
			}
		}
		
		return null;
	}

}
