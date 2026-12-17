
class Solution {

    static int[][] direction = new int[][]{
        {0,1}, {1,0}, {0,-1}, {-1,0}
    };

    public boolean exist(char[][] board, String word) {

        int n = board.length;
        int m = board[0].length;

        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(word.charAt(0) == board[i][j]){

                    if(dfs(board, word, i, j, 0, visited)){
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word,
                       int i, int j, int index,
                       boolean[][] visited){

        if(index == word.length()) return true;

        int n = board.length;
        int m = board[0].length;
        boolean found = false;
        

        if(i < 0 || j < 0 || i >= n || j >= m ||
           visited[i][j] ||
           word.charAt(index) != board[i][j]){
            return false;
        }

        visited[i][j] = true;

        for(int[] d : direction){

            int nx = d[0] + i;
            int ny = d[1] + j;

            if(dfs(board, word, nx, ny, index + 1, visited)){
                // visited[i][j] = false;
                found = true;
            }
        }

        visited[i][j] = false;

        return found;
    }
}
