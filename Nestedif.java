import java.util.Scanner;
class Nestedif
{
	public static void main(String[] args)
	{
		Scanner Sc=new Scanner(System.in);
		int a;
		System.out.println("ENTER A NUMBER");
		a=Sc.nextInt();
		if(a%2==0)
		{
			if(a>0)
			{
				System.out.println("NUMBER IS even number and also a POSITIVE  number");
			}
			else
			{
				System.out.println("NUMBER IS even number and a NEGATIVE number");
			}
		}
		else
		{
			if(a<0)
			{
				System.out.println("NUMBER IS ODD ALSO NEGATIVE NUMBER");
			}
			else
			{
				System.out.println("number is odd  also postive number");
			}
		}
}	}