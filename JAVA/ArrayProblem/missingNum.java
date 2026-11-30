import java.util.*;

public class missingNum {
    public static void main(String[] args) {
        // in this given that we have an array which ahs elements from 1 - n given and
        // numsbers are dupliactes in array and we have to find missing elements:
        // approach babbar we will sort the array and comapre the
        // index+1 with the num at that index if it doesn't match return that index+1.

        int[] arr = { 1, 4, 4, 5, 2, 2 };

        List<Integer> missingArray = missingNumInArray(arr);

        System.out.println(missingArray);

    }

    public static List<Integer> missingNumInArray(int[] nums) {
        List<Integer> miss = new ArrayList<>();
        

        for (int i = 1; i <= nums.length; i++) {
            if(nums[Math.abs(nums[i]-1)] >= 0){
               nums[Math.abs(nums[i]-1)] = -nums[Math.abs(nums[i]-1)];
            }

        }

        for(int i=0;i<nums.length;i++){
            if(nums[i] < 0){
                miss.add(i);
            }
        }
        return miss;
    }
}
