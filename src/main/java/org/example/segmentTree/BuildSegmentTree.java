package org.example.segmentTree;

public class BuildSegmentTree {
    public void BuildTree(int arr[], int segment[], int i, int l, int r){
        if(l == r){
            segment[i] = arr[l];
            return;
        }

        int mid = (l + r) >> 1;
        BuildTree(arr, segment, 2*i + 1, l, mid);
        BuildTree(arr, segment, 2*i + 2, mid + 1, r);

        segment[i] = segment[2*i + 1] + segment[2*i + 2];
    }

    public void update(int segment[],int up_idx, int up_val, int i, int l, int r){
        if (l == r){
            segment[i] = up_val;
            return;
        }

        int mid = (l + r) >> 1;
        if(up_idx <= mid){
            update(segment, up_idx, up_val, 2*i + 1, l, mid);
        }else{
            update(segment, up_idx, up_val, 2*i + 2, mid +1, r);
        }
        segment[i] = segment[2*i + 1] + segment[2*i + 2];
    }

    public int query(int segment[], int st, int ed, int idx, int l, int r){
        if (l > ed || r < st){
            return 0;
        } else if (l >= st && r <= ed) {
            return segment[idx];
        }else{
            int mid = (l + r) >> 1;
            return query(segment, st, ed, 2*idx +1, l, mid) +
                    query(segment, st, ed, 2*idx + 2, mid+1, r);
        }
    }
}
