package BinarySearch.Easy;

public class NumberTimeArrayRotated13 {
    public static int counting(int nums[]){
        int n=nums.length;
        int low=0;
        int high=n-1;
        int ans=Integer.MAX_VALUE;
        int index=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[low]<=nums[high]){
                if(nums[low]<ans){
                    index=low;
                    ans=nums[low];
                }
            }
            if(nums[low]<=nums[mid]){
              if(nums[low]<ans){
                   ans=nums[low];
                   index=low;
              }
               low=mid+1;
            }
            else{
               if(nums[mid]<ans){
                ans=nums[mid];
                index=mid;
               }
                high=mid-1;
            }
        }
        return index;
    
        }
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2};
        System.out.println("Number of times Rotated:"+counting(nums));
    }
}
