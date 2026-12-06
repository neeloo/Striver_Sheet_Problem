package Top75problem.GamesProblem;

import java.util.LinkedList;
import java.util.Queue;

public class Games3 {
    public static void main(String[] args) {
        //l-1306
        //we can jump i-arr[i] pr i+arr[i]
        int [] arr = {4, 2, 3, 0, 3, 1, 2};
        int i = 5;
        System.out.println(canjump3(arr, i));

    }

    private static boolean canjump3(int[] arr, int i) {
        //graph traversal problem
        boolean [] vis = new boolean[arr.length];
       // return dfs(arr, i, vis);
        return bfs(arr, i , vis);

    }

    private static boolean bfs(int[] arr, int i, boolean[] vis) {
        Queue<Integer>q = new LinkedList<>();
        q.add(i);
        vis[i]= true;
        while(!q.isEmpty()){
            int idx = q.poll();
            if(arr[idx]==0){
                return true;
            }
            int l=i- arr[idx];
            int r= i+arr[idx];
            if( l >=0 && !vis[l]){
                vis[l]=true;
                q.add(l);
            }
            if(r<arr.length && !vis[r]){
                vis[r]= true;
                q.add(r);
            }
        }
        return false;
    }

    private static boolean dfs(int[] arr, int i, boolean[] vis) {
        if (i < 0 || i >= arr.length || vis[i]) {
            return false;
        }
        if (arr[i] == 0) {
            return true;
        }
        vis[i] = true;
        int left = i - arr[i];
        int right = i + arr[i];
        return dfs(arr, left, vis) || dfs(arr, right, vis);
    }

}
