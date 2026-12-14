package BinarySearch.Easy;

public class SearchInsertPosition4 {
    public static int searchpos(int nums[],int target){
        int n=nums.length;
        int ans=n;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            
            if(nums[mid]>=target){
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
        int nums[]={1,2,6,7};
        int target=5;
        System.out.println("Insert Position is:"+searchpos(nums, target));
    }
}
