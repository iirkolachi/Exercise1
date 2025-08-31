public class InsertionSortingAlgorithm {

    public static void insertionSort(int[] numsArray) {
        int n = numsArray.length;

        for (int i = 1; i < n; i++) {
            int keyNum = numsArray[i];
            int j = i - 1;

            while (j >= 0 && numsArray[j] > keyNum) {
                numsArray[j + 1] = numsArray[j];
                j = j - 1;
            }
            numsArray[j + 1] = keyNum;
        }
    }

    public static void printArray(int[] numsArray) {
        for (int num : numsArray) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {6, 3, 8, 4, 2};

        System.out.println("Original array:");
        printArray(numbers);

        insertionSort(numbers);

        System.out.println("Sorted array:");
        printArray(numbers);
    }
}