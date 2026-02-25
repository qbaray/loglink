package com.loglink.app.components;

import javax.faces.component.FacesComponent;
import javax.faces.context.FacesContext;

import com.common.component.AbstractComponent;

@FacesComponent("clientTimeComponent")
public class ClientTimeComponent  extends AbstractComponent{

	public void updateValue(){
		String v = FacesContext.getCurrentInstance().
				getExternalContext().getRequestParameterMap().get(this.getClientId() + ":clientTime");
		
		setCompomentPropertyValue("value", v, String.class);
	}
}
