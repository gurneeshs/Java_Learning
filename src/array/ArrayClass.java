package array;
import java.util.Arrays;

public class ArrayClass {
    public static void arrayMethods(){
        // asList()
        int intArr[] = {10,20,15,22,35};
        System.out.println("Integer Array as List: "+Arrays.asList(intArr) );

        // binarySearch()
        Arrays.sort(intArr);
        int intKey = 22;
        System.out.println(intKey + " found at index " + Arrays.binarySearch(intArr, intKey) );

        // copyOf
        int copArr[] = Arrays.copyOf(intArr,10);
        for(int el:copArr){
            System.out.print(el + " ");
        }
        System.out.println();

        //deepHashCode
        int intArr1[][] = {{10,20,30,40,50}};
        System.out.println("Integer Array: " + Arrays.deepHashCode(intArr1));





    }
    public static void main(String[] args){
        arrayMethods();
    }
}
