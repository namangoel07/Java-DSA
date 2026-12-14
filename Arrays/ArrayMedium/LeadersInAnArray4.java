package ArrayMedium;

import java.util.ArrayList;
import java.util.List;

public class LeadersInAnArray4 {
    public static List<Integer> leader(int[] nums){
      List<Integer> list=new ArrayList<>();
      int n=nums.length;
      
      for(int i=0;i<n;i++){
        int curr=nums[i];
        boolean flag=true;
      for(int j=i+1;j<n;j++){
        if(nums[j]>curr){
            flag=false;
            break;
        }
      }
      if(flag){
        list.add(nums[i]);
      }
      
      }
      return list;
    }
    public static void main(String[] args) {
        int nums[]={1, 2, 5, 3, 1, 2};
        System.out.println(leader(nums));
        
    }
}
