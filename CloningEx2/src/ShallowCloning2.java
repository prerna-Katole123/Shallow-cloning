//in case of custom object it doesn't create exact duplicate copy 
public class ShallowCloning2 {
public static void main(String[] args) throws CloneNotSupportedException {
	Manager m1=new Manager("john", "pune");
	Bank b1=new Bank("sbi", "pune", m1);
	Bank b2=b1.clone();
	
	System.out.println(b1);
	System.out.println(b2);
	
	b1.getM().setName("sam");
	
	System.out.println(b1);
	System.out.println(b2);
}
}
class Bank implements Cloneable{
	private String name;
	private String address;
	private Manager m;
	
	@Override
	protected Bank clone() throws CloneNotSupportedException {
		return (Bank) super.clone();
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Manager getM() {
		return m;
	}
	public void setM(Manager m) {
		this.m = m;
	}
	public Bank(String name, String address, Manager m) {
		super();
		this.name = name;
		this.address = address;
		this.m = m;
	}
	@Override
	public String toString() {
		return "Bank [name=" + name + ", address=" + address + ", m=" + m + "]";
	}
	
	
}
class Manager{
	private String name;
	private String address;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Manager(String name, String address) {
		super();
		this.name = name;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Manager [name=" + name + ", address=" + address + "]";
	}
	
	
}
