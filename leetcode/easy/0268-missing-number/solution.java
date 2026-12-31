class Solution {
    public int missingNumber(int[] a) {
        int sum=0;
        int n=a.length;
        for(int i=0;i<n;i++){
            sum+=a[i];
        }
        int missing=(n*(n+1)/2)-sum;
        return missing;
    }
}