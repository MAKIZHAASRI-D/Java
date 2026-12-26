package day9practice;

public class SquaresOfSortedArray {
	
	public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int p=nums.length -1;
        int[] res = new int[nums.length];

        while(left<=right){
            int leftp = nums[left] * nums[left];
            int rightp = nums[right] * nums[right];
            if(leftp > rightp){
                res[p]=leftp;
                left++;
                p--;
            }else{
                res[p] = rightp;
                right--;
                p--;
            }
        }
        return res;
        
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
