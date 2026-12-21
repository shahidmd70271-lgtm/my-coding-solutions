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
		    int a[]=new int[n];
		    int b[]=new int[n];
		    for(int i=0;i<n;i++) a[i]=sc.nextInt();
		    for(int i=0;i<n;i++) b[i]=sc.nextInt();
		    int tara=0,neel=0;
		    int x=0;
		    for(int i=0;i<n;i++){
		        if(a[i]!=0){
		           x++;
		           tara=Math.max(tara,x);
		        }else{
		            
		            x=0;
		            
		            
		        }
		    }
		    int y=0;
		    for(int i=0;i<n;i++){
		        if(b[i]!=0){
		            
		            y++;
		            neel=Math.max(neel,y);
		        }else{
		            
		            y=0;
		        }
		    }
		    if(tara>neel){
		        System.out.println("TARA");
		    }else if(neel>tara){
		        System.out.println("NEEL");
		    }else{
		        System.out.println("DRAW");
		    }
		    
		}

	}
}
