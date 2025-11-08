package com.springcore.autowired;

public class Address {
public String city;
public int phone_no;
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public int getPhone_no() {
	return phone_no;
}
public void setPhone_no(int phone_no) {
	this.phone_no = phone_no;
}
public Address() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Address [city=" + city + ", phone_no=" + phone_no + "]";
}

}
