package BinarySearch.Easy;

public class MinimumInRotatedSorted10 {
    public static int min(int nums[]){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
          if(nums[i]>nums[(i+1)]){
            return nums[i+1];
          }
        }
        return nums[0];
    }
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2};
        System.out.println(min(nums));
    }
}
