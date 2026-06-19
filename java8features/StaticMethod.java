package com.cts.java8features;

class Parent
{
    public static  void display() {
        System.out.println("Static method in Parent");
    }
}

class Child extends Parent {
    // This hides Parent.display(), it does NOT override it
    public static void display() {
        System.out.println("Static method in Child");
    }
}

public class StaticMethod {
    public static void main(String[] args) {
        Parent obj = new Child();
        
        // This will print "Static method in Parent"
        // because static methods are resolved at compile-time 
        // based on the reference type (Parent).
        obj.display(); 
        
        // To call the child's method, you must use the Child class name:
      //  Child.display(); // Prints "Static method in Child"
    }
}