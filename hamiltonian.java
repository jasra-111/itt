// You are using Java
import java.util.*;
class HamiltonianCycle{
    private int V;
    private int[] path;
    private int[][]graph;
    public void findCycle(int[][] g,int v){
        this.V=v;
        this.graph=g;
        this.path=new int[V];
        Arrays.fill(path,-1);
        path[0]=0;
        if(solve(1)){
            printSolution();
        }
        else{
            System.out.println("Hamiltonian path does not exist");
        }
    }
    private boolean isSafe(int v,int pos){
        if(graph[path[pos-1]][v]==0){
            return false;
        }
        for(int i=0;i<pos;i++){
            if(path[i]==v){
                return false;
            }
        }
        return true;
    }
    private boolean solve(int pos){
        if(pos==V){
            return graph[path[pos-1]][path[0]]==1;
        }
        for(int v=1;v<V;v++){
            if(isSafe(v,pos)){
                path[pos]=v;
                if(solve(pos+1)){
                    return true;
                }
                path[pos]=-1;
            }
        }
        return false;
    }
    private void printSolution(){
        for(int i=0;i<V;i++){
            System.out.println(path[i]+"");
        }
        System.out.println(path[0]);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n=sc.nextInt();
        int[][] adjMatrix=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                adjMatrix[i][j]=sc.nextInt();
            }
        }
        HamiltonianCycle ham=new HamiltonianCycle();
        ham.findCycle(adjMatrix,n);
        sc.close();
    }
}