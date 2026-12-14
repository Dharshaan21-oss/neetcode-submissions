class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};
        ans[0] = firstBound(nums,target,true);
        if(ans[0]!=-1){
            ans[1] = firstBound(nums,target,false);
        }
        return ans;
        
    }
    public int firstBound(int[] arr,int target, boolean firstIndex){
            int ans = -1;
            int start = 0;
            int end = arr.length-1;
            while(start<=end){
                int mid = start+(end-start)/2;
                if(arr[mid]>target){
                    end=mid-1;
                }
                else if(arr[mid]<target){
                    start = mid+1;
                }
                else{
                    ans = mid;
                    if(firstIndex){
                        end = mid-1;
                    }
                    else{
                        start = mid+1;
                    }
                }
            }
                    return ans;
        }

}
