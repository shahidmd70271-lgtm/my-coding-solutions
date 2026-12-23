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
		    int n=sc.nextInt();
		    String s=sc.next();
		    int score=0,count=0;
		    for(int i=0;i<n;i++){
		        char ch=s.charAt(i);
		        if(ch=='1'){
		            count++;
		            
		            if(count>1){
		                score+=2;
		            }else{
		                score++;
		            }
		            
		        }else{
		            count=0;
		        }
		    }
		    System.out.println(score);
		    
		}

	}
}
