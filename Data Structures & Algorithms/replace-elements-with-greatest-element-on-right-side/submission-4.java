class Solution {
    public int[] replaceElements(int[] arr) {
        int max = -1;
        int n = arr.length-1;

        for(int i =n  ; i>=0 ; i--){
            int current = arr[i];
            arr[i] = max;
            // if(current > max){
            // max = current;
            // }
            max = Math.max(max, current);
        }
     return arr;   
    }
}
