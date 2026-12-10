class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],i);
        } 
        for(int[] operation : operations){
            int loc = map.get(operation[0]);
            nums[loc] = operation[1];
            map.remove(operation[0]);
            map.put(operation[1],loc);
        }
        return nums;
    }
}