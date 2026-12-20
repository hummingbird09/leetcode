class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        ArrayList<Integer> ans = new ArrayList<>();
       ArrayList<Integer> list = new ArrayList<>();
       for (int x : nums2) {
       list.add(x);
       }

        for(int i = 0 ; i<nums1.length ; i++){
            int index = list.indexOf(nums1[i]);
            int element = findGreater(index , nums2);
            ans.add(element);

        }

        int[] arr = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
             arr[i] = ans.get(i);
        }
        return arr;

        
    }
    public int findGreater(int a , int[] nums){
        int great = nums[a];
        for(int i = a ; i<nums.length ; i++){
            if(nums[i] > great){
               return nums[i];
            }
        }
        return -1;

    }
}