package StreamAPIPractice;

import java.lang.reflect.Array;
//import java.io.Console;
import java.util.*;

import org.apache.tomcat.util.digester.ArrayStack;
import org.springframework.web.bind.annotation.GetMapping;

//import org.apache.tomcat.util.digester.ArrayStack;
//import org.hibernate.internal.build.AllowSysOut;


public class CodingQuestionAnsStreamApi {
	
	public static void main(String[] args) {
	
//		List<Integer> list = new ArrayList<>();     	
		//list.add(10, 15, 20, 10, 30, 45, 60, 100, 150);  //ArrayList doesn't support adding multiple elements in a single call like this
		
		// so do this  need to do : [ List<Integer> list =new ArrayList<>(Arrays.asList(15, 20, 10, 30, 45, 60, 100, 150)); ] or one by one add
		
	 // best for multiple array is: List<Integer> list = Arrays.asList(15, 20, 10, 30, 45, 60, 100, 150);  
		
		
		
		//1. Print all even numbers from a list?
		List<Integer> list = Arrays.asList(15, 20, 10, 30, 45, 60, 100, 150);  
//		list.stream().filter(i->i%2==0)
//		.forEach(i->System.out.println(i));
		
		list.stream().filter(i -> i % 2 == 0)
		.forEach(System.out::println);
//------------------------------------------------------------------------//	
		
		// Find all names starting with 'A'?
		
		List<String> names = Arrays.asList("Sandipan","Ankit","Amit","Alice", "Bob","Rahul");
		names.stream().filter(i->i.startsWith("A")).forEach(System.out::println);

//------------------------------------------------------------------------------//	
		
		//Convert all strings to uppercase?
		
		List<String> names1 = Arrays.asList("Sandipan","Ankit","Amit","Alice", "Bob","Rahul");
//		names1.stream().map(String::toUpperCase).forEach(System.out::println);
		names1.stream().map(String::toUpperCase).forEach(
				i->System.out.println(i)
				);
		
		
//		Explanation:
//		names.stream()
//		Converts the List<String> names into a Stream<String>, which allows functional-style operations like map, filter, forEach, etc.
//		.map(String::toUpperCase)
		
//		The map() function transforms each element of the stream.
//
//		Here, String::toUpperCase is a method reference that calls .toUpperCase() on each string.
		
//		So, each name like "john" becomes "JOHN".
//		.forEach(System.out::println)
//		This iterates over each element in the stream (now all uppercase) and prints it.
//		System.out::println is another method reference that is equivalent to x -> System.out.println(x).
		
//----------------------------------------------------------------------------------------------------------------------------------//	
		
		//Sort a list of integers?
		
		//List<Integer> listShort = Arrays.asList(15, 20, 10, 30, 45, 60, 100, 150);
		
		//listShort.stream()
//		.sorted()
//	    .sorted(Comparator.reverseOrder()) // Reverse natural order
//      .forEach(i-> System.out.println("Short data: "+i));
		
		
		// Count elements greater than 100?
		
//      List<Integer> numb = Arrays.asList(120, 55, 99, 200, 101, 87, 300);
//      long count = numb.stream()
//      .filter(i-> i>100).count();
		
//      System.out.println(count);
		
		
		// Find the maximum value?
		
	  System.out.println("------------------------------------------");
      List<Integer> digits = Arrays.asList(120, 55, 99, 200, 101, 87, 300);
      Integer data = digits.stream()
    		  .max(Integer::compare).get();
      
//      Integer data = digits.stream()
//              .max(Integer::compareTo)  
//              .orElse(0);  
      
      System.out.println(data);
      
      System.out.println("------------------------------------------");	
      //Find the minimum value?
      List<Integer> num1 = Arrays.asList(120, 55, 99, 200, 101, 87, 300);
       Integer data1 = num1.stream().min(Integer::compare).get();
       System.out.println(data1);
       
       System.out.println("------------------------------------------");
       
//      Find the first element?
       
       List<Integer> nums1 = Arrays.asList(10,20,30,40,101,300,400,12);
       //Integer db = nums1.get(0); // without stream()
       //System.out.println(db);
		
//       Method 2:
	}

}
