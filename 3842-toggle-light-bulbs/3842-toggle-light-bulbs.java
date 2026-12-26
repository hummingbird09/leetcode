class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] bulbArr = new boolean[100+1];
        for(int i = 1 ; i<bulbArr.length ; i++){
            bulbArr[i] = false;
        }

        for(int i = 0 ; i< bulbs.size() ; i++){
            int index = bulbs.get(i);
            bulbArr[index] = !bulbArr[index];
        }

        for(int i = 0; i<bulbs.size() ; i++){
            int index = bulbs.get(i);
            if(bulbArr[index] == true){
                list.add(index);
            }
        }

        Collections.sort(list);
        List<Integer> unique = list.stream().distinct().toList(); 
        return unique;
    }
}