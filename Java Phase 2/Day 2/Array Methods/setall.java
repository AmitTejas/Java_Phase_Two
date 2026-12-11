import java.util.Arrays;
class setall{
    public static void main(String[] args){
        int[] arr=new int[5];
        int[] arr1=new int[9];
        int[] arr2=new int[10];
        System.out.println(Arrays.toString(arr));
        Arrays.setAll(arr,i->(i+1)*10);
        Arrays.setAll(arr1,i->(2*i+1)*100);
        Arrays.setAll(arr2,i->(2*i+2)*1000);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
    }
}