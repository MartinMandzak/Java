
public class swapper {
    //records
    public record row(int[] gridRow, int amountOfZeroes) {}
    //functions
    private static int sortRowsAndCount(row[] rows) {
        int len = rows.length;
        int amtOfSwaps = 0;

        for (int i = 0; i < len; i++) {
            int requiredZeroes = len - 1 - i;
            int j = i;

            // go over all rows, find one with the min+ zero count
            while (j < len && rows[j].amountOfZeroes() < requiredZeroes) {
                j++;
            }
            // couldn't find one
            if (j == len) {
                return -1;
            }
            // else bubble sort
            while (j > i) {
                row temp = rows[j];
                rows[j] = rows[j - 1];
                rows[j - 1] = temp;
                amtOfSwaps++;
                j--;
            }
        }

        return amtOfSwaps;
    }
    private static int minSwaps(int[][] grid){
        row[] weighedRows = new row[grid.length];
        //create weighed rows by the num of relevant zeroes
        for (int i = 0; i < grid.length; i++) {
            int tempCounter = 0;
            //count zeroes, reset after 1
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 0) {
                    tempCounter++;
                } else {
                    tempCounter = 0;
                }
            }
            row weighedRow = new row(grid[i], tempCounter);
            weighedRows[i] = weighedRow;
        }
        return sortRowsAndCount(weighedRows);
    }
    public static void main(String[] args){
        int[][] grid = {
                {0, 0, 1}, {1, 1, 0}, {1, 0, 0}};

        int result = minSwaps(grid);
        System.out.println(result);
    }
}
