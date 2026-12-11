import java.util.*;
class rem_dup_from_array{
    public static void main(String[] args){
        int[] arr={1,1,2,2,3,4};
        int n=1;
        for(int i=1;i<arr.length;i++){
            if(n==0 || arr[i]!=arr[n-1]){
                arr[n]=arr[i];
                n++;
            }
        }
        System.out.println("Array after removing duplicates: ");
        System.out.print(Arrays.toString(Arrays.copyOf(arr,n)));
    }
}