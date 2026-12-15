import java.util.ArrayList;
import java.util.List;

class Solution {

    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        List<int[]> res = new ArrayList<>();

        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (land[i][j] == 1 && isNewGroup(land, i, j)) {
                    
                    //check the most +x and -y that have 1
                    int tempi = i; int tempj = j;
                    while(tempi + 1 < rows && land[tempi+1][j]==1 ) {
                        tempi++;
                    }
                    while(tempj + 1 < cols && land[i][tempj + 1]==1 ) {
                        tempj++;
                    }
                    res.add(new int[]{i, j, tempi, tempj});
                }
            }
        }
        return res.toArray(new int[0][]);
    }

    private boolean isNewGroup(int[][] land, int i, int j) {

        boolean topOk = i == 0 || land[i - 1][j] == 0;
        boolean leftOk = j == 0 || land[i][j - 1] == 0;
        return topOk && leftOk;

    }
}