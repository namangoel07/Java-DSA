package BinarySearch.Fundamentals;

public class UpperBound3 {
    public static int upper(int[] nums,int x){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int ans=n;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>x){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums={3,5,8,15,9};
        int x=9;
        System.out.println("Upper bound is at index:"+upper(nums, x));

    }
    
}
