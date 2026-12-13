package Arrays;
import java.util.*;
import java.util.Vector;

public class AddingOneArrayList {
    // Function for adding one to the number represented by the array
   static Vector<Integer> addOne(int[] arr) {
        Vector<Integer> ans = new Vector<>();
        int n = arr.length;
        int carry =1;
        for(int i=n-1;i>=0;i--) {
            if(arr[i]+carry <= 9) {
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else { //arr[i]+carry=10
                ans.add(0);
                carry = 1;
            }
        }
        if (carry==1) ans.add(1);
        Collections.reverse(ans);
        return ans;

    }
    static void main() {
        int [] arr = {9,9,9};
         Vector<Integer> ans = addOne(arr);
        System.out.println(ans); //arraylist/ vectors can b printed directly without for loop

    }
}
