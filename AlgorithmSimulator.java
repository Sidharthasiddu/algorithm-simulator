import java.util.Scanner;

public class AlgorithmSimulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Array input
        System.out.print("Enter number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.print("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int choice;
        while (true) {
            System.out.println("\n===== Algorithm Simulator =====");
            System.out.println("1. Bubble Sort");
            System.out.println("2. Insertion Sort");
            System.out.println("3. Selection Sort");
            System.out.println("4. Linear Search");
            System.out.println("5. Binary Search");
            System.out.println("6. Print Array");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bubbleSort(arr);
                    break;
                case 2:
                    insertionSort(arr);
                    break;
                case 3:
                    selectionSort(arr);
                    break;
                case 4:
                    System.out.print("Enter element to search: ");
                    int key1 = sc.nextInt();
                    linearSearch(arr, key1);
                    break;
                case 5:
                    System.out.print("Enter element to search: ");
                    int key2 = sc.nextInt();
                    binarySearch(arr, key2); // we have to make array sorted before performing binarysearch
                    break;
                case 6:
                    printArray(arr);
                    break;
                case 0:
                    System.out.println("Exiting Algorithm Simulator...");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Bubble Sort
    public static void bubbleSort(int[] arr) {
        System.out.println("Performing Bubble Sort:");
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        printArray(arr);
    }

    // Insertion Sort
    public static void insertionSort(int[] arr) {
        System.out.println("Performing Insertion Sort:");
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        printArray(arr);
    }

    // Selection Sort
    public static void selectionSort(int[] arr) {
        System.out.println("Performing Selection Sort:");
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            // swap
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        printArray(arr);
    }

    // Linear Search
    public static void linearSearch(int[] arr, int key) {
        System.out.println("Performing Linear Search:");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index " + i);
                return;
            }
        }
        System.out.println("Element not found.");
    }

    // Binary Search (assumes sorted array)
    public static void binarySearch(int[] arr, int key) {
        System.out.println("Performing Binary Search:");
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                System.out.println("Element found at index " + mid);
                return;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Element not found.");
    }

    // Print array 
    public static void printArray(int[] arr) {
        System.out.print("Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
