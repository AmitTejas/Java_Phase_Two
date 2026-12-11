class firstandlastindex{
    public static void main(String[] args){
        int[] a={8,3,5,3,9,3};
        for(int i=0;i<a.length;i++){
            if(a[i]==3){
                System.out.println("First index of 3 is: "+i);
                break;
            }
        }
        for(int i=a.length-1;i>=0;i--){
            if(a[i]==3){
                System.out.println("Last index of 3 is: "+i);
                break;
            }
        }

    }
}