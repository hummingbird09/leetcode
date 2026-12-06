class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] updated = new int[nums.length];
        for(int i = 0; i<k ; i++ ){
            updated = simulation(nums);
            nums = updated;
        }
        return updated;


    }
    public int[] simulation(int[] nums){
        int[] updated = new int[nums.length];
        if(nums[0] <= nums[1]){
            updated[0] = nums[0]-1;
        }
        else{
            updated[0] = nums[0];
        }

        if(nums[nums.length-1] > nums[nums.length-2]){
            updated[nums.length-1] = nums[nums.length-1]+1;
        }
        else{
            updated[nums.length-1] = nums[nums.length-1];
        }


        for(int i = 1; i<nums.length-1 ; i++){
            int temp = nums[i];
            if(i>0 && nums[i] > nums[i-1] ){
                temp = temp + 1;
            }
            if( i<nums.length-1 && nums[i] <= nums[i+1]){
                temp = temp-1;
            }
            updated[i] = temp;
            
        }

        return updated;
    }
}