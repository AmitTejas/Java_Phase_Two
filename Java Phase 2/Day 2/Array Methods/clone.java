import java.util.Arrays;
class clone{
    public static void main(String[] args){
        int[] arr={10,20,30};
        int[] arr1=arr.clone();
        System.out.println(Arrays.toString(arr1));
    }
}