public class Searching_2D {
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
        Searching_2D sol=new Searching_2D();
        int[][] matrix={
            {1,4,7,11,15},
            {2,5,8,12,19},
            {3,6,9,16,22},
            {10,13,14,17,24},
            {18,21,23,26,30}
        };
        System.out.println(sol.searchMatrix(matrix,5));
        System.out.println(sol.searchMatrix(matrix,20));
    }
}
