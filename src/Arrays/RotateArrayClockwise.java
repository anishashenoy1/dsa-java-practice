package Arrays;
//ROTATE ARRAY TO RIGHT (clockwise)
public class RotateArrayClockwise {
    public static void rotateArr(int arr[], int d) {
        int n = arr.length;
        d = d % n;
        reverse(arr,0,n-d-1);
        reverse(arr,n-d,n-1);
        reverse(arr,0,n-1);

    }
    public static void reverse(int[] arr, int i,int j) {
        while(i<j) {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    static void main() {
        int[] arr = {1,2,3,4,5,6};
        int d = 2; //no. of steps for rotation
        System.out.println("original array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        rotateArr(arr,d);
        System.out.println("rotated array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}


