package model;

public class Person {
private	String name;
private	String email;
private	String mobileno;
 private  String address;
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
 public String getMobileno() {
	return mobileno;
 }

 public Person(String name, String email, String mobileno, String address) {
	super();
	this.name = name;
	this.email = email;
	this.mobileno = mobileno;
	this.address = address;
}
 public void setMobileno(String mobileno) {
	this.mobileno = mobileno;
 }
 public String getAddress() {
	return address;
 }
 public void setAddress(String address) {
	this.address = address;
 }

}
