import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}
		int t=sc.nextInt();
		int h=n-1,l=0,mid,flag=0;;
		while(l<=h){
		    mid=(h+l)/2;
		    if(arr[mid]==t){
		        flag=1;
		        System.out.println("match found at index "+mid);
		        break;
		    }
		    else if(arr[mid]<t)
		        h=mid-1;
		    else
		        l=mid+1;
		}
		if(flag==0)
		    System.out.println("match not found");
	}
}
