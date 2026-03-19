package Kamal.JavaSeleniumMaven;

import java.util.ArrayList;

public class Chapter1_StreamAndLambda_Lesson1_ArrayList {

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
		
		int count=0;
		for (String item : list) {
			System.out.println(item);
			String name= item;
			if(name.startsWith("A")) {
				System.out.println("Starts with A: " + name);
				count++;
			}
		}
		System.out.println("Total items starting with A: " + count);
	}

}
