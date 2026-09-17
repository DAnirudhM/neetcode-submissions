class Solution {
    public int removeElement(int[] nums, int val) {
         if(nums == null || nums.length == 0) {
            return 0;
        }

      int left = -1;
        

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == val) {
                if (left == -1) {
                    left = i;
                    
                } 

            } else {
                if (left > -1) {
                    nums[left] = nums[i];
                    left++;
                    
                }
            }
        }
        if(left == -1) {
            return nums.length;
        }
        return left;
    }
}