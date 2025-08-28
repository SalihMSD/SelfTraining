import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int a=sc.nextInt();
	    int s=a*a;
	    int sum=0;
	    while(s!=0)
	    {
	        sum+=s%10;
	        s/=10;
	    }
	    if(a==sum) System.out.print(a+" is a Neon number");
	    else System.out.print(a+" is not a Neon number");
	    }
}
