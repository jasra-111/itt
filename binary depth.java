// You are using Java
import java.util.Scanner;
class TreeHeight{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n=sc.nextInt();
        int[] parent=new int[n];
        int[] depths=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=sc.nextInt();
            depths[i]=-1;
        }
        int maxTreeHeight=0;
        for(int i=0;i<n;i++){
            maxTreeHeight=Math.max(maxTreeHeight,getDepth(i,parent,depths));
        }
        System.out.println(maxTreeHeight);
    }
    private static int getDepth(int i,int[] parent,int[] depths){
        if(parent[i]==-1){
            return 0;
        }
        if(depths[i]!=-1){
            return depths[i];
        }
        depths[i]=1+getDepth(parent[i],parent,depths);
        return depths[i];
    }
}
