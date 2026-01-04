public class Solution {                 //formola for fibbonaci at any specific position F(n)=F(n−1)+F(n−2)
    static void reverse(int[] arr, int start, int end) {
        // Base case
        if (start >= end) {
            return;
        }

        // Swap elements
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        // Recursive call
        reverse(arr, start + 1, end - 1);
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };

        reverse(arr, 0, arr.length - 1);

        // Print reversed array
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
