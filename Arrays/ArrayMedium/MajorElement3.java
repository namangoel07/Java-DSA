package ArrayMedium;

public class MajorElement3 {
    public static int majorElem(int[] nums){
        int vote=0;
        int n=nums.length;
        int major=0;
        for(int i=0;i<n;i++){
            if(vote==0){
                 vote=1;
                 major=nums[i];
            }
            else if(nums[i]==major){
             vote++;
            }
            else{
                vote--;
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]==major){
                count++;
            }
        }
        if(count>n/2){
            return major;
        }
        return -1;
    }
    public static void main(String[] args) {
         int nums[]={2,2,1,1,1,2,2};
         System.out.println(majorElem(nums));
    }
}
