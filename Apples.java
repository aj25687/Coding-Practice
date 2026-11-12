public class Apples{

    public static void main (String [] args){
        int[][] nums = new int[4][4];
        for (int i = 0; i<4; i++){
            for(int j = 0; j<4;j++){
                nums[i][j] = (int)(Math.random()*10) + 1;
            }
        }
        //int r = 4;
        //System.out.println(nums[r+1][4]);
        int[][] hi = new int[nums.length][nums[0].length];
        for (int i = 0; i<nums.length; i++){
            for(int j = 0; j<nums[0].length;j++){
                hi[i][j] = nums[i][j];
            }
        }



    }


}