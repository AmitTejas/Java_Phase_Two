import java.util.Arrays;
class copyof{
    public static void main(String[] args){
        int[] arr={10,20,30};
        int[] arr1=Arrays.copyOf(arr,5);
        int[] arr2=Arrays.copyOf(arr,2);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
    }
}