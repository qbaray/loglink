package com.loglink.converters;

import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.jpa.User;

@FacesConverter("userConverter")
public class UserConverter  extends AbstractEntityConverter<User, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
