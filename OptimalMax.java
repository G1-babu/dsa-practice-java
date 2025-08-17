// Problem: Find the maximum number in an array
// Source: Striver's DSA A-Z Sheet (Arrays)

// Approach 2: Optimal
// Traverse once, track maximum
// Time: O(n), Space: O(1)


class OptimalMax {
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 1, 9};
        System.out.println("Maximum (Optimal): " + findMax(arr));
    }
}