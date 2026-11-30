public class KadaneAlgorithm {
    public static void main(String[] args) {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            sum += arr[i];
            maxSum = Math.max(sum,maxSum);

            if(sum<0){
                sum = 0;
            }
        }

        System.out.println("the maximum subarray\'s sum = "+ maxSum);
    }
}


// Kadane's algorithm is simple method to calculate the maximum subarray sum 
// the flow of the algo goes : sum = 0,maxi = integer.min_value, for every iteration 
// the sum is updated to sum += arr[i], and maxsum is updated only if the sum is greater than the maxi,
// and if at any iteration the sum becomes < 0 then sum = 0;
