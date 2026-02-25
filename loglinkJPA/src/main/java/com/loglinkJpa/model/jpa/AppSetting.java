package com.loglinkJpa.model.jpa;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.loglinkJpa.model.enums.AppSettings;

@Entity
@Table(name=AppSetting.TABLE)
@NamedQueries({@NamedQuery(name=AppSetting.QUERY_FIND_ALL, query="SELECT a FROM AppSetting a")})
public class AppSetting implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="app_settings";
	
	public static final String QUERY_FIND_ALL ="Log.queryFindAll";	

	@Id
	@Enumerated(EnumType.STRING)
	private AppSettings id;
	
	@Column(name = "value", length=60, nullable=false)
	private String value;

	public AppSettings getId() {
		return id;
	}

	public void setId(AppSettings id) {
		this.id = id;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}	
}
