package Module7;

public class SearchComparison {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int key = 40;

        // Linear Search
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Linear: Found at index " + i);
                break;
            }
        }

        // Binary Search
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                System.out.println("Binary: Found at index " + mid);
                break;
            } else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
    }
}
