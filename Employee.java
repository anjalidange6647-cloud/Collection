package collections;
public class Employee {
	private int id;
	private String name;
	private String country;
	private double salary;
	private String dept;
	private String gender;
	public Employee(int id, String name, String country, double salary, String dept, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.country = country;
		this.salary = salary;
		this.dept = dept;
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", country=" + country + ", salary=" + salary + ", dept="
				+ dept + ", gender=" + gender + "]";
	}
	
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
	
	public String getCountry() {
		return country;
	}
	
	public void setCountry(String country) {
		this.country = country;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
}
