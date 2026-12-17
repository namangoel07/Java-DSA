package BinarySearch.Easy;

public class NumberTimeArrayRotated12 {
    public static int count(int nums[]){
        int n=nums.length;
       
        for(int i=0;i<n-1;i++){
            if(nums[i]>nums[i+1]){
                return i+1;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2,3};
        System.out.println(count(nums));
    }
}
