package day9practice;

public class RemoveElement {
	
	public int removeElement(int[] nums, int val) {
        int start =0;
        int end = 0;
        int c = 0;
        while(end<nums.length){
            if(nums[end] != val){
                nums[start]=nums[end];
                start++;c++;
            }
            end++;
        }
        return c;
        
        
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
