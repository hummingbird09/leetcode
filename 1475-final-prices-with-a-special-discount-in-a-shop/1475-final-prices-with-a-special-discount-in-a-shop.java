class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] nums = new int[prices.length];
        for(int i = 0; i<nums.length-1 ; i++){
            int dis = discount(prices,i+1,prices[i]);
            nums[i] = prices[i]-dis;
        }
        nums[n-1] = prices[n-1];
        return nums;

        
    }
    public int discount(int[] nums , int idx , int num){
        for(int i = idx ; i<nums.length ; i++ ){
            if(nums[i]<=num){
                return nums[i];
            }
        }
        return 0;
    }
}