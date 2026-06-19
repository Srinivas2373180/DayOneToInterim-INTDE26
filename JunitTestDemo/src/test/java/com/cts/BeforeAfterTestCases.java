package com.cts;



import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class BeforeAfterTestCases {

	  //execute before class
	   @BeforeAll
	   public static void beforeClass() 
	   {
		   System.out.println("Before All Test Methods ");
	   }

	   //execute after class
	   @AfterAll
	   public static void  afterClass() {
		   System.out.println("After All Test  Methods");
	   }

	   @BeforeEach
	   public void before() {
		   System.out.println("Before Each Method()...");
	   }
		
	   @AfterEach
	   public void after() {
		   System.out.println("After Each Method()...");
	   }
		
	   @Test
	   public void testMethod1() {

		   System.out.println("****************************");
		   System.out.println(" Test case method-1");
		   System.out.println("****************************");
		
	   }
	   
	   @Test
	   public void testMethod2() {

		   System.out.println("**************************");
		   System.out.println(" Test case method-2");
		   System.out.println("***************************");

 }
		
	   @Disabled
	   public void ignoreTest() {
	      System.out.println("This test case Skipped");
	   }
}
