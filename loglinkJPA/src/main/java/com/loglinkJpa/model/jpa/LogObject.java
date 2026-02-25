package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=LogObject.TABLE)
@NamedQueries({@NamedQuery(name=LogObject.QUERY_FIND_ALL, 
query="SELECT o FROM LogObject o "
		+ "WHERE o.log = :log "
		+ "ORDER BY o.name")})
public class LogObject extends ModelAbstract<LogObject> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String TABLE="objects";
	
	public static final String QUERY_FIND_ALL = "LogObject.findAll";
	
	public static final String PARAM_LOG = "log";
	
	@Column(name = "object_name", length=199, nullable=false)
	/*//@AuditableField(columnAlias="Name")*/
	private String name;
	
	@ManyToOne
	@JoinColumn(name = "log_id")
	private Log log;
	
	@Column(name = "notes", length=999, nullable=false)
	/*//@AuditableField(columnAlias="Notes")*/
	private String notes;

	/**
	 * Create an instance of {@link LogObject}
	 * @return
	 */
	public static LogObject createInstance(Log log, String name, String notes){
		LogObject logObject = new LogObject();
		
		logObject.setLog(log);
		logObject.setName(name);
		logObject.setNotes(notes);
		
		return logObject;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}	

	public Log getLog() {
		return log;
	}

	public void setLog(Log log) {
		this.log = log;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}		
}
