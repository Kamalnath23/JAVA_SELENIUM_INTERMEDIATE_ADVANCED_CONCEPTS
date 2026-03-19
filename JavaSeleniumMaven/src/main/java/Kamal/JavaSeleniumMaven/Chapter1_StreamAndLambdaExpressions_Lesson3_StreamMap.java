package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;

public class Chapter1_StreamAndLambdaExpressions_Lesson3_StreamMap {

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
		
		//Print items in uppercase 
		list.stream() // Convert the list to a stream
			.map(item -> item.toUpperCase()) // Map each item in the stream to its uppercase version
			.forEach(item -> System.out.println("Uppercase: " + item)); // Print each item in uppercase
		
		//Print items in uppercase whose name ends withb "s"
				list.stream()
				.filter(item -> item.endsWith("s"))// Convert the list to a stream
					.map(item -> item.toUpperCase()) // Map each item in the stream to its uppercase version
					.forEach(item -> System.out.println("Uppercase for name ends with s: " + item)); // Print each item in uppercase
				
		//Sort
				list.stream()
				.sorted()// Convert the list to a stream
					.forEach(item -> System.out.println("Sorted: " + item)); 
				
		//sort and // Print each item in uppercase
				list.stream()
				.sorted()// Convert the list to a stream
					.map(item -> item.toUpperCase()) // Map each item in the stream to its uppercase version
					.forEach(item -> System.out.println("Sorted and Uppercase: " + item));
	}

}
