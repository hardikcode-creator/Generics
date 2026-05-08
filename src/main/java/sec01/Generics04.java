package sec01;

public class Generics04 {
	static void main() {
		Box03<Integer> obj  =   new Box03<>(332);
		System.out.println(obj.increment());
	}
}


//Bounds in generics
class Box03<T extends Number> {
	private T value;

	public Box03(T value) {
		this.value = value;
	}

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

	public int increment(){
		return this.value.intValue() + 1;
	}
}