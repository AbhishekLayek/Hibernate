package com.jsp;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Girl {
	@Id
	private int id;
	private String name;
	private String instaid;
	
	@ManyToMany(mappedBy = "girl" , cascade = CascadeType.PERSIST)
	private List<Boy> boy;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getInstaid() {
		return instaid;
	}

	public void setInstaid(String instaid) {
		this.instaid = instaid;
	}

	public List<Boy> getBoy() {
		return boy;
	}

	public void setBoy(List<Boy> boy) {
		this.boy = boy;
	}
}
