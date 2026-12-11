class arrproduct{
    public static void main(String[] args){
        int[] a={2,3,4,5};
        int product=1;
        for(int num:a){
            product*=num;
        }
        System.out.println("Product elements: "+product);
    }
}