package Arrays;

public class Nd_Array {
    public static void NArray(){
        int[][] arr2d = new int[3][5];
        int[][][] arr3d = new int[3][3][3];

        int[][] arr1 = { { 1, 2 }, { 3, 4 } };
        arr2d[0][0] = 3;
        arr2d[0][1] = 5;
        arr2d[0][2] = 7;

        System.out.println(arr2d[0][2]);

    }
    public static void main(String[] args){
        NArray();
    }
}
