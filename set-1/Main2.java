//input matrix and do additon, subtraction and mulitplication
//Done by Bisu;

import java.util.*;

public class Main2 {
    static Scanner input = new Scanner(System.in);

    static int[][] inputMatrix(int rows, int cols)
    {
        int[][] mat = new int[rows][cols];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                System.out.printf("Enter Matrix[%d][%d]", i + 1, j + 1);
                mat[i][j] = input.nextInt();
            }
        }

        return mat;
    }
    
    static int[][] add(int[][] mat1, int[][] mat2)
    {
        int rows = mat1.length;
        int cols = mat1[0].length;

        int[][] result = new int[rows][cols];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
        }

        return result;
    }

    static int[][] subtract(int[][] mat1, int[][] mat2)
    {
        int rows = mat1.length;
        int cols = mat1[0].length;

        int[][] result = new int[rows][cols];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                result[i][j] = mat1[i][j] - mat2[i][j];
            }
        }
        return result;
    }

    static int[][] multiply(int[][] mat1, int[][] mat2)
    {
        //Validation
        if(mat1 == null || mat2 == null)
        {
            return new int[][]{};
        }

        if(mat1.length == 0 || mat2.length == 0)
        {
            return new int[][]{};
        }

        if(mat1[0].length != mat2.length)
        {
            return new int[][]{};
        }

        int rows = mat1.length;
        int cols = mat2[0].length;
        int iters = mat1[0].length;

        int[][] result = new int[rows][cols];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                int sum = 0;// instead of directly using result[i][j] because array variable will be called after every iteration more frequently so creating a sum variable is beneficial
                for(int k = 0; k < iters; k++)
                {
                    sum += mat1[i][k] * mat2[k][j];
                }
                result[i][j] = sum;
            }
        }

        return result;
    }

    static int[][] transpose(int[][] mat)
    {
        if(mat == null)
        {
            return new int[][]{};
        }

        if(mat.length == 0)
        {
            return new int[][]{};
        }

        if(mat[0].length == 0)
        {
            return new int[][]{};
        }

        int rows = mat.length;
        int cols = mat[0].length;

        int[][] newMat = new int[cols][rows];

        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                newMat[j][i] = mat[i][j];
            }
        }
        return newMat;
    }
}
