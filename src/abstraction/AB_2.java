package abstraction;

public class AB_2 {
	public static void main(String[] args) {
		City city = new City() {               // Anonymous class
			public void showpincode(String s) {
				System.out.println("Hello : : : "+s);
			}
		};
		city.show();
		city.showpincode("123456");
	}
}

abstract class City{
	String name;
	public void show() {
		System.out.println(this.name);
	}
	abstract public void showpincode(String pin);
	
}