package sec01;

public class Generics02 {
	static void main() {
		Pair<String, Integer> person = new Pair<>("Hardik", 22);
		System.out.println(person);

		Derived obj1 = new Derived(1, 2);
		System.out.print(obj1.getValue1());
	}
}

class Derived extends Pair<Integer, Integer>{
	public Derived(Integer a, Integer b){
		super(a, b);
	}

	@Override
	public Integer getValue1(){
		return this.value1 + 1;
	}

	static void main() {

	}
}

class Pair<T, U>{
	T value1;
	U value2;

	public Pair(T value1, U value2) {
		this.value2 = value2;
		this.value1 = value1;
	}

	public T getValue1() {
		return value1;
	}

	public void setValue1(T value1) {
		this.value1 = value1;
	}

	public U getValue2() {
		return value2;
	}

	public void setValue2(U value2) {
		this.value2 = value2;
	}

	@Override
	public String toString(){
		return value1.toString()+value2.toString();
	}
}