import java.util.Scanner;
public class Perfect
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter n");
	    int n=sc.nextInt();
	    int i=1;
	    int s=0;
	    while(i<n)
	    {
	        if(n%i==0)
	        {
	          s=s+i;  
	        }
	         i++;
	    }
	    if(n==s)
	    {
	        System.out.println("Perfect");
	    }
	    else
	    {
	         System.out.println("Not Perfect");
	        
	    }
	    
	
	}
}
