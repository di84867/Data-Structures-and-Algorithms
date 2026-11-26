import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;

class subarray{
    public void printSubArray(int arr[], int n){
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int total=0;
                for(int k=i;k<=j;k++){
                    total+=arr[k];
                }
                int ans=Integer.MIN_VALUE;
                ans=Math.max(ans,total);
                System.out.println(ans);
            }
        }
    }
    public static void main(String[] xyz){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> al=new ArrayList<Integer>();
        for(int i=0;i<n;i++){
            al.add(sc.nextInt());
        }  
        printSubArray(al,n); 
    }
}