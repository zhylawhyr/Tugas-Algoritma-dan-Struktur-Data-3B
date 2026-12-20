public class MainSearching {
    public static void main(String[] args) {
        Searching s = new Searching();
        int[] data = {3, 9, 10, 27, 38, 43, 82};   // sudah urut

        int idx = s.binarySearch(data, 43);
        System.out.println("Binary biasa   : index " + idx + ", compare: " + s.compare);

        s.compare = 0;
        idx = s.binaryRekursif(data, 43, 0, data.length - 1);
        System.out.println("Binary rekursif: index " + idx + ", compare: " + s.compare);

        idx = s.binarySearch(data, 99);
        System.out.println("Cari 99        : index " + idx + " (tidak ada), compare: " + s.compare);
    }
}
