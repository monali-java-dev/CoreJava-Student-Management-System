package model;

public class Admin {
private	int adminId;
private String adminname;
public int getAdminId() {
	return adminId;
}
public void setAdminId(int adminId) {
	this.adminId = adminId;
}
public String getAdminname() {
	return adminname;
}
public void setAdminname(String adminname) {
	this.adminname = adminname;
}
public Admin(int adminId, String adminname) {
	
	this.adminId = adminId;
	this.adminname = adminname;
}


}
