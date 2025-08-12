package quiz;

import java.util.Arrays;
import java.util.List;

public class QuizEx2 {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Java", "Lambda", "Stream");
		words.stream().map(word -> word.toUpperCase()).forEach(System.out::println);
	}

}
	