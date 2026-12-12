class ascii{
    public static void main(String[] args){
        for(int i=0;i<26;i++){
            System.out.print((char)(i+65)+" ");
        }
        System.out.println();
        for(int i=0;i<26;i++){
            System.out.print((char)(i+97)+" ");
        }
        System.out.println();
        for(char ch='A';ch<='Z';ch++){
            System.out.print(ch+" ");
        }
        System.out.println();
        for(char ch='Z';ch>='A';ch--){
            System.out.print(ch+" ");
        }
    }
}
