package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;
import java.util.stream.Stream;
import org.testng.Assert;
import org.openqa.selenium.Alert;

public class Chapter1_StreamAndLambdaExpressions_Lesson5_Streams_ReturnStatement {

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
		
		boolean pythonFlag = concatenatedStream.anyMatch(item -> item.equalsIgnoreCase("Python"));
		//Assert.assertTrue(pythonFlag, "Python is not present in the concatenated stream");
		if(pythonFlag) {
			System.out.println("Python is present in the concatenated stream");
		} else {
			System.out.println("Python is not present in the concatenated stream");
		}
	}

}
