//there can only be 1
class Solution {
    public boolean checkOnesSegment(String s) {
        boolean earlyStop = false;
        for(char c : s.toCharArray()){
            if(c == '1' &&earlyStop){
                return false;
            }
            else if (c == '0'){
                earlyStop = true;
            }
        }
        return true;
    }

    public static void main(String[] args){
        String input ="110";
        boolean test = new Solution().checkOnesSegment(input);
        System.out.println(test);
    }
}


