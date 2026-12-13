package Arrays;
//2 pointers approach..(or can even use arr[i] and arr[n-1-i] inside for loop but i RUNS FROM O TO n/2 NOT n!!-another approach)
public class ReverseArray {
    static void main() {
        int[] arr = {45,19,8,3,56,77,90,7,21};
        int n = arr.length;
        int i =0, j= n-1;
        while(i<j) {
            int temp =arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int ele: arr) System.out.print(ele+" ");
        //if u have to reverse certain part of array and not entire array then take those indices as i and j
    }
}
