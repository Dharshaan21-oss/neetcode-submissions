class Solution {
    public int pivotIndex(int[] nums) {
        int rs = 0;
        int ls=0;
        int idx=0;
        for(int i=0;i<nums.length;i++){
            int curr = i;
            for(int j=i-1;j>=0;j--){
                if(i-1!=-1){
                    ls+=nums[j];
                }
            }
            int curr2 = i+1;
            for(int k=curr2;k<nums.length;k++){
                if(curr2!=nums.length){
                    rs+=nums[k];
                }
            }
             if(ls==rs){
            return i;
        }
        else{
            ls=0;
            rs=0;
            idx = -1;
        }
        }
       
        return idx;
    }
}