import java.util.Arrays;
class streamminmax{
    public static void main(String[] args){
        int[] a={40,10,30,20};
        int min=Arrays.stream(a).min().orElse(0);
        int max=Arrays.stream(a).max().orElse(0);
        System.out.println(min);
        System.out.println(max);
    }
}