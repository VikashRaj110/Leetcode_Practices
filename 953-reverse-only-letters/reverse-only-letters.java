class Solution {
    public String reverseOnlyLetters(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int st =0;
        int e = n-1;
        while(st<e){
            if(!Character.isLetter(arr[st])){
                st++;
            }
            else if (!Character.isLetter(arr[e])){
                e--;
            }
            else {
                char temp = arr[st];
                arr[st]= arr[e];
                arr[e] = temp;
                st++;
                e--;
            }

        }
       return new String(arr);
        
    }
}