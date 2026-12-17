class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> nummap= new HashMap<>();
        int n= nums.length;

        for(int i=0;i<n;i++){
            nummap.put(nums[i],i);
        }

        for(int i=0;i<n;i++){
            int compliment= target - nums[i];

            if(nummap.containsKey(compliment) && nummap.get(compliment) != i){
                return new int[] {i,nummap.get(compliment)};
            }
        }
        return new int[] {};
    }
}