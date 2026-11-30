package Sorting.practice;
import java.util.*;

public class Selection {
    public static void main(String[] args) {
        int[] arr = {7,5,3,8,6,2,1};
        for(int i=0; i<arr.length-1; i++){
            int min = i;

            for(int j=i+1; j<arr.length; j++){
                if(arr[j] < arr[min]){
                    int t = arr[min];
                    arr[min] = arr[j];
                    arr[j] = t;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
