package ArrayMedium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInAnArray5 {
    public static  List<Integer> leaders(int[] nums){
        int n=nums.length;
        List<Integer> list=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            if(nums[i]>max){
                list.add(nums[i]);
                max=nums[i];
            }
        }
        Collections.reverse(list);
        return list;
    }
    public static void main(String[] args) {
           int nums[]={1, 2, 5, 3, 1, 2};
           System.out.println(leaders(nums));
     
    }
}
