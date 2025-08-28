import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int rev=0;
		int t=n;
		while(n!=0)
		{
		    rev=(rev*10)+(n%10);
		    n/=10;
		}
		if(t==rev)
		System.out.print(t+" is a Palindrome");
		else
		System.out.print(t+" is not a Palindrome");
	}
}
