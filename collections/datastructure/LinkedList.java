package com.cts.collections.datastructure;

public class LinkedList {

    ListNode head;
    
    public LinkedList() {
        // Initialize an empty linked list
         this.head = null;
    }

   public void insert(int data) {
       // Insert a new node with the given data at the end of the linked list
        ListNode newNode = new ListNode(data);
       if (head == null) {
           head = newNode;
       } else {
           ListNode current = head;
           while (current.next != null) {
               current = current.next;
           }
           current.next = newNode;
       }
   }

   public int isPalindrome() {

	   // Implement the logic to check if the linked list is a palindrome
       
	   // Return 1 if it is a palindrome, else return 0
       ListNode slow = head, fast = head;
       while (fast != null && fast.next != null) {
           slow = slow.next;
           fast = fast.next.next;
       }

       ListNode secondHalf = reverseList(slow);
       ListNode firstHalf = head;

       while (secondHalf != null) {
           if (firstHalf.data != secondHalf.data) {
               return 0; // Not a palindrome
           }
           firstHalf = firstHalf.next;
           secondHalf = secondHalf.next;
       }

       return 1; // Palindrome
   }

   private ListNode reverseList(ListNode head) {
       // Implement a method to reverse a linked list and return the head of the reversed list
       ListNode prev = null;
       ListNode current = head;
       ListNode next;

       while (current != null) {
           next = current.next;
           current.next = prev;
           prev = current;
           current = next;
       }

       return prev;
   }

}
