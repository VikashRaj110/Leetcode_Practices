class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n =nums.length;
       int leftMost = findleftMost(nums,target,n);
       int rightMost = findRightMost(nums,target,n);
    
        return new int [] {leftMost,rightMost};

    }

        public int findRightMost(int []nums,int target,int n){
        int s = 0;
        int e = n-1;
        int right_most =-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(nums[mid]==target){
              right_most = mid;
              s = mid+1;
            }
            else if(nums[mid]<target){
                s= mid+1;
            }
            else {
                e= mid-1;
            }
        }
        return right_most;
        }
         public int findleftMost(int []nums,int target,int n){
             int s = 0;
             int e = n-1;
             int left_most =-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(nums[mid]==target){
              left_most = mid;
              e =mid-1;
            }
            else if(nums[mid]<target){
                s= mid+1;
            }
            else {
                e= mid-1;
            }
        }
           return left_most;
    }
}
