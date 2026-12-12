class revstring2pointer{
    public static void main(String[] args){
        String s="Hello";
        int left=0,right=s.length()-1;
        char[] ch=s.toCharArray();
        for(int i=0;i<ch.length;i++){
             char temp=ch[left];
             ch[left]=ch[right];
             ch[right]=temp;
        }
        System.out.println(ch);
    }
}
