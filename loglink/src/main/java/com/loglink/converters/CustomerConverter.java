package com.loglink.converters;

import javax.faces.convert.FacesConverter;

import com.loglinkJpa.model.jpa.Customer;

@FacesConverter("customerConverter")
public class CustomerConverter extends AbstractEntityConverter<Customer, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

}
