class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int row = 0;
        int col = 0;
        int rown = matrix.length-1;
        int colm = matrix[0].length-1;
        List<Integer>ans = new ArrayList<>();

        while(row<=rown && col<=colm){
            for(int i=col;i<=colm;i++){
            ans.add(matrix[row][i]);
            }
            row++;
            for(int i=row;i<=rown;i++){
                ans.add(matrix[i][colm]);
            }
            colm--;
            if(row<=rown){
                for(int i=colm;i>=col;i--){
                ans.add(matrix[rown][i]);
                }
                rown--;
            }
            if(col<=colm){
                for(int i=rown;i>=row;i--){
                ans.add(matrix[i][col]);
                }
                col++;
            }
        }

        return ans;

    }
}