class Solution {
    public boolean divisorGame(int n) {
        int i=1;
        int ans = 0;
        while(i<n){
            if(n%i==0){
                ans++;
                n -= i;
            }
            else{
                i++;
            }
        }
        if(ans % 2 != 0){
            return true;
        }
        return false;
    }
}