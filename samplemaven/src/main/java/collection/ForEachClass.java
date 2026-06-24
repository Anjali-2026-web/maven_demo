package collection;

import java.util.ArrayList;
import java.util.List;

public class ForEachClass {

	public static void main(String[] args) {
		
		String arr[] = {"pen","pencil","book","page"};
//		iterate this array using forLoop
		for (int i = 0; i <arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		
//		iterate this array using forEachLoop
		for(String b:arr) {
			System.out.println(b);
		}
//		iterate the below generic interface using forEachLoop
		List <Integer> x  = new ArrayList <Integer> ();
		x.add(10);
		x.add(20);
		x.add(30);
		x.add(40);
		System.out.println(x);
		
		for(int a:x) {
			System.out.println(a);
		}
		
//		non-generic list/set collection
		
		List s = new ArrayList();
		s.add(null);
		s.add(10);
		s.add("hello");
		s.add(10.5f);
		System.out.println(s);
		
		for(Object a:s)
		{
			System.out.println(a);
		}
//here Object: is an inbuilt-java Class:Here className is using as a Datatype
	}
//String--- data type / a class
}
