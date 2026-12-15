class Solution {
    public int[] findDegrees(int[][] matrix) {
        int s= matrix.length;
        int[] degree= new int[s];
        for(int i=0;i<s;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]==1) degree[j]++;
            }
        }
        return degree;
        
    }
}