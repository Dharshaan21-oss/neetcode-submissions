class Solution {
    public int countPrimes(int n) {
        int pc = 0;
        boolean[] boo = new boolean[n];
        for(int i=2;i<n;i++){
            if(!boo[i]){
                pc++;
                for(long mult = (long)i*i;mult<n;mult+=i){
                    boo[(int) mult] = true;
                }
            }
        }
        return pc;
    }
}