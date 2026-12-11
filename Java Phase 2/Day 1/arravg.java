class arravg{
    public static void main(String[] args){
        int[] a={4,7,2,9,6};
        int sum=0;
        float avg=0.0f;
        for(int num:a){
            sum+=num;
        }
        avg=(float)sum/a.length;
        System.out.println("Average of array elements: "+avg);
    }
}