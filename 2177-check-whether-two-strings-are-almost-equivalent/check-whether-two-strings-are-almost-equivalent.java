class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        if(word1.equals(word2))
        return true;
        int len = word1.length();
        int freq[] = new int [26];

        for(int i =0;i<len;i++){
            freq[word1.charAt(i)-97]++;
            freq[word2.charAt(i)-97]--;
        }
         for(int i =0;i<freq.length;i++){
            if(Math.abs(freq[i])>3)
            return false;
         }
         return true;
    }
}