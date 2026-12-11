import java.util.Arrays;
class aslist{
    public static void main(String[] args){
        String[] arr={"Java","Python","SQL"};
        java.util.List<String> list=Arrays.asList(arr);
        System.out.println(list);
    }
}