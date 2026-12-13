class Solution {
    public String reverseWords(String s) {
        
        s = s.trim().replaceAll("\\s+", " ");
        char[] arr =s.toCharArray();
        reverse(arr,0,arr.length-1);
        int strt=0;
        for(int i =0;i<=arr.length;i++){
            if (i == arr.length || arr[i] == ' ') {
                reverse(arr,strt,i-1);
                strt=i+1;
            }
        }
        return String.valueOf(arr);
    }
    public void reverse(char[] arr,int left,int ryt){
        while(left<ryt){
            char temp = arr[left];
            arr[left] = arr[ryt];
            arr[ryt] =temp;
            left++;
            ryt--;
        }
    }

}