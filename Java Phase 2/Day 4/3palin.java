class palin3{
    public static void main(String[] args){
        for(int i=100;i<=999;i++){
            int num=i;
            int n=num,rev=0;
            while(n>0){
                int number=n%10;
                rev=rev*10+number;
                n=n/10;
            }
            if(num==rev){
                System.out.println(num);
            }
        }
    }
}