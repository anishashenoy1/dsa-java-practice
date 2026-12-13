package Arrays;

public class MergeTwoSortedArrays {
    static void merge (int [] c,int[] a,int[] b) {
        int i =0,j=0,k=0;
        while(i<a.length && j<b.length) {
            if(a[i] < b[j]) {
                c[k++] = a[i++];
            }
            else {
                c[k++] = b[j++];
            }
        }
        // iske baad koi ek array khatam hojata hai so dusre array ke elements as it is c mein lagenge
        while(i<a.length) {
            c[k++] = a[i++];
        }
        while(j<b.length) {
            c[k++] = b[j++];
        }
    }
    static void main() {
        int[] a = {2,3,5,7,8,9,12,16};
        int[] b= {1,3,4,6,7,11,15,20,23};
        int[] c = new int[a.length + b.length];
        for(int ele : c) System.out.print(ele+" ");
        System.out.println();
        merge(c,a,b);
        for(int ele : c) System.out.print(ele+" ");
        System.out.println();

    }
}
