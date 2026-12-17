public class fibonacci{
    public static void main(String[] args){
        int first=0,second=1;
        for(int i=0;i<10;i++){
            int temp=first+second;
            System.out.println(first+" ");
            first=second;
            second=temp;
        }
    }
}