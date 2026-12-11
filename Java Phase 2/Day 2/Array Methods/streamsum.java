import java.util.Arrays;
class streamsum{
    public static void main(String[] args){
        int[] a={10,20,30,40};
        int sum=Arrays.stream(a).sum();
        System.out.println(sum);
    }
}