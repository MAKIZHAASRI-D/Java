package day5Practice;
class MZ {
    public void moveZeroes(int[] nums) {
        int count=0;
        if(nums.length==1) return;
        
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) count++;
        }

        //System.out.println(count);

        while(count>0){
            int index=-1;
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0) {
                    index=i;
                    break;}
            }

            for(int j=index;j<nums.length-1;j++){
                nums[j]=nums[j+1];
                //for(int a:nums){System.out.print(a +" ");}
                //System.out.println();
            }

            //for(int a:nums){System.out.println(a);}
            nums[nums.length-1]=0;
            count--;
        }
    }
}

public class MoveZeroes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
