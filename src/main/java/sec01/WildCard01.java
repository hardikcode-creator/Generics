package sec01;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WildCard01 {
	static void main() {
		List<Animal01> dogs = new ArrayList<>();
		dogs.add(new Animal01());
		dogs.add(new Animal01());
		fun(dogs);
		fun2(dogs);

	}

//using wildcard because parent - child relationship broken while using generics
	static void fun (List<?> list){
		for (Object animal: list){
			if(animal instanceof Animal01){
				((Animal01) animal).sound();
			}
		}
	}

	static void fun2(List<? extends Animal01> list){
		for(Animal01 animal: list){
			if(animal instanceof Dog01){
				((Dog01) animal).swim();
			}
			animal.sound();
		}
	}
}
class Animal01{
	public void sound(){
		System.out.println("This is a sound of animal");
	}

}

interface Swimmable01{
	void swim();
}

class Dog01 extends Animal01 implements Swimmable01{
	@Override
	public void sound(){
		System.out.println("This is sound of dog");
	}

	@Override public void swim() {
		System.out.println("Dog can swim");
	}
}
