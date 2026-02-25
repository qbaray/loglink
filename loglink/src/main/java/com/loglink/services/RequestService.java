package com.loglink.services;

import javax.ejb.Stateless;
import javax.inject.Inject;

import org.primefaces.context.RequestContext;

/**
 * Request Service
 * @author Rainier Diaz
 *
 */
@Stateless
public class RequestService {

	/**
	 * Send callback param value
	 * @param value
	 */
	public void sendParamOk(boolean value){		
		RequestContext.getCurrentInstance().addCallbackParam("paramOk", value);
	}
}
