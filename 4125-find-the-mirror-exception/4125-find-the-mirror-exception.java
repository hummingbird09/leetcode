class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }
        for(int i = 0; i<nums.length ; i++){
            int rev = mirror(nums[i]);
            if(!set.contains(rev)) return nums[i];
        }
        return -1;
    }


    public int mirror(int num){
        int rev = 0;
        while(num != 0){
            int digit = num%10;
            rev = rev*10+digit;
            num = num/10;
        }
        return rev;
    }
}