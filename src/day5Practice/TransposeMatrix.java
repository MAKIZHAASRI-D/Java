package day5Practice;
class TransposeM {
    public int[][] transpose(int[][] matrix) {

        int[][] result = new int[matrix[0].length][matrix.length];

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                result[j][i] = matrix[i][j];
            }
        }

        return result;
        
    }
}
public class TransposeMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
