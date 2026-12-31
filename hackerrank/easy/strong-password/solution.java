import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'minimumNumber' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. STRING password
     */

    public static int minimumNumber(int n, String s) {
    // Return the minimum number of characters to make the password strong
        int lcount=1,ucount=1,dcount=1,scount=1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch>=65&&ch<=90){
                if(ucount==1)
                ucount--;
            }else if(ch>=97&&ch<=122){
                if(lcount==1)
                lcount--;
            }else if(ch>=48&&ch<=57){
                if(dcount==1)
                dcount--;
            }else{
                if(scount==1)
                scount--;
            }
        }
        int ans=0;
        if(n<6){
            int total=(6-n)-(dcount+ucount+lcount+scount);
            if(total>0){
                return (6-n);
            }else{
                ans=(6-n)+Math.abs(total); 
            }
        }else{
            ans=dcount+ucount+lcount+scount;
        }
        return ans;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        String password = bufferedReader.readLine();

        int answer = Result.minimumNumber(n, password);

        bufferedWriter.write(String.valueOf(answer));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
