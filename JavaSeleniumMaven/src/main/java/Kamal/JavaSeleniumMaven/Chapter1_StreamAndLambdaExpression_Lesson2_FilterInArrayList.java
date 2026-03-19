package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Chapter1_StreamAndLambdaExpression_Lesson2_FilterInArrayList {

	public static void main(String[] args) {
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
		
		list.stream() // Convert the list to a stream
			.filter(item -> item.startsWith("A")) // Filter the stream to include only items that start with "A"
			.forEach(item -> System.out.println("Starts with A: " + item)); // Print each item that starts with "A"

		//to get count
		long count = list.stream() // Convert the list to a stream
			.filter(item -> item.startsWith("A")) // Filter the stream to include only items that start with "A"
			.count(); // Count the number of items that start with "A"
		System.out.println("Total items starting with A: " + count); // Print the total count of items that start with "A"
		
		Stream.of("Kamal", "Selenium", "Maven", "Java", "TestNG", "GitHub", "Jenkins", "Docker", "Kubernetes", "AWS", "Azure", "GCP", "Linux", "Windows", "MacOS", "Python", "JavaScript") // Create a stream of items, including a null value
			.filter(item -> item != null && item.startsWith("A")) // Filter the stream to include only non-null items that start with "A"
			.forEach(item -> System.out.println("Starts with A: " + item)); // Print each non-null item that starts with "A"

		//Print items length greater than 5
		list.stream() // Convert the list to a stream
			.filter(item -> item.length() > 5) // Filter the stream to include only items with length greater than 5
			.forEach(item -> System.out.println("Length greater than 5: " + item)); // Print each item with length greater than 5
		
		//Print first item whose length greater than 5
				list.stream() // Convert the list to a stream
					.filter(item -> item.length() > 5)
					.limit(1)// Filter the stream to include only items with length greater than 5
					.forEach(item -> System.out.println("First item whose length greater than 5: " + item));
	}

}
