import java.util.Scanner;

public class ClearInputBuffer {
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		System.out.print("Enter your age: ");
		int age = s.nextInt();
		s.nextLine();
		
		System.out.print("Enter your name: ");
		String name = s.nextLine();
		
		s.close();
		
		System.out.println("Your age is " + age + " and your name is " + name); 
	}
}
