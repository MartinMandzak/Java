class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.split(" ");
        return words[words.length-1].length();
    }

    public void main(String[] args){
        String s = "Hello World";
        System.out.println(lengthOfLastWord(s));
    }
}