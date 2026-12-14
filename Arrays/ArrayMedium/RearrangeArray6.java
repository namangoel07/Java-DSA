package ArrayMedium;

public class RearrangeArray6 {
    public static void rearrange(int[] nums){
      int n=nums.length;
      int pos[]=new int[n/2];
      int j=0;
      int neg[]=new int[n/2];
      int k=0;
      for(int i=0;i<n;i++){
        if(nums[i]>=0){
            pos[j++]=nums[i];
        }
        else{
            neg[k++]=nums[i];
        }
      }
      int re[]=new int[n];
      for(int i=0;i<n/2;i++){
        re[2*i]=pos[i];
        re[2*i+1]=neg[i];
      }
      for(int i=0;i<n;i++){
        System.out.print(re[i]+" ");
      }
    }
    public static void main(String[] args) {
        int nums[]={3,1,-2,-5,2,-4};
        rearrange(nums);
    }
}
