package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Chapter1_StreamAndLambdaExpressions_Lesson4_Streams_Merge {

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
		concatenatedStream.forEach(System.out::println);
		
		Stream<String> concatenatedStream2 = Stream.concat(list.stream(), list2.stream());
		System.out.println("\t Sorted Stream:");
		concatenatedStream2.sorted().forEach(System.out::println);
	}

}
