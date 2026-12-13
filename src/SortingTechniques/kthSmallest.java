package SortingTechniques;

public class kthSmallest {
    public static int kthsmallest(int[] arr, int k) {
        int n = arr.length;
        // TC = O(n*k)
        //APPLY SELECTION SORT TILL INDEX K!! K-1 INDEX VALUE IS KTH SMALLEST
        for(int i=0;i<k;i++) { // k passes
            int min = Integer.MAX_VALUE, mindx = -1;
            for(int j=i;j<n;j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    mindx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[mindx];
            arr[mindx] = temp;
        }
        return arr[k-1];
    }

    static void main() {
        int [] arr = {4,7,2,1,45,32,98,66,-3,9,23,17};
        int n = arr.length;
        int k = kthsmallest(arr,7); //ie sort array and return 7th smallest ele
        System.out.println(k);
    }
}
