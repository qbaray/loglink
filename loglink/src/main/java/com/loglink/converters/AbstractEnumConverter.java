package com.loglink.converters;

import java.io.Serializable;

import javax.faces.convert.Converter;

public abstract class AbstractEnumConverter<T> implements Converter, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected abstract T find(String key);

}
