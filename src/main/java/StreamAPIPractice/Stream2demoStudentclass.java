package StreamAPIPractice;


import java.util.*;


public class Stream2demoStudentclass {

	public static void main(String[] args) {
		
		List<Student> list = Arrays.asList(
		
				new Student("Bikash", "Bikash@mail.com", 11, 245600),
	            new Student("Sandipan", "Sandipan@mail.com", 13, 18000),
	            new Student("Amit", "Amit@amail.com", 10, 60000),
	            new Student("Sumit", "Sumit@mail.com", 22, 80000),
	            new Student("Arpan", "Arpan@mail.com", 43, 65000),
	            new Student("Devraj", "Devraj@mail.com", 45, 20545),
	            new Student("Rahul", "Rahul@mail.com", 24, 21000)
				);
		
		
//		boolean isPresent = list.stream().anyMatch(i-> i.name.equals("Sandipan"));
//		if (isPresent) {
//		    System.out.println("Sandipan is present in the list.");
//		} else {
//		    System.out.println("Sandipan is not present in the list.");
//		}
		
		
//		System.out.println( 
//				list.stream().anyMatch(i-> i.name.equals("Sandipan"))? "Found Sandipan" : "NO data found" 
//		);
		
		
//		list.stream()
//		.map( i-> i.name).forEach(  // // extract only the name field 
//				i->System.out.println(i)
//		);
			
		
		
//		list.stream()
//		.map(i-> i.name+"  and "+i.email) // extract name and email 
//		.forEach(i->System.out.println(i));
		
		
		//list.stream().forEach(i->System.out.println(i.name+"  , "+i.email+"  , "+i.age+"  , "+i.salary)); // extraxt all the data
	}
	
	

}
