import java.util.Arrays;
class countelement{
    public static void main(String[] args){
        int[] a={8,3,5,3,9,3};
        int x=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==3){
                x++;
            }
        }
        System.out.println(x);

        long count=Arrays.stream(a).filter(n->n==3).count();
        System.out.println(count);

    }
}