package abstraction;

public class AB1 {
	public static void main(String[] args) {
	Tiger tiger=new Tiger();
	
	tiger.race();
	
	System.out.println(tiger.whatyoueat("grass"));
	
	tiger.drink();
	
	Tiger siber=new Tiger();
	
	System.out.println(	siber.whatyoueat("Corniverous"));
}
}

abstract class Animal_1{
	public Animal_1() {
		System.out.println("constructor...");
	}
	abstract void race();
	
	abstract public String whatyoueat(String n);
	
	public void drink() {
		System.out.println("I am drinking water....");
	}
}
class Tiger extends Animal_1{
	Tiger(){
		super();
		System.out.println("tiger..");
	}
	void race() {
		System.out.println("race...");
	}
	public String whatyoueat(String n) {
		return n;
	}
}



