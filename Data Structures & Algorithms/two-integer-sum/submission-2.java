class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> complimentHash = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            if(complimentHash.containsKey(nums[i])){
                return new int[]{complimentHash.get(nums[i]), i};
            }
            int compliment = target - nums[i];
            complimentHash.put(compliment, i);
        }

        return new int[]{};
    }
}
