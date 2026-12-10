class Solution {
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public int[] rearrangeArray(int[] nums, long k) {
        int len = nums.length;
        long totalSum = 0;
        for(int x : nums) totalSum += x;
        
        if(totalSum < k) return nums;
        if(totalSum == k) return new int[0];

        long sum = 0;
        for(int i = 0; i < len; i++){
            sum += nums[i];
            if(sum > k) return nums;

            if(sum == k){
                for(int j = i+1; j < len; j++){
                    if(nums[j] != nums[i]){
                        swap(nums,i,j);
                        return nums;
                    }
                }

                for(int j = i-1; j >= 0; j--){
                    if(nums[j] != nums[i]){
                        swap(nums,i,j);
                        swap(nums,i,i+1);
                        return nums;
                    }
                }
                return new int[0];
            }
        }
        return new int[0];
    }
}