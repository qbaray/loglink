package com.loglink.converters;

import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.jpa.LogType;

@FacesConverter("logTypeConverter")
public class LogTypeConverter extends AbstractEntityConverter<LogType, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
