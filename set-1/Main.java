// 5  sets of 10 must be of arrays topic

//Two Sum - Leetcode problem
//Done by Bisu

import java.util.*;

public class Main {
    //by brute force
    static int[] isTwoSum(int a[], int target)
    {
        int n = a.length;
        for(int i = 0; i < n; i++)
        {
            for(int j = i + 1; j < n; j++)
            {
                if(a[i] + a[j] == target)
                {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    } 

    //by optimized method
    static int[] isTwoSum2(int[] a, int target)
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = a.length;
        for(int i = 0; i < n; i++)
        {
            int key = target - a[i];
            if(map.containsKey(key))
            {
                return new int[]{map.get(key), i};
            }
            else
            {
                map.put(a[i], i);
            }
        }
        return new int[]{};
    }
}
