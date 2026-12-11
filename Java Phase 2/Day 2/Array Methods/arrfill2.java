import java.util.Arrays;
class arrfill2{
    public static void main(String[] args){
        int[] arr={10,20,30,40,50};
        Arrays.fill(arr,1,4,0);
        System.out.println(Arrays.toString(arr));
    }
}