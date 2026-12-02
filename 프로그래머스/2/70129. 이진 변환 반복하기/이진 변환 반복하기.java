class Solution {
    public int[] solution(String s) {
        int num = 0; 
        int ZeroCnt = 0; 
        
        while(!s.equals("1")) {
            int ones = 0;
            for(int i =0; i < s.length(); i++) {
                if (s.charAt(i) == '0') ZeroCnt++;
                else ones++;
            }
            s = Integer.toBinaryString(ones);
            num++;
        }
        int[] answer = {num, ZeroCnt};
        return answer;
    }
}