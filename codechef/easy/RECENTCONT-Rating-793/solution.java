import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    
		    int N=sc.nextInt();
		    int S1=0, S2=0;
		    while(N-->0)
		    {
		        String M=sc.next();
		        if(M.equals("START38"))
		        {
		              S1++;
		        }
		        else
		        {
		               S2++;
		        }
		    }
		    System.out.println(S1+" "+S2);
		    
		    
		}

	}
}
