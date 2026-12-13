package SortingTechniques;
//IT IS NOT STABLE
public class selectionsort {
    static void main() {
        int [] arr = {4,7,2,1,45,32,98,66,-3,9,23,17};
        int n = arr.length;
        for(int i=0;i<n-1;i++) { // n-1 passes
            int min = Integer.MAX_VALUE;
            int mindx = -1; // we need to store index of minimum element and swap it with first ele of unsorted part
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
        for (int ele : arr)
            System.out.print(ele+" ");
    }
}
