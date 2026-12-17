// Last updated: 12/17/2026, 9:06:12 AM
1class Solution {
2    public List<String> summaryRanges(int[] nums) {
3        List<String> result=new ArrayList<>();
4        if(nums.length==0)
5        return result;
6        int start=nums[0];
7        for(int i=1;i<=nums.length;i++){
8            if(i==nums.length||nums[i]!=nums[i-1]+1){
9                if(start==nums[i-1]){
10                    result.add(String.valueOf(start));
11                }
12                else{
13                    result.add(start+"->"+nums[i-1]);
14                }
15                if(i<nums.length)
16                start=nums[i];
17            }
18        }
19        return result;
20    }
21}