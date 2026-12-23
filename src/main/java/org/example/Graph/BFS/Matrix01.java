package org.example.Graph.BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Node{
    int row;
    int col;
    int dist;
    Node(int row, int col, int dist){
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}

public class Matrix01 {
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        // code here
        int n = grid.length;
        int m = grid[0].length;
        int dist[][] = new int[n][m];
        Queue<Node> queue = new LinkedList<>();
        boolean vis[][] = new boolean[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                    queue.offer(new Node(i, j, 0));
                    vis[i][j] = true;
                }
            }
        }

        while(!queue.isEmpty()){
            int k = queue.size();
            for(int i = 0; i < k; i++){
                Node curr = queue.poll();
                int row = curr.row;
                int col = curr.col;
                dist[row][col] = curr.dist;
                if(row -1 >= 0 && !vis[row-1][col]){
                    queue.offer(new Node(row-1, col, curr.dist+1));
                    vis[row-1][col] = true;
                }
                if(col + 1 < m && !vis[row][col+1]){
                    queue.offer(new Node(row, col+1, curr.dist+1));
                    vis[row][col+1] = true;
                }
                if(row + 1 < n && !vis[row+1][col]){
                    queue.offer(new Node(row+1, col, curr.dist+1));
                    vis[row+1][col] = true;
                }
                if(col -1 >= 0 && !vis[row][col-1]){
                    queue.offer(new Node(row, col-1, curr.dist+1));
                    vis[row][col-1] = true;
                }
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            ArrayList<Integer> ls = new ArrayList<>();
            for(int j = 0; j < m; j++){
                ls.add(dist[i][j]);
            }
            ans.add(ls);
        }
        return ans;
    }
}
