package org.example.segmentTree;

import java.util.ArrayList;

public class RangeSumQuery {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        // cod here
        int n = arr.length;
        int segment[] = new int[4*n];
        buildSegmentTree(arr, segment, 0, 0, n-1);
        ArrayList<Integer> ans = new ArrayList<>();
        // System.out.println(Arrays.toString(segment));
        for(int query[]: queries){
            int ele = result(segment, 0, 0, n-1, query[0]-1, query[1]-1);
            ans.add(ele);
        }
        return ans;
    }

    public void buildSegmentTree(int arr[], int segment[], int i,
                                 int left, int right){
        if(left == right){
            segment[i] = arr[left];
            return;
        }
        int mid = (left + right) >> 1;
        buildSegmentTree(arr, segment, 2*i + 1, left, mid);
        buildSegmentTree(arr, segment, 2*i + 2, mid +1, right);
        segment[i] = segment[2*i + 1] + segment[2*i + 2];
    }

    public int result(int segment[], int idx, int L, int R, int qL, int qR){
        if(R < qL || qR < L){
            return 0;
        }else if(L >= qL && R <= qR){
            return segment[idx];
        }else{
            int mid = (L + R )>> 1;
            return result(segment, 2*idx+1, L, mid, qL, qR) +
                    result(segment, 2*idx+2, mid+1, R, qL, qR);
        }
    }
}
