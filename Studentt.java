package collections;

public class Studentt extends Object{//noneed to write extends Object
private int id;
private String name;
private String address;
//to convert address into String we use ToString method
@Override
public String toString() {
	return "Studentt [id=" + id + ", name=" + name + ", address=" + address + "]";
}
public void  getter() {
	System.out.println("the name is : "+name);
	System.out.println("the id is : "+id);
	System.out.println("the address is : "+address);
}
public void setdata(String name,int id,String address) {
	this.name=name;
	this.address=address;
	this.id=id;
}
public Studentt() {
	
}
public Studentt(String name,int id,String address) {
	this.name=name;
	this.id=id;
	this.address=address;
}
}