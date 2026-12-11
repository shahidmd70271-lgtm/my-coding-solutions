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
		    int x = sc.nextInt();
            int y  =sc.nextInt();
            int z = sc.nextInt();
            // int a = ( x<y ? x : y) < z ?  (x<y ? x : y) : z;
            int k = Math.min(x, Math.min(y, z));
            System.out.println(x+y+z-k);
		    
		}

	}
}
