// class Solution {
//     public int[] getConcatenation(int[] nums) {
//         int len = nums.length;
//         int[] res = new int[2 * len];
//         int pointer = 0;
//         for(int i =0; i< res.length; i++){
//             if(pointer==len){
//                 pointer= 0;
//             }
//             res[i] = nums[pointer];
//             pointer++;
//         }
//         return res;
//     }
// }


class Solution {
    public int[] getConcatenation(int[] nums) {
        var sizeOfArray = nums.length;
        var pointer = 0;
        int[] numsAns = new int[sizeOfArray*2];
        for(int i = 0; i<sizeOfArray*2; i++){
            if(pointer>=sizeOfArray){
                pointer = 0;
            }
            numsAns[i]= nums[pointer];
            pointer++;
        }
        return numsAns;
    }
}