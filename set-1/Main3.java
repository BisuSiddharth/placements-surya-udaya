public class Main3 {
    static boolean checkIdMat(int[][] mat)
    {
        //Validation
        if(mat == null)
        {
            return false;
        }

        if(mat.length == 0)
        {
            return false;
        }

        if(mat[0].length == 0)
        {
            return false;
        }

        int rows = mat.length;
        int cols = mat[0].length;

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                if(i == j && mat[i][j] != 1)
                {
                    return false;
                }
                if(i != j && mat[i][j] != 0)
                {
                    return false;
                }
            }
        }

        return true;
    }
}
