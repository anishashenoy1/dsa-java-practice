package SortingTechniques;
import java.util.Arrays;
public class twosum {
   static boolean twoSum(int arr[], int target) {
        Arrays.sort(arr); // time = nlogn , space = n
        int i=0,j=arr.length-1;
        while(i<j){ // time = n
            if(arr[i]+arr[j]==target) return true;
            else if(arr[i]+arr[j]>target) j--;
            else if(arr[i]+arr[j]<target) i++;
        }
        return false;
    }

    static void main() {
        int [] arr = {4,7,2,1,45,32,98,66,-3,9,23,17};
        int n = arr.length;
        boolean f = twoSum(arr,110);
        System.out.println(f);
    }
}
