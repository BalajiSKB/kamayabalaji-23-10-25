import java.util.Scanner;
class Findgreatestnumber
{
	public static void main(String[] args)
	{
		Scanner Sc=new Scanner(System.in);
		int a;
		System.out.println("ENTER FIRST NUMBER");
		a=Sc.nextInt();
		int b;
		System.out.println("ENTER SECOND NUMBER");
		b=Sc.nextInt();
		int c;
		System.out.println("ENTER THIRD NUMBER");
		c=Sc.nextInt();
		if(a>b&&a>c)
		{
			System.out.println("first number is greater the value is:"+a);
		}
		else if(b>a&&b>c)
		{
			System.out.println("second number is greater. the value is:"+b);
		}
		else
		{
			System.out.println("third number is greater.the value is:"+c);
		}
	}
}