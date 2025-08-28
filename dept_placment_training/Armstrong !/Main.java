import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int copy=n;
		int n1=n;
		int c=0;
		while(n!=0){
		    int ld=n%10;
		    n=n/10;
		    c++;
		}
		int sum=0;
		while(copy!=0){
		    int ld=copy%10;
		    copy=copy/10;
		    sum+=Math.pow(ld,c);
		}
		if(sum==n1)
		    System.out.println("Armstrong");
		else
		    System.out.println("not an armstrong");
	}
}
