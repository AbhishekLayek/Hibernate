package person.controller;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Adharcard {
	@Id
	private long adhar_no;
	private String address;
	private String password;
	
	public long getAdhar_no() {
		return adhar_no;
	}
	public void setAdhar_no(long adhar_no) {
		this.adhar_no = adhar_no;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
