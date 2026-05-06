public class SortingSearching {

    // Bubble Sort tanpa library
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Tukar posisi
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Binary Search tanpa library
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // Data tidak ditemukan
    }

    public static void main(String[] args) {
        int[] data = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Data sebelum sorting:");
        printArray(data);

        // Contoh Penggunaan Sorting
        bubbleSort(data);
        System.out.println("Data setelah Bubble Sort:");
        printArray(data);

        // Contoh Penggunaan Searching
        int target = 22;
        int hasil = binarySearch(data, target);
        if (hasil != -1) {
            System.out.println("Angka " + target + " ditemukan pada indeks: " + hasil);
        } else {
            System.out.println("Angka tidak ditemukan.");
        }
    }

    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}