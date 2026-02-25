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
@Table(name=Module.TABLE)
@NamedQueries({@NamedQuery(name=Module.QUERY_FIND_ALL, query="SELECT m FROM Module m "
		+ "WHERE m.user = :user "
		+ "AND (m.isInactive IS NULL OR m.isInactive = 'N') "
		+ "ORDER BY m.module")})
public class Module extends ModelAbstract<Module>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="modules";
	
	public static final String QUERY_FIND_ALL = "Module.findAll";
	
	public static final String PARAM_USER = "user";
	
	@Column(name = "module", length=30, nullable=false)
	/*//@AuditableField(columnAlias="Module")*/
	private String module;
	
	@Column(name = "is_inactive", length=1, columnDefinition="CHAR")
	private String isInactive;
	
	@ManyToOne
	@JoinColumn(name = "user_id")	
	private User user;

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public boolean IsInactive() {
		return isInactive!=null && isInactive.equals("Y");
	}

	public void setIsInactive(boolean bIsInactive) {
		this.isInactive = bIsInactive?"Y":"N";
	}				
}
