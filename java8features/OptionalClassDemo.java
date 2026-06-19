package com.cts.java8features;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.Optional;

public class OptionalClassDemo {

	public static void main(String[] args) {



Optional<String> name = Optional.ofNullable("Hai");

System.out.println(name.isPresent());
System.out.println(name.isEmpty());
System.out.println(name.orElse("Default Name")); // Output: Default Name


LocalDate dt=LocalDate.now();

System.out.println(dt);

LocalTime t=LocalTime.now();
System.out.println(t);
	}

}
