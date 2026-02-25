package com.loglink.converters;

import java.io.Serializable;

import javax.ejb.Stateless;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.inject.Inject;
import javax.persistence.EntityManager;

import com.common.service.UtilService;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;
/**
 * Abstract Converter
 * @author Rainier Diaz
 *
 * @param <T> Model
 * @param <U> Id type
 */
@Stateless
public abstract class AbstractEntityConverter<T, U> implements Converter, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EntityManager entityManager;
	
	@Override
	public Object getAsObject(FacesContext arg0, UIComponent arg1, String arg2) {
		if(arg2!=null && !arg2.trim().isEmpty()){
			try{
				T transCateg = findById(arg2);
				return transCateg;
			}catch(Exception e){
				e.printStackTrace();
				return null;
			}
		}else{
			return null;
		}
	}	

	@SuppressWarnings("unchecked")
	@Override
	public String getAsString(FacesContext arg0, UIComponent arg1, Object arg2) {
		if(arg2!=null){
			return ((ModelAbstract<T>)arg2).getId();
		}else{
			return null;
		}
	}
	
	@SuppressWarnings("unchecked")
	private T findById(String id) throws Exception{
		UtilService utilService = new UtilService();
		Class<T> clazz = (Class<T>) utilService.getParametrizedClassType(this.getClass(), 0);
		
		T obj = entityManager.find(clazz, id);
		
		if(obj!=null){
			((ModelAbstract<T>)obj).prepareOriginal();
		}
		
		return obj;
	}
}
