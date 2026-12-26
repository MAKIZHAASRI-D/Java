package day9practice;

public class MoveZeroes {
	
	public void moveZeroes(int[] nums) {
        int pos = 0;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp  = nums[pos];
                nums[pos] = nums[i];
                nums[i] = temp;
                pos++;
            }
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
