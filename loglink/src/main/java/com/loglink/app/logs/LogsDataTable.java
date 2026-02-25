package com.loglink.app.logs;

import java.util.Collections;
import java.util.Comparator;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.AbstractAppDataTable;
import com.loglinkJpa.model.jpa.Log;

/**
 * Data Table implementation for Logs
 * @author Ray-Lptp
 *
 */
@Named
@ViewScoped
public class LogsDataTable extends AbstractAppDataTable<Log>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Sort List of Values by Last Modified date descending
	 */
	public void sortByLastModified(){
		Comparator<Log> comparator = new Comparator<Log>() {
		    @Override
		    public int compare(Log left, Log right) {
		        return right.getLastModified().compareTo(left.getLastModified());
		    }
		};
		
		Collections.sort(this.values, comparator);
	}


}
