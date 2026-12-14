package BinarySearch.Easy;

public class FindOccurrences7 {
    public static int occur(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int start=-1;
        int end=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=target){
                if(nums[mid]==target){
                    start=mid;
                }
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
                if(nums[mid]==target){
                    end=mid;
                }
               low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return end-start+1;
    }
    public static void main(String[] args) {
        int nums[]={1,1,1,1,1,2};
        int target=1;
        System.out.println("Number of occurences are:"+occur(nums, target));

    }
}
