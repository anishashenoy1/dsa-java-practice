package SortingTechniques;

public class pushzeroestoend {
    static void pushZerosToEnd(int[] arr) {
        int n=arr.length;
        int j=0;  //2 pointers from beginning of array
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                if(i!=j){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
                j++;
            }
        }
    }
    static void main() {
        int [] arr = { 7,43,0,9,21,0,-5,0,0,8,65,0,3,2,44};
        pushZerosToEnd(arr);
        for(int x: arr)
            System.out.print(x+" ");
    }
}
