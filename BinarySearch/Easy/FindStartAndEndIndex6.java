package BinarySearch.Easy;

import java.util.Arrays;

public class FindStartAndEndIndex6 {
    public  static int[] start(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int ans[]={-1,-1};
        while(low<=high){
            int  mid=(low+high)/2;
            if(nums[mid]>=target){
                ans[0]=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        low=0;
        high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]<=target){
                ans[1]=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[]={5,7,7,8,8,10};
        int target=8;
        System.out.println(Arrays.toString(start(nums, target)));
    }
}
