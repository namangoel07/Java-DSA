package BinarySearch.Fundamentals;

public class LowerBound2 {
    public static int lower(int[] nums,int x){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int ans=n;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=x){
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
        int[] nums={1,2,3,3,7,8,9,9,9,11};
        int x=8;
        System.out.println("Lower bound is at index:"+lower(nums, x));
    }
}
