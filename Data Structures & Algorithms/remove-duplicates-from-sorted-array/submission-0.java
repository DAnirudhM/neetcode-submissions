class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> refMap = new HashSet<>();
        int[] tempArry = new int[nums.length];
        int tempIndex = 0;


        for (int i = 0; i < nums.length; i++) {
            if (!refMap.contains(nums[i])) {
                refMap.add(nums[i]);
                tempArry[tempIndex]= nums[i];
                tempIndex++;
            }
        }

        for (int i = 0; i < refMap.size(); i++) {
            nums[i] = tempArry[i];
        }

        return refMap.size();
    

    }
}