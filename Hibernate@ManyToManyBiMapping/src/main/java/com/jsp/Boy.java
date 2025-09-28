package com.jsp;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;

@Entity
public class Boy {
	@Id
	private int id;
	private String name;
	private String email;
	private String password;
	private long mob;
	
	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinColumn
	private List<Girl> girl;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getMob() {
		return mob;
	}

	public void setMob(long mob) {
		this.mob = mob;
	}

	public List<Girl> getGirl() {
		return girl;
	}

	public void setGirl(List<Girl> girl) {
		this.girl = girl;
	}
}
