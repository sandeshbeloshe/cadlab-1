Class solutions{
    public boolean containsDuplictes(int[] nums){
        HashSet<Integer> set  = new HashSet<>();
        for (int i = 1; i <= nums.length; i++)
        {
            if (set.contains(nums[i])){
                return true;
            }
            else{
                set.add(nums[i]);
            }
        }  
        return false;
    }
}