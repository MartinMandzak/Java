class Solution {
    public int minFlips(String s) {
        String temp = s+s;
        int n = s.length();
        int currentMinimum=n;
        int PatternAWrong=0; int PatternBWrong=0;
        for(int idx = 0; idx < temp.length(); idx++) {
            /*
            Pattern A => '1010101010'
            Pattern B => '0101010101'
             */
            char expectedA = (idx % 2 == 0) ? '1' : '0';
            char expectedB = (idx % 2 == 0) ? '0' : '1';

            if(temp.charAt(idx)!=expectedA){PatternAWrong++;}
            if(temp.charAt(idx)!=expectedB){PatternBWrong++;}

            if(idx >= n){
                int leavingIdx = idx-n;
                char expectedALost = (leavingIdx % 2 == 0) ? '1' : '0';
                char expectedBLost = (leavingIdx % 2 == 0) ? '0' : '1';

                if(temp.charAt(leavingIdx)!=expectedALost){PatternAWrong--;}
                if(temp.charAt(leavingIdx)!=expectedBLost){PatternBWrong--;}
            }

            if (idx >= n-1) {
                currentMinimum = Math.min(currentMinimum, Math.min(PatternAWrong, PatternBWrong));
            }
        }
        return currentMinimum;
    }
    public void main(String[] args){
        String input ="111000";
        System.out.println(minFlips(input));
    }
}