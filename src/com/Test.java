package com;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Test {

	public static void main(String args[]) {

		System.out.println("Started the test");

		int[] array = new int[] { 10, 2, 3, 4, 6 };

		int[] evenNumbers = Arrays.stream(array).filter(s -> s % 2 == 0).toArray();
		Arrays.stream(evenNumbers).forEach(System.out::println);

		Arrays.stream(array).filter(s -> s % 2 == 0).boxed().collect(Collectors.toList()).forEach(System.out::println);

	}

}
