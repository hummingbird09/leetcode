class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t > 0 && x<100){
            if(x < 70 && t>= fastRate){
                t = t-fastRate;
                x++; 
               
            }
            else{
                if(t>=slowRate){
                    t = t-slowRate;
                    x++;
                }
                else{
                    break;
                }
                
            }
        }
        return x;
    }
}