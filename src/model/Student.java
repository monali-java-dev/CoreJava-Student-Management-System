package model;

public class Student extends Person {
	private int student_Id;
	private String course;
	private int marks;
	public int getStudent_Id() {
		return student_Id;
	}
	public void setStudent_Id(int student_Id) {
		this.student_Id = student_Id;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getMarks() {
		return marks;
	}
	
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public Student(int student_Id, String course, int marks,
            String name, String email, String mobileno, String address) {

 super(name, email, mobileno, address);

 this.student_Id = student_Id;
 this.course = course;
 this.marks = marks;
}
	

}
