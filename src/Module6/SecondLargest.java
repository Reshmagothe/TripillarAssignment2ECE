package Module6;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[] = {10, 20, 5, 30, 15};

        int largest = arr[0];
        int second = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            }
        }

        System.out.println("Second Largest = " + second);
    }
}

