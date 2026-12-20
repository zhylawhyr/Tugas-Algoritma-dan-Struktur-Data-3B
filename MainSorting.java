import java.util.Arrays;

public class MainSorting {
    static void tampil(String nama, int[] a, Sorting s) {
    System.out.println(nama + " -> " + Arrays.toString(a) + " | compare: " + s.compare + ", exchange: " + s.exchange);
    }

    public static void main(String[] args) {
        int[] asli = {38, 27, 43, 3, 9, 82, 10};
        Sorting s = new Sorting();
        int[] a;

        System.out.println("Data awal: " + Arrays.toString(asli));
        System.out.println();

        a = asli.clone(); s.reset(); s.selectionSort(a); tampil("Selection", a, s);
        a = asli.clone(); s.reset(); s.insertionSort(a); tampil("Insertion", a, s);
        a = asli.clone(); s.reset(); s.shellSort(a);     tampil("Shell", a, s);
        a = asli.clone(); s.reset(); s.mergeSort(a, 0, a.length - 1); tampil("Merge", a, s);
        a = asli.clone(); s.reset(); s.quickSort(a, 0, a.length - 1); tampil("Quick", a, s);
    }
}