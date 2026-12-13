package Arrays;

public class linearsearch {
    static void main() {
        int[] arr = {34,7,-3,65,89,54,4,77};
        int target = 89;
        boolean flag = false; //assume target not in array
        //IF WE DON'T CREATE FLAG AND IF THERE R MULTIPLE OCCURRENCES OF TARGET IT GETS PRINTED MULTIPLE TIMES
        //OR WE CAN EVEN CREATE A FLAG OF INT TYPE TO STORE POSITION(i)...INITIALIZE WITH -1 INITIALLY INDICATES TARGET NOT FOUND IN ARRAY
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                System.out.println("target "+target+" found at index "+i);
                flag = true;
                break;
            }

        }
        if(!flag) System.out.println("Target not found in array");
    }
}
