import java.util.Scanner;

class GFG {
    public static void sum(int n,int s){
        if(n==0){
            System.out.println(s);
            return ;
        }
        s += n;
        sum(n-1,s);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        sum(n,0);
    }
}