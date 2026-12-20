public class Searching {
    int compare;

    // Binary search versi biasa (data harus sudah urut)
    public int binarySearch(int[] a, int cari) {
        compare = 0;
        int kiri = 0, kanan = a.length - 1;
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            compare++;
            if (a[tengah] == cari) return tengah;
            else if (cari < a[tengah]) kanan = tengah - 1;
            else kiri = tengah + 1;
        }
        return -1;
    }

    // Binary search versi rekursif
    public int binaryRekursif(int[] a, int cari, int kiri, int kanan) {
        if (kiri > kanan) return -1;
        int tengah = (kiri + kanan) / 2;
        compare++;
        if (a[tengah] == cari) return tengah;
        if (cari < a[tengah]) return binaryRekursif(a, cari, kiri, tengah - 1);
        return binaryRekursif(a, cari, tengah + 1, kanan);
    }
}