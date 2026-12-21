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
		     int freq[]=new int[11];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		        freq[a[i]]++;
		    } 
		    int cnt[]=new int[n+1];
		    for(int i=1;i<=10;i++){
		        if(freq[i]>0)
		        cnt[freq[i]]++;
		    }
		    int max=0;
		    int ans=0;
		    for(int i=1;i<=n;i++){
		        if(cnt[i]>max){
		            max=cnt[i];
		            ans=i;
		        }
		    }
		    System.out.println(ans);
		   
		    
		    
		    
		}

	}
}
