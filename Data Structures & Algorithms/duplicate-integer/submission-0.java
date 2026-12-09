class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int len = nums.length;
        int i = 0;
        while(i<len){
            
            if(!set.add(nums[i])){
            return true;
            }
            i++;
        }
        return false;
    }
}