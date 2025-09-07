public class Searching_2D2 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r=0, c=matrix[0].length-1;
        while(r<matrix.length && c>=0) {
            if(matrix[r][c]==target) return true;
            else if(target>matrix[r][c]) r++;
            else c--;
        }
        return false;
    }

    public static void main(String[] args) {
        Searching_2D2 sol=new Searching_2D2();
        //example 1
            int[][] matrix={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        System.out.println(sol.searchMatrix(matrix,8));
        System.out.println(sol.searchMatrix(matrix,10));
    }
}
