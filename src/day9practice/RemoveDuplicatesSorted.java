package day9practice;

public class RemoveDuplicatesSorted {
	
	public int removeDuplicates(int[] nums) {
        int start = 1;
        int end = 1;
        if(nums.length == 2){
            if(nums[0]==nums[1]){
                return 1;
            }else{
                return 2;
            }
        }
        while(end < nums.length){
            if(nums[end] != nums[end-1]){
                nums[start]=nums[end];
                start++;
            }
            end++;
        }

        return start;
        
        
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
