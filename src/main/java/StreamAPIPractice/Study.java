package StreamAPIPractice;

import java.util.ArrayList;
import java.util.List;

public class Study {
	
	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("Sandipan","demo@mail.com",11,245600));
		list.add(new Student("Sandipan1","demo1@mail.com",13,18000));
		list.add(new Student("Amit","Amit@amail.com",10,40000));
		list.add(new Student("Sumit","Sumit@mail.com",22,80000));
		list.add(new Student("Arpan","Arpan@mail.com",43,40567));
		list.add(new Student("Devraj","Devraj@mail.com",45,20545));
		list.add(new Student("Rahul","Rahul@mail.com",24,21000));
		
//		list.stream().filter(Student i->i.name.startsWith('A') && i.salary>50000).foreach(Student i-> System.out.println(i)) {
//			
//		}

		
//		list.stream()
//		.filter(i-> i.name.startsWith("A") && i.salary<50000)
//		.forEach(
//			i->System.out.println(i)
//			);
		
		//Java already knows from list.stream() that each element in the stream is of type Student (because list is List<Student>)
		//. So it can infer that i is a Student.
		//You can explicitly declare the type if you want:   .filter((Student i) -> i.name.startsWith("A"))
		
	}
	
	
		

}
