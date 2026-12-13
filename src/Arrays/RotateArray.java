package Arrays;
//ROTATE ARRAY TO LEFT (COUNTER-CLOCKWISE DIRECTION)
public class RotateArray {
    public static void rotateArr(int arr[], int d) {
        int n = arr.length;
        d = d % n; //TO ENSURE d<n and reduce repetitive rotations when d was greater than n
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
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
        int[] arr = {34,6,7,5,21,89,77};
        int d = 3; //no. of steps for rotation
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
