import java.util.Arrays;
class arrsquare{
    public static void main(String[] args) {
    int[] arr={2,5,3,8,6,9};
    int[] num = new int[arr.length];
    for(int i=0;i<arr.length;i++){
        num[i]=arr[i]*arr[i];
    }
    System.out.println(Arrays.toString(num));
    }
}