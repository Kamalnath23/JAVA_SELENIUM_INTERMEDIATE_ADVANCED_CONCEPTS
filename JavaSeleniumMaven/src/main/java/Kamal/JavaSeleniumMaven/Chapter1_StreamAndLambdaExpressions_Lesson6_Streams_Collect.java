package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.testng.Assert;
import org.openqa.selenium.Alert;

public class Chapter1_StreamAndLambdaExpressions_Lesson6_Streams_Collect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<>();
		list.add("Kamal");
		list.add("Selenium");
		list.add("Maven");
		list.add("Java");
		list.add("TestNG");
		list.add("GitHub");
		list.add("Jenkins");
		list.add("Docker");
		list.add("Kubernetes");
		list.add("AWS");
		list.add("Azure");
		list.add("GCP");
		list.add("Linux");
		list.add("Windows");
		list.add("MacOS");
		list.add("Python");
		list.add("JavaScript");
		
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("C#");
		list2.add("C++");
		list2.add("Ruby");
		list2.add("PHP");
		list2.add("Swift");
		list2.add("Go");
		list2.add("Rust");
		list2.add("Kotlin");
		list2.add("Scala");
		
		Stream<String> concatenatedStream = Stream.concat(list.stream(), list2.stream());
		List<String> concatedStreamsLIist = concatenatedStream.collect(Collectors.toList());
		System.out.println(concatedStreamsLIist);
		
		List<String> List1Sorted = list.stream().sorted().collect(Collectors.toList());
		System.out.println(List1Sorted);
		
		List<String> List2Sorted = list2.stream().sorted().limit(5).collect(Collectors.toList());
		System.out.println(List2Sorted);
		
		List<Integer> listOfNumbers = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 1, 2, 3, 4, 5, 6,8,9,10).distinct().collect(Collectors.toList());
		System.out.println(listOfNumbers);
	}

}
