class Solution {
    public int[] searchRange(int[] nums, int target) {
        //brute force will be linear search
        // int min=-1;
        // int max=-1;

        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==target){
        //         if(min==-1){
        //             min=i;
        //         }

        //         max=i;
        //     }
        // }

        // return new int[]{min,max};

        //as mentioned in the question we have to solve this in logn time complexity, so we have to use binary search here.
        //according to me i can use two binary search here for each min and max index of target value;

        int l1=0;
        int r1=nums.length-1;
        int ans1=-1;
        while(l1<=r1){
            int mid=l1+(r1-l1)/2;

            if(nums[mid]==target){
                ans1=mid;
                r1=mid-1;
            }
            else if(nums[mid]<target){
                l1=mid+1;
            }
            else{
                r1=mid-1;
            }
        }

        int l2=0;
        int r2=nums.length-1;
        int ans2=-1;
        while(l2<=r2){
            int mid=l2+(r2-l2)/2;

            if(nums[mid]==target){
                ans2=mid;
                l2=mid+1;
            }
            else if(nums[mid]<target){
                l2=mid+1;
            }
            else{
                r2=mid-1;
            }
        }


        return new int[]{ans1,ans2};

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna