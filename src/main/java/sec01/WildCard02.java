package sec01;

import java.util.ArrayList;
import java.util.List;

public class WildCard02 {
	static void main() {
		//for java to allowed editing using Wildcards we can use super, here we are providing super Animal hence adding animal and its subclass
		//object is allowed but reading restricts to Object because parent class object provided then can't have a Animal class reference
		//this restricts reading, but allow writing.
		fun(new ArrayList<>());
	}
	static void fun(List<? super Animal> list){
		list.add(new Animal());
		list.add(new Animal());
		list.add(new Dog());
		for(Object animal: list){
			if(animal instanceof Animal)
			((Animal) animal).sound();
		}
	}
}
