public class recursion1{
    static int count=0,sum=0;
    static int sum(int n){
        sum+=count;
        count++;
        if(count<=n){
            sum(n);
        }
        return sum;
    }
    static int count1=0,sum1=0;
    static int sum1(int n){
        sum1+=count1;
        count1++;
        if(count1>n){
            return sum1;
        }
        return sum1(n);
    }
    public static void main(String[] args){
        System.out.println(sum(5));
        System.out.println(sum1(14));
    }
}