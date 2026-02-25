package com.loglink.converters;

import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.jpa.Module;

@FacesConverter("moduleConverter")
public class ModuleConverter extends AbstractEntityConverter<Module, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
