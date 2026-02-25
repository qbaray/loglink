package com.loglink.converters;

import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.jpa.Log;

@FacesConverter("logConverter")
public class LogConverter extends AbstractEntityConverter<Log, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
