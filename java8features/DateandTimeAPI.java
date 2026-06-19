package com.cts.java8features;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateandTimeAPI {

	public static void main(String[] args) {



LocalDate today = LocalDate.now();
System.out.println(today); // Output: Current date

LocalDateTime dateTime = LocalDateTime.now();
System.out.println(dateTime); // Output: Current date and time

LocalDateTime now = LocalDateTime.now();
DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
String formattedDateTime = now.format(formatter); System.out.println("Current date and time: " + formattedDateTime);

	}
}


	
	
