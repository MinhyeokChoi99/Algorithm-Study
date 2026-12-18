class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i = 0; i < n / 2 ; i ++) {
            for(int j = 0 ; j < (n + 1) / 2; j ++) {
            int currentR = i;
            int currentC = j;
            int prev = matrix[currentR][currentC];
                for(int k = 0; k < 4; k++) {
                    int nextR = currentC;
                    int nextC = n - currentR - 1;
                    int tmp = matrix[nextR][nextC];
                    matrix[nextR][nextC] = prev;
                    prev = tmp;
                    currentR = nextR;
                    currentC = nextC;
                }
            }
        }
    }
}
