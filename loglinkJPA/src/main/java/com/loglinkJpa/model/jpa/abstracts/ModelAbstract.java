package com.loglinkJpa.model.jpa.abstracts;

import java.io.Serializable;
import java.util.Random;

import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import org.apache.commons.lang3.SerializationUtils;


/**
 * 
 * @author Rainier Diaz
 *
 * @param <T>
 */
@MappedSuperclass
public abstract class ModelAbstract<T> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ModelAbstract(){
		this.hashCode = generateHashCode();
		initialize();
	}
	
	/**
	 * Method to be overridden if any initialization is required every time an entity instance is created
	 */
	protected void initialize(){}
	
	private int generateHashCode()
    {
        int n = new Random().nextInt(1000);        
        return  (int)(System.currentTimeMillis() + n);
    }
	
	@Id	
	protected String id;
	
	/**
	 * Resets this entity ID
	 */
	public void resetId(){
		this.id = null;
	}
		
	/**
	 * Original copy of this object 
	 */
	@Transient
	protected transient T originalCopy;
	
	/**
	 * Hash Code
	 */
	@Transient
	private transient int hashCode;		
	
	@SuppressWarnings("unchecked")
	public void prepareOriginal(){
		this.originalCopy = (T) SerializationUtils.deserialize(SerializationUtils.serialize(this));
	}
	
	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}	
	
	@Override
	public boolean equals(final Object other) {			
		if(!(other instanceof ModelAbstract)){
			return false;
		}
		return (((ModelAbstract<?>)other).getId()!=null && ((ModelAbstract<?>)other).getId().equals(this.id));
	}

	@Override
	public int hashCode() {
		return this.hashCode;
	}
	
	/**
	 * Method to be implemented
	 * to compare field by field
	 * @param other
	 * @return
	 */
	public boolean sameAs(T other){return false;}

	@SuppressWarnings("unchecked")
	public T createCopy(){
		T obj = (T)SerializationUtils.deserialize(SerializationUtils.serialize(this));
		((ModelAbstract<T>)obj).prepareOriginal();
		return obj;
	}	

	/**
	 * @return the originalCopy
	 */
	public T getOriginalCopy() {
		return originalCopy;
	}
}
