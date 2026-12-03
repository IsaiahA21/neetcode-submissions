class Solution {
    String str;
    int n;
    public int countSubstrings(String s) {
        this.str = s;
        this.n = s.length();
        int res =0;
        for (int i = 0; i < n; i++){
            res+=isPali(i,i); //check odd length
            res+=isPali(i,i+1); //check even length
        }

        return res;
    }

    private int isPali(int left,int right){
        int count =0;
        while (left >=0 && right < n && str.charAt(left) == str.charAt(right)){
            count++;
            right++;
            left--;
        }

        return count;
    }
}
