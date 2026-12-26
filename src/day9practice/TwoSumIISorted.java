package day9practice;

public class TwoSumIISorted {
	
	public int[] twoSum(int[] numbers, int target) {
        int p1=0,p2=numbers.length-1;
        int sum=0;
        while(p1<p2){
            sum = numbers[p1] + numbers[p2];
            //System.out.print(sum+" ");
            if(sum == target){
                return new int[] {p1+1,p2+1};
            }
            else if(sum<target){
                p1++;
            }else{
                p2--;
            }
            
        }

        return new int[] {};
        
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
