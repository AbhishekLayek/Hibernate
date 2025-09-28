package country.jsp;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class States {
	@Id
	private int pincode;
	private String state_name;
	private String capital;
	
	@ManyToOne
	private Country c;

	public int getPincode() {
		return pincode;
	}

	public void setPincode(int pincode) {
		this.pincode = pincode;
	}

	public String getState_name() {
		return state_name;
	}

	public void setState_name(String state_name) {
		this.state_name = state_name;
	}

	public String getCapital() {
		return capital;
	}

	public void setCapital(String capital) {
		this.capital = capital;
	}

	public Country getC() {
		return c;
	}

	public void setC(Country c) {
		this.c = c;
	}
}
