import java.util.Scanner;

public class UserInput {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter your name: ");
		String name = scanner.nextLine();
		
		System.out.print("Enter your age: ");
		int age = scanner.nextInt();
		
		System.out.print("Enter your weight: ");
		double weight = scanner.nextDouble();
		
		System.out.print("Are you gay? ");
		boolean gay = scanner.nextBoolean();
		
		scanner.close();
		
		System.out.println("Your name is " + name + " and your age is " + age);
		System.out.print("Your weight is " + weight + "kg and ");
		if(!gay)
		{
			System.out.print("You are straight");
		}
		else
		{
			System.out.print("ha ha gaeeee!");
		}
	}
}
