package day5Practice;

class RotArr{
    public void rotate(int[] nums, int k) {
        //int n=1;
        //while(n<=k){
        //    int temp=nums[nums.length-1];
        //    for(int i=nums.length-1;i>0;i--){
        //        nums[i]=nums[i-1];

        //    }
        //    nums[0 ]=temp;
            //for(int a:nums){
            //    System.out.print(a+" ");
            //}
            //System.out.println();
        //    n++;

        //}

        int n=nums.length;
        int q=k%n;

        reverse(nums,0,n-1);
        reverse(nums,0,q-1);
        reverse(nums,q,n-1);

    }

    void reverse(int[] nums, int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;end--;
        }
    }
}

public class RotateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
