package BinarySearch.Medium;

public class SqrtOfNumber {
    public static int sqrt(int n){
        
        if(n==0 || n==1){
          return 1;
        }
        int low=1;
        int high=n;
        while(low<=high){
            int mid=(low+high)/2;
            if(mid*mid<=n){

                low=mid+1;
            }
           
            else{
                high=mid-1;
            }
        }
       return high;
    }
    public static void main(String[] args) {
        int n=28;
        System.out.println(sqrt(n));
    }
}
