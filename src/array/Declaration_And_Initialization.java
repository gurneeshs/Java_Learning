package Arrays;

public class Declaration_And_Initialization {
    public static void declareInitialize(){
        int[] arr;

        // Initializaton
        arr = new int[5];
        int[] arr1 = {1,2,3,4};

        System.out.println(arr.length);
        System.out.println(arr1.length);


    }
    public static void main(String[] args){
        declareInitialize();
    }
}
