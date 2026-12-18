class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        Subsequences(0  , nums , res , answer);
        return answer;
    }
    public void Subsequences(int ind , int[] nums, List<Integer> res , List<List<Integer>> answer){
        if(ind >= nums.length){
            answer.add(new ArrayList<>(res));
            return;
        }

        res.add(nums[ind]);
        Subsequences(ind+1 , nums, res, answer);
        res.remove(res.size()-1);
        Subsequences(ind+ 1 , nums, res , answer);
    }
}
