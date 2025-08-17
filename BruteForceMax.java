// Problem: Find the maximum number in an array
// Source: Striver's DSA A-Z Sheet (Arrays)

// Problem: Find maximum number in an array
// Approach 1 (Brute Force): Sort array using Merge Sort, take last element
// Time: O(n log n), Space: O(n)

class BruteForceMax {

    // Merge Sort function
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Merge two sorted halves
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Find maximum using sorting
    public static int findMax(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
        return arr[arr.length - 1]; // max element
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 1, 9};
        System.out.println("Maximum (Brute): " + findMax(arr));
    }
}




