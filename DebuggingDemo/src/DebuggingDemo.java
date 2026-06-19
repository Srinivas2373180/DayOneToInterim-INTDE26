
public class DebuggingDemo {

	public int add(int x, int y)
	{
		return x+y;
	}
	
	public static void main(String[] args) {

		DebuggingDemo ob=new DebuggingDemo();
		
		int x=5;
		int y=10;
		
		int result =ob.add(x, y);
		
		System.out.println(result);
		

	}

}
