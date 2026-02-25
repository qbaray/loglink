package com.loglinkJpa.model.jpa;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.joda.time.DateTime;
import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=LogNote.TABLE)
@NamedQueries({@NamedQuery(name=LogNote.QUERY_FIND_ALL, 
query="SELECT n FROM LogNote n "
		+ "WHERE n.log = :log "
		+ "ORDER BY n.creationDateTime"),
	@NamedQuery(name=LogNote.QUERY_FIND_ALL_ALL, 
	query="SELECT n FROM LogNote n")})
public class LogNote extends ModelAbstract<LogNote>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String TABLE="notes";
	
	public static final String QUERY_FIND_ALL = "LogNote.findAll";
	
	public static final String QUERY_FIND_ALL_ALL = "LogNote.findAllAll";
	
	public static final String PARAM_LOG = "log";
	
	@Column(name = "note", length=299, nullable=false)
	/*//@AuditableField(columnAlias="Note")*/
	private String noteFileName;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "note_datetime")	
	private Date creationDateTime;
	
	@Column(name = "system_note", length=1, columnDefinition="CHAR")
	private String system;
	
	@ManyToOne
	@JoinColumn(name = "log_id")
	private Log log;
	
	/**
	 * Content of log note if saved file
	 */
	@Transient
	private transient String noteContent;
	
	/**
	 * Create an instance of {@link LogNote}
	 * @param log
	 * @param note
	 * @return
	 */
	public static LogNote createInstance(Log log, String noteFileName, String noteContent, Date date){
		LogNote logNote = new LogNote();
		
		logNote.setCreationDateTime(date);
		logNote.setLog(log);
		logNote.setNoteFileName(noteFileName);
		logNote.setNoteContent(noteContent);
		
		return logNote;
	}

	public String getNoteFileName() {
		return noteFileName;
	}



	public void setNoteFileName(String noteFileName) {
		this.noteFileName = noteFileName;
	}



	public String getNoteContent() {
		return noteContent;
	}



	public void setNoteContent(String noteContent) {
		this.noteContent = noteContent;
	}



	public Date getCreationDateTime() {
		return creationDateTime;
	}

	public void setCreationDateTime(Date creationDateTime) {
		this.creationDateTime = creationDateTime;
	}

	public boolean isSystem() {
		return system!=null && system.equals("Y");
	}

	public void setSystem(boolean isSystem) {
		this.system = isSystem?"Y":"N";
	}

	public Log getLog() {
		return log;
	}

	public void setLog(Log log) {
		this.log = log;
	}		
}
