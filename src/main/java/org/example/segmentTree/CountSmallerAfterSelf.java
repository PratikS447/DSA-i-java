package org.example.segmentTree;

import java.util.*;

public class CountSmallerAfterSelf {
    static int segment[];
    public static List<Integer> countSmaller(int nums[]){
        int n = nums.length;
        int sorted[] = nums.clone();
        Arrays.sort(sorted);
        segment = new int[4 * n];
        Map<Integer, Integer> map = new HashMap<>();
        int rnk = 1;
        for (int sort: sorted){
            if(!map.containsKey(sort)){
                map.put(sort, rnk++);
            }
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = n-1; i >= 0; i--){
            int curr_rnk = map.get(nums[i]);
            int ele = query(0, 1, n, 1, curr_rnk -1);
            ans.add(ele);
            update(0, curr_rnk, 1, n);
        }

        Collections.reverse(ans);
        return ans;
    }

    public static int query(int idx, int L, int R, int qL, int qR){
        if (R < qL || L > qR){
            return 0;
        } else if (L >= qL && qR <= R) {
            return segment[idx];
        }else {
            int mid = (L + R)>> 1;
            return query(2*idx + 1, L, mid, qL, qR) + query(2*idx + 2, mid +1, R, qL, qR);
        }
    }

    public static void update(int idx, int pos, int L, int R){
        if(L == R){
            segment[idx]++;
            return;
        }
        int mid = (L + R) >> 1;
        if (pos <= mid){
            update(2*idx + 1, pos, L, mid);
        }else{
            update(2*idx + 2, pos, mid +1, R);
        }
        segment[idx] = segment[2*idx +1] + segment[2*idx +2];
    }
}
