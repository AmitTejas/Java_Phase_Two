import java.util.Arrays;
class streamminandmax{
    public static void main(String[] args){
        int[] a={40,10,30,20};
        int min=Arrays.stream(a).min().orElse(0);
        System.out.println(min);
    }
}