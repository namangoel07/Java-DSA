package BinarySearch.Easy;

public class FloorAndCeil5 {
    public static int floor(int nums[],int x){
       int n=nums.length;
       int low=0;
       int high=n-1;
       int ans=-1;
       while(low<=high){
        int mid=(low+high)/2;
        if(nums[mid]<=x){
            ans=nums[mid];
            low=mid+1;
        }
        else{
          high=mid-1;
        }
       }
       return ans;
    }
    public static int ceil(int nums[],int x){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int ans=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]>=x){
                 ans=nums[mid];
                 high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[]={1,2,4,4,7,8,10};
        int x=5;
        System.out.println("Floor is:"+floor(nums, x)+"Ceil is:"+ceil(nums, x));
    }
}
