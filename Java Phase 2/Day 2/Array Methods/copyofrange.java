import java.util.Arrays;
class copyofrange{
    public static void main(String[] args){
        int[] arr={10,20,30,40,50};
        int[] arr1=Arrays.copyOfRange(arr,1,4);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr1));
    }
}