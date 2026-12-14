package BinarySearch.Easy;

public class SearchInRotatedSorted8 {
    public static int search(int nums[],int target){
        int n=nums.length;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target){
                return mid;
            }
            //left sorted
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid]){
                         high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            //right sorted
            else{
                if(nums[mid]<=target && target<=nums[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[]={7,8,9,1,2,3,4,5,6};
        int target=1;
        System.out.println("Target is at index:"+search(nums, target));
    }
}
