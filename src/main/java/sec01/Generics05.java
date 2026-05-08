package sec01;

public class Generics05 {
	static void main() {

		Box05<Dog>obj = new Box05<>(new Dog());
		obj.makeSound();
	}
}

class Box05<T extends Animal & Swimmable>{
	private T value;

	public Box05(T value){
		this.value = value;
	}

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

	public void makeSound() {
		value.swim();
		value.sound();
	}
}

class Animal{
	public void sound(){
		System.out.println("This is a sound of animal");
	}
}

interface Swimmable{
	void swim();
}

class Dog extends Animal implements Swimmable{
	@Override
	public void sound(){
		System.out.println("This is sound of dog");
	}

	@Override public void swim() {
		System.out.println("Dog can swim");
	}
}

class Cat extends Animal implements Swimmable{
	@Override
	public void sound(){
		System.out.println("This is sound of cat");
	}

	@Override public void swim() {
		System.out.println("Cat can swim");
	}
}

