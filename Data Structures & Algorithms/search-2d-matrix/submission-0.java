class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        //compare the number with the first index of each row, like is it between 1 and 10?
        //is it between 10 and 14?

        //maybe if there's m rows, then look at the first index of the m/2th row and if it's less than that, make the end row the row before that
        //if it's more than that, make the start row the row after that
        //once our start and end rows are equal:
        //while loop is done
        //traverse the singular row same way we did lat time

        int srow = 0; // first row
        int endrow = matrix.length - 1; //last row
        int midrow = 0;
        while (srow < endrow) {
            midrow = (srow + endrow + 1) / 2;
            if (matrix[midrow][0] < target) {
                srow = midrow;
            }
            else if (matrix[midrow][0] > target) {
                endrow = midrow - 1;
            }
            else if (matrix[midrow][0] == target) {
                return true;
            }
        }

        for (int i : matrix[srow]) {
            if (i == target) {
                return true;
            }
        }
    return false;
    }
}
