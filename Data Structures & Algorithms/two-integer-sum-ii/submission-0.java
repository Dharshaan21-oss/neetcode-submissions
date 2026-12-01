class Solution {
    public int[] twoSum(int[] numbers, int target) {
        ArrayList<Integer> arr = new ArrayList<>();
        int l=0;
        int r = numbers.length-1;
        while(arr.size()<=2){
            if(numbers[l]+numbers[r]==target){
                arr.add(l+1);
                arr.add(r+1);
            }
            else if(numbers[l]+numbers[r]<target){
                l++;
            }
            else{
                
                r--;
            }
        }
        return new int[]{arr.get(0),arr.get(1)};
    }
}