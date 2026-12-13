package Arrays;

import java.util.Scanner;

public class TwoSum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter target: ");
        int target = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(arr[i]+arr[j]==target) {
                    flag = true;
                }
            }

        }
        if(flag) System.out.println("exists");
        else System.out.println("doesn't exist");
    }
}
