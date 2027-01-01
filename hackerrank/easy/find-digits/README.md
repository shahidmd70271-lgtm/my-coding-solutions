# Find Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

An integer $d$ is a *divisor* of an integer $n$ if the remainder of $n \div d = 0$.  

Given an integer, for each digit that makes up the integer determine whether it is a divisor.  Count the number of divisors occurring within the integer.  

**Example**  
$n = 124$  

Check whether $1$, $2$ and $4$ are divisors of $124$.  All 3 numbers divide evenly into $124$ so return $3$.  

$n = 111$  

Check whether $1$, $1$, and $1$ are divisors of $111$.  All 3 numbers divide evenly into $111$ so return $3$.  

$n = 10$  

Check whether $1$ and $0$ are divisors of $10$.  $1$ is, but $0$ is not.  Return $1$.  

**Function Description**

Complete the *findDigits* function in the editor below.   

findDigits has the following parameter(s):

- *int n*: the value to analyze  

**Returns**  

- *int:* the number of digits in $n$ that are divisors of $n$  

**Input Format**

The first line is an integer, $t$, the number of test cases.		
The $t$ subsequent lines each contain an integer, $n$.  



**Constraints**

$1 \le t \le 15$  
$0 < n < 10^{9}$

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T13:27:31.911Z  

```java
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

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/find-digits/problem)