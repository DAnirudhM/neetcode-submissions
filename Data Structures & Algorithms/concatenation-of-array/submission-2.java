class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length;
        int[] res = new int[2 * nums.length];
        int pointer = 0;
        for(int i =0; i< res.length; i++){
            if(pointer==nums.length){
                pointer= 0;
            }
            res[i] = nums[pointer];
            pointer++;
        }
        return res;
    }
}