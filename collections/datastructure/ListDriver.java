package com.cts.collections.datastructure;
import java.util.Scanner;

public class ListDriver {

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
    
        // Input size of the linked list
        int n = scanner.nextInt();

       LinkedList list = new LinkedList();

       // Input values of the nodes
       for (int i = 0; i < n; i++) {
           int value = scanner.nextInt();
           
           list.insert(value);
       }

       // Check if the linked list is a palindrome or not
       int result = list.isPalindrome();

       // Output the result
       System.out.println(result);
   }

}
