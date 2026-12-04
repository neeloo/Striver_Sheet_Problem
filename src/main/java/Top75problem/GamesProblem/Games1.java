package Top75problem.GamesProblem;

public class Games1 {
    public static void main(String[] args) {
        ///leedcode -55
        int arr[] = { 3,2,1,0,4};
        System.out.println(canJump(arr));

    }

    private static boolean canJump(int[] arr) {
        //greedy approach-instead of checking every possible jump maintains the maximum reachable index
         int maxReach =0;
         for( int i =0; i <arr.length;i++){
             if(i >maxReach){
                 return false;
             }
             maxReach = Math.max(maxReach , i+ arr[i]);
             if(maxReach >= arr.length-1){
                 return true;
             }
         }
        return true;
    }
}
