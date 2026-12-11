import java.util.Arrays;
class arrsortrange{
    public static void main(String[] args){
        int[] arr = {50,30,10,20,40};
        int[] newArr = arr.clone();
        Arrays.sort(arr, 1, 3);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(newArr));
    }
}