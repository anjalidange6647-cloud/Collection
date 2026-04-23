//to convert address into object there is tostring method
//whose parent is object
package collections;
import java.util.ArrayList;
public class ArrayList3 {
public static void main(String[] args) {
	Student s1=new Student("anjali","rahimatpur",1);
	Student s2=new Student("sanjali","satara",2);
	Student s3=new Student("tanjali","mumbai",3);
	//Student s4=new Student("manjali","hydrabad",4);
	ArrayList<Student>al=new ArrayList<Student>();
al.add(s1);//al.add("anjali,"rahimatpur",1);
al.add(s2);//al.add("sanjali","satara",2);
al.add(s3);//al.add("tanjali","mumbai",3);
//shortest way to add studnt
al.add(new Student("manjali","hydrabad",4));//al.add("manjali","hydrabad",4);
for(int i=0;i<al.size();i++) {
System.out.println(al.get(i));	
}
//to set the values
    ArrayList<Employee>employees=new ArrayList<Employee>();
    employees.add(new Employee(1,"ram","INDIA",450000,"IT","Female"));
    employees.add(new Employee(2,"shyam","CANEDA",350000,"NON-IT","Male"));
    employees.add(new Employee(3,"dyan","USA",250000,"MANAGEMENT","Female"));
    employees.add(new Employee(4,"ghyan","GERMAN",400000,"FINANCE","Female"));
  System.out.println("=============================================");    
    for(int j=0;j<employees.size();j++) {
    	if(employees.get(j).getSalary() > 300000.00) {
    	    System.out.println(employees.get(j));	
    	}
    }
    System.out.println("=============================");
        for(int k=0;k<employees.size();k++) {
        	if(employees.get(k).getDept().equals("IT")) {
        	    System.out.println(employees.get(k));	
        	}  
        }
        System.out.println("=============================");
        for(int l=0;l<employees.size();l++) {
        	 double currentSalary = employees.get(l).getSalary();
             employees.get(l).setSalary(currentSalary + 50000);   
             System.out.println(employees.get(l));
             }
        }
}


