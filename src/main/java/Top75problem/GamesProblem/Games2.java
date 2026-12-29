package Top75problem.GamesProblem;

public class Games2 {
    public static void main(String[] args) {
        //l-45
        int[] arr ={2,3,1,1,4};
        System.out.println(canJum2(arr));
    }


    private static int canJum2(int[] arr) {
        //return minimum no of jump to reach the last index
        //greedy approach - when we reach current , we must take another jump
        int jump=0;
        int currentEnd =0;
        int fartest =0;
        for( int i =0; i<arr.length-1;i++){
            fartest = Math.max(fartest , i+arr[i]);
            if(i== currentEnd){
                jump++;
                currentEnd = fartest;
            }
        }
        return  jump;
    }


}
