class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int count = 0;
        int max = 0;
        for(int i =0; i< nums.length; i++){
            if(nums[i] == 0 && i ==0 )
                continue;
            else if(nums[i] == 1 && i == nums.length-1){
                count++;
                if(count > max){
                    max = count;
                }
                continue;
            }
            else if(nums[i]==1)
                count++;
            else {
                if(count > max){
                    max = count;
                }
                count = 0;
            }

        }
        return max;
    }
}