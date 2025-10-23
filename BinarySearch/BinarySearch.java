package BinarySearch;

public class BinarySearch {

    public static void main(String[] args) {

        int[] arr = {20, 21, 25, 40, 45, 50};
        int target = 40;
        int left = 0;
        int right = arr.length - 1;

        int result = binarySearchIterative(arr, target, left, right);
        // int result = binarySearchRecursive(arr, target , left , right);

        if (result != -1) {
            System.out.println("Target element found at index : " + result);

        } else {
            System.out.println("Target element does not exists in the Array.");
        }

    }

    // Iterative Approach
    public static int binarySearchIterative(int[] arr, int target, int left, int right) {

        while (left <= right) {
            // int mid = (left + right) / 2;
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else if (arr[mid] > target) {
                right = mid - 1;
            } else {
                return mid;
            }

        }

        return -1;
    }


    // recursive approach
    public static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                return binarySearchRecursive(arr, target, mid + 1, right);
            } else if (arr[mid] > target) {
                return binarySearchRecursive(arr, target, left, mid - 1);
            } else {
                return mid;
            }
        }
        return -1;
    }

}



// ⚙️ Time and Space Complexity 

// Iterative:

// ✅ Time complexity: O(log n)
// ✅ Space complexity: O(1)


// Recursive
// | Type      | Complexity                            |
// | --------- | ------------------------------------- |
// | **Time**  | O(log n)                              |
// | **Space** | O(log n) (because of recursion stack) |
