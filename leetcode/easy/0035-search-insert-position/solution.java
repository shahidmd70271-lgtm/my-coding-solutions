class Solution {
    public int searchInsert(int[] a, int target) {
        int n=a.length;
        int i=0,j=n-1;
        int index=-1;
        while(i<=j){
            int mid=(i+j)/2;
            if(a[mid]==target){
                return mid;
            }else if(a[mid]<target){
                index=mid+1;
                i++;
            }else{
                index=mid;
                j--;
            }
        }
        return index;
    }
}