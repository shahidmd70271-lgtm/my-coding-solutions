import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            
        int n=sc.nextInt();
        int org=n,count=0;
        while(n>0){
            int d=n%10;
            n=n/10;
            if(d!=0){
                
            if(org%d==0){
                count++;
            }
            }
        }
        System.out.println(count);
        }
    }
}
