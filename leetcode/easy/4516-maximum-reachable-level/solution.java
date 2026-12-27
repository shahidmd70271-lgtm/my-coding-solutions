class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int count =0;
        while(t>0&&x<100){
            if(x<70&&t>=fastRate){
                count+=fastRate;
                x++;
                t=t-fastRate;
            }
            else if(x>=70&&t>=slowRate){
                t=t-slowRate;
                count+=slowRate;
                x++;
            }else{
                break;
            }
        }
        return x;
    }
}