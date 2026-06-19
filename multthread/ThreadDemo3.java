package com.cts.multthread;

class ChildDemo implements Runnable
{

	@Override
	public void run() {
	System.out.println("Running child Thread.....");
		
		for(int i=1;i<=10;i++)
		{
			try {
				Thread.sleep(1000);
				System.out.println("Child Thread i value ="+i);
				
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
			}

	}
	
}
public class ThreadDemo3 {

	public static void main(String[] args) throws InterruptedException {

		ChildDemo ob=new ChildDemo();
		
		Thread t=new Thread(ob);
		t.start();


		System.out.println("Running Main Thread.....");
		
		for(int i=100;i<=105;i++)
		{
			Thread.sleep(1000);
			System.out.println("Main Thread i value ="+i);
		}


	}

}
