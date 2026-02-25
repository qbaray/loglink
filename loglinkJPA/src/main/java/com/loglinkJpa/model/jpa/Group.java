package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=Group.TABLE)
public class Group extends ModelAbstract<Group>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final String TABLE="groups";
	
	@Column(name = "name", length=30, nullable=false)
	/*//@AuditableField(columnAlias="Name")*/
	private String name;
	
	@Column(name = "isdeleted", length=1, columnDefinition="CHAR")
	/*//@AuditableField(columnAlias="Deleted", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})*/
	private String deleted;
	
	@ManyToOne
	@JoinColumn(name = "created_by")	
	private User createdBy;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isDeleted() {
		return deleted!=null && deleted.equals("Y");
	}

	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}

	public User getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}	
}
