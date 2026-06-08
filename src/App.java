public class App {

    static long swaps = 0;
    static long compares = 0;
    public static void main(String[] args) throws Exception {
        System.out.println("Buborékrendezés");

        int array[] = Storage.readFile();
        long startTime = System.currentTimeMillis();
        bubblesort(array);
        long endTime = System.currentTimeMillis();
        System.out.println("Idő: "+(endTime - startTime) + " ms");
        System.out.println("Összehasonlítások: " + compares);
        System.out.println("Cserék: " + swaps);
    }

    static void bubblesort(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            boolean swapped = false;
            for (int j = 0; j < i; j++) {
                compares++;
                if (array[j] > array[j + 1]) {
                    swaps++;
                    swapped = true;
                    int swap = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = swap;
                }
            }
            if(!swapped) {
                break;
            }
        }
    }
}
