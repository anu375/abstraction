package abstraction;

abstract class Animal{
	abstract void sound();  //ends with semicolon is called abstract method
	
	void sleep() {
		System.out.println("sleeping....");
		
	}
}
class Dog extends Animal{
	void sound() {             //implements the abstract method
		System.out.println("barking");
	}
}
public class Program{
	public static void main(String[] args) {
		Animal a = new Dog();  //upcasting
		a.sound();
		a.sleep();
	}
}