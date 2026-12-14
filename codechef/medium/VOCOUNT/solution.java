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
		    String s=sc.next();
		    int count=0;
		    for(int i=0;i<s.length();i++){
		        char ch=s.charAt(i);
		        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
		            count++;
		        }
		    }
		    System.out.println(count);
		    
		    
		}

	}
}
