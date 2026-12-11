import java.util.Arrays;
class streamfilter{
    public static void main(String[] args){
        int[] a={1,2,3,4,5,6};
        int[] even=Arrays.stream(a).filter(n->n%2==0).toArray();
        System.out.println(Arrays.toString(even));
        long count=Arrays.stream(a).filter(n->n%2==0).count();
        System.out.println(count);

        int[] odd=Arrays.stream(a).filter(n->n%2!=0).toArray();
        System.out.println(Arrays.toString(odd));
        long count1=Arrays.stream(a).filter(n->n%2!=0).count();
        System.out.println(count1);
    }
}