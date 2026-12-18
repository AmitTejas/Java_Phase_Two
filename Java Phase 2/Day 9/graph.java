import java.util.*;
public class graph{
    public static void main(String[] args){
        int n=5;
        int[][] edges={{0,1},{0,2},{1,3},{2,4}};
        int[][] graph=new int[n][n];
        for(int[] e:edges){
            graph[e[0]][e[1]]=1;
            graph[e[1]][e[0]]=1;
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }
        int[][] edges1={{0,1},{0,2},{1,3},{2,4}};
        int[][] graph1=new int[n][n];
        for(int[] e:edges1){
            graph1[e[0]][e[1]]=1;
        }
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(graph1[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(graph));
        System.out.println(Arrays.deepToString(graph1));
    }
}