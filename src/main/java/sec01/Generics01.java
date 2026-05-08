package sec01;

public class Generics01 {
	static void main() {
		 Box<Integer> box1 = new Box<>(100);
		System.out.println(box1.getValue() + 2);
		//casting down or up can be done between child and parent relationship class, but here it will shift runtimr exception occuring in Object to compile time exception
		//Generics type information is lost like in Object class because then we need to explicitly typecast the Object class object.
		Box<String> box2 = new Box<>("Hello");
		System.out.println(box2.getValue() + 2);
	}
}

class Box <T>{
	private T value;

	Box(T value){
		this.value = value;
	}
	public T getValue(){
		return this.value;
	}
	public void setValue(T value){
		this.value = value;
	}

	@Override public String toString() {
		return this.value.toString();
	}
}