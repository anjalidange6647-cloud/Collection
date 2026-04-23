package collections;
//these variables were not secure first so we made them private that is encapsulated class
public class Student extends Object{
private int id;
private String name;
private String address;
@Override
public String toString() {
	return "Student [id=" + id + ", name=" + name + ", address=" + address + "]";
}
//above insted of toString you can use your display method to print
//void display() {
//	System.out.println("Id is : "+id);
//	System.out.println("Name is : "+name);
//	System.out.println("address is : "+address);
//}
//public int getId() {
//	return id;
//}
//public void setId(int id) {
//	this.id=id;
//}
//public String getName() {
//	return name;
//}
//public void setName(String name) {
//	this.name=name;
//}
//public void setaddress(String address) {
//this.address=address;
//}
//public String getAddress() {
//	return address;
//}
Student(String name,String address,int id){
	this.name=name;
	this.address=address;
	this.id=id;
}
Student(){
	
}
}
