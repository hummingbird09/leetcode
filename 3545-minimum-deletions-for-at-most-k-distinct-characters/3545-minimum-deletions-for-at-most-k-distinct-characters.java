class Solution {
    public int minDeletion(String s, int k) {
        char[] arr = s.toCharArray();
        HashMap<Character ,  Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i] , map.get(arr[i])+1);
            }
            else{
                map.put(arr[i] , 1);
            }
        }
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int d = map.size() - k;
        if(d <= 0){
            return 0;
        }
        int count = 0;
        for(int i = 0; i<d ; i++){
            count+=list.get(i);
        }
        return count;

    }
}