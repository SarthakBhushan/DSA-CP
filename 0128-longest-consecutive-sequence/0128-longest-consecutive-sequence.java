class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        if (n==0) return 0;
        int maxStreak =1;
        int currStreak =1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            else if(nums[i] == nums[i-1] +1){
                currStreak++;
            }
            else{
                currStreak =1;
            }
            maxStreak = Math.max(maxStreak, currStreak);
        }
        return maxStreak;
    }
}