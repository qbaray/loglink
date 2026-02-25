package com.loglink.interfaces;

/**
 * Interface for transactional classes.
 * Those which will save, update tables
 * @author Ray-Lptp
 *
 */
public interface TransactionalController<T> {
	void save();	
	
	T createModelObject() throws Exception;
}
