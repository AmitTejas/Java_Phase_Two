class variableshadowing{
    static int a=10;
    public static void main(String[] args){
        int a=99;
        System.out.println(a);
        System.out.println(variableshadowing.a);
    }
}