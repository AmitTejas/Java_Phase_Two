import java.util.*;
class movezeroes{
    public static void main(String[] args){
        int[] arr={0,1,0,3,12};
        int n=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[n]=arr[i];
                n++;
            }
        }
        while(n<arr.length){
            arr[n]=0;
            n++;
        }
        System.out.println("Array after moving zeroes to the end: ");
        System.out.print(Arrays.toString(arr));
    }
}