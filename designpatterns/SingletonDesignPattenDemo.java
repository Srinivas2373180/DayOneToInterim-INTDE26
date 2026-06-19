package com.cts.designpatterns;

 class Singleton 
 {
	 
    private static Singleton instance;

    private Singleton() {
        // Initialization code, if needed
    	
    	System.out.println("Singleton instance is initialized.");
    }

    // Static method to get the instance
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
public class SingletonDesignPattenDemo {

	public static void main(String[] args) {
        
		// Get the Singleton instance
        Singleton singleton = Singleton.getInstance();

        System.out.println(singleton.hashCode());
        
        Singleton s1=Singleton.getInstance();
        System.out.println(s1.hashCode());
        


        
    }
}
