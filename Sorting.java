public class Sorting {
    int compare, exchange;

    public void reset() { compare = 0; exchange = 0; }

    public void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                compare++;
                if (a[j] < a[min]) min = j;
            }
            if (min != i) {
                int t = a[i]; a[i] = a[min]; a[min] = t;
                exchange++;
            }
        }
    }

    public void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int kunci = a[i];
            int j = i - 1;
            while (j >= 0) {
                compare++;
                if (a[j] > kunci) {
                    a[j + 1] = a[j];       // geser ke kanan
                    exchange++;
                    j--;
                } else break;
            }
            a[j + 1] = kunci;
        }
    }

    public void shellSort(int[] a) {
        for (int gap = a.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < a.length; i++) {
                int temp = a[i];
                int j = i;
                while (j >= gap) {
                    compare++;
                    if (a[j - gap] > temp) {
                        a[j] = a[j - gap];
                        exchange++;
                        j -= gap;
                    } else break;
                }
                a[j] = temp;
            }
        }
    }

    public void mergeSort(int[] a, int kiri, int kanan) {
        if (kiri >= kanan) return;
        int tengah = (kiri + kanan) / 2;
        mergeSort(a, kiri, tengah);
        mergeSort(a, tengah + 1, kanan);
        gabung(a, kiri, tengah, kanan);
    }

    public void gabung(int[] a, int kiri, int tengah, int kanan) {
        int[] hasil = new int[kanan - kiri + 1];
        int i = kiri, j = tengah + 1, k = 0;
        while (i <= tengah && j <= kanan) {
            compare++;
            if (a[i] <= a[j]) hasil[k++] = a[i++];
            else hasil[k++] = a[j++];
            exchange++;                    // dihitung tiap data dipindah
        }
        while (i <= tengah) { hasil[k++] = a[i++]; exchange++; }
        while (j <= kanan)  { hasil[k++] = a[j++]; exchange++; }
        for (k = 0; k < hasil.length; k++) a[kiri + k] = hasil[k];
    }

    public void quickSort(int[] a, int kiri, int kanan) {
        if (kiri >= kanan) return;
        int pivot = a[kanan];
        int i = kiri - 1;
        for (int j = kiri; j < kanan; j++) {
            compare++;
            if (a[j] < pivot) {
                i++;
                if (i != j) { int t = a[i]; a[i] = a[j]; a[j] = t; exchange++; }
            }
        }
        if (i + 1 != kanan) {
            int t = a[i + 1]; a[i + 1] = a[kanan]; a[kanan] = t; exchange++;
        }
        quickSort(a, kiri, i);
        quickSort(a, i + 2, kanan);
    }
}