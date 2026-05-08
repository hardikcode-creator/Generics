package sec01;

public class Generics03 {
	static void main() {
		genericStringMethod("hardik", 10);
		Integer result = getLength("hardik");
		System.out.println(result);
	}

	public static<T, U> void genericStringMethod(T value1, U value2){
		System.out.println(value1.toString()+value2.toString());
	}

	public static<U> Integer getLength(U value1){
		return value1.toString().length();
	}
}
