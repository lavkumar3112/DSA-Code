public List<List<Integer>> threesum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int tar=0;
        for(int i=0;i<nums.length;i++){
            if(i==0||(nums[i]!=nums[i-1])){
                int j=i+1;int k=nums.length-1;
                int newtar=tar-nums[i];
                while(j<k){
                    if(nums[j]+nums[k]==newtar){
                        result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                        while(j<k && nums[j]==nums[j+1]) j++;
                        while(j<k && nums[k]==nums[k-1]) k--;
                        j++;
                        k--;
                    }
                    else if(nums[j]+nums[k]>newtar) k--;
                    else j++;
                }
            }
        }
        return result;
    }