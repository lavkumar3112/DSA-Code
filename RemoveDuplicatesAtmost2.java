// Input: nums = [1,1,1,2,2,3]
// Output: 5, nums = [1,1,2,2,3,_]

public int removeDuplicates(int[] nums) {
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(k<2 || nums[i]!=nums[k-2]){
                nums[k++]=nums[i];
            }
        }
        return k;
}