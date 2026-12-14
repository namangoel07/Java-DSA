package ArrayMedium;

public class RearrangeArray7 {
    public static void rearrangeArray(int[] nums)
    {
      int n=nums.length;
      int pos=0;
      int neg=1;
      int rea[]=new int[n];
      for(int i=0;i<n;i++){
        if(nums[i]>0){
            rea[pos]=nums[i];
            pos+=2;
        }
        else{
            rea[neg]=nums[i];
            neg+=2;
        }
      }
      for(int i=0;i<n;i++){
        System.out.print(rea[i]+" ");
      }
    }
    public static void main(String[] args) {
        int nums[]={3,1,-2,-5,2,-4};
        rearrangeArray(nums);

    }
}
