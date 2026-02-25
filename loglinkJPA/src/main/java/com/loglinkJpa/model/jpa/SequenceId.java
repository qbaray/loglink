package com.loglinkJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.loglinkJpa.model.jpa.abstracts.ModelAbstract;

@Entity
@Table(name=SequenceId.TABLE)
@NamedQuery(name=SequenceId.QUERY_FIND_BY_TAG_NAME, query="SELECT s FROM SequenceId s WHERE s.id = :tagName")
public class SequenceId extends ModelAbstract<SequenceId>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="seq_id";
	
	public static final String QUERY_FIND_BY_TAG_NAME="SequenceId.queryFindByTagName";
	
	public static final String PARAM_TAG_NAME = "tagName"; 
	
	@Column(name = "char1", length=1, columnDefinition="CHAR")	
	private String char1;
	
	@Column(name = "char2", length=1, columnDefinition="CHAR")	
	private String char2;

	@Column(name="num_part")
	private Integer numPart;

	/**
	 * @return the char1
	 */
	public String getChar1() {
		return char1;
	}

	/**
	 * @param char1 the char1 to set
	 */
	public void setChar1(String char1) {
		this.char1 = char1;
	}

	/**
	 * @return the char2
	 */
	public String getChar2() {
		return char2;
	}

	/**
	 * @param char2 the char2 to set
	 */
	public void setChar2(String char2) {
		this.char2 = char2;
	}

	/**
	 * @return the numPart
	 */
	public Integer getNumPart() {
		return numPart;
	}

	/**
	 * @param numPart the numPart to set
	 */
	public void setNumPart(Integer numPart) {
		this.numPart = numPart;
	}
}
