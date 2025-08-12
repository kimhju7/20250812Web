package stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student {
	private String name;
	private int score;
	
	
	public Student(String name, int score) {
		super();
		this.name = name;
		this.score = score;
	}


	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}


	public String getName() {
		return name;
	}


	public int getScore() {
		return score;
	}	
}



public class StreamEx2 {

	public static void main(String[] args) {
		List<Student> list1 = new ArrayList<>();
		list1.add(new Student("홍길동", 90));
		list1.add(new Student("김하나", 80));
		list1.add(new Student("김자바", 100));
		
		
		List<Student> list = Arrays.asList(new Student("홍길동", 90),new Student("김하나", 80), new Student("김자바", 100));
		
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		List<Integer> filtered = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
	
//		for(String name : list ) {
//			System.err.println(name);
//		}
		
//		Stream<String> stream = list.stream();
		list.stream().forEach(n -> System.out.println(n));
		double avg = list.stream().mapToInt(Student :: getScore).average().getAsDouble();
		System.err.println(avg);
	}

}
