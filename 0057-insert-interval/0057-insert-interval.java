import java.util.*;

class Solution {
    public int[][] insert(int[][] a, int[] interval) {

        List<int[]> res = new ArrayList<>();
        boolean insert = false;
        int start = interval[0];

        for (int i = 0; i < a.length; i++) {

            if (a[i][1] < start) {
                res.add(a[i]);
            }

            else if (a[i][0] > interval[1]) {

                if (insert == false) {
                    res.add(interval);
                    insert = true;
                }

                res.add(a[i]);
            }

            else {
                interval[0] = Math.min(interval[0], a[i][0]);
                interval[1] = Math.max(interval[1], a[i][1]);
            }
        }

        if (insert == false) {
            res.add(interval);
        }

        return res.toArray(new int[res.size()][]);
    }
}