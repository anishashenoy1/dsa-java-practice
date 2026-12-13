package SortingTechniques;
//IT IS STABLE
public class bubblesort {
    static void main() {
        int [] arr = {4,7,2,1,45,32,98,66,-3,9,23,17};
        int n = arr.length;
        // Bubble Sort Optimised - after each pass if array gets sorted or already sorted then check it and break loop
        for(int i=0;i<n-1;i++){ // n-1 passes
            int swaps = 0;
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaps++;
                }
            }
            if(swaps==0) break;
        }
        for (int ele : arr)
            System.out.print(ele+" ");
    }
}
