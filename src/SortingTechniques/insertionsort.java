package SortingTechniques;
//IT IS STABLE
public class insertionsort {
    static void main() {
        int [] arr = {56,8,7,-4,12,77,43,21,19,80,-6,43,9,22,1};
        int n = arr.length;
        for(int i=1;i<n;i++) {
            int j=i;
            while (j>0 && arr[j]<arr[j-1]) {
                int temp = arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
        for (int ele : arr)
            System.out.print(ele+" ");
    }
}
