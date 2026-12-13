package Arrays;

public class segregate0sand1s {
    static void segregate0and1(int[] arr) {
        int n=arr.length;
        int i=0 , j= n-1;
        while(i<j) {
            if(arr[i]==0) i++;
            else if(arr[j]==1) j--;
            else if(arr[i]==1 && arr[j]==0) {
                arr[i] = 0;
                arr[j]=1;
                i++;
                j--;
            }
        }
    }
    static void main() {
        int [] arr = {0,1,0,1,0,0,1,1,1,0};
        segregate0and1(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

        }
    }
}
