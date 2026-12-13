public class insertionSort {
    public static void main(String[] args) {
        int[] arr = { 5, 3, 8, 2, 1 };

        sortInsertion(arr);
    }

    public static void sortInsertion(int[] array) {

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }

        for (int i : array) {
            System.out.print(i + ",");
        }
    }
}
