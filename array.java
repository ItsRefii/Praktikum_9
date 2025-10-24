import java.util.ArrayList;

public class array{
    public static void main(String[] args) {
        ArrayList arr = new ArrayList();
        arr.add("Emily");
        arr.add("Bob");
        arr.add("Cindy");
        arr.add(20);
        arr.add(null);
        arr.set(3, "David");
        Object removedItem = arr.remove(4);
        System.out.println("Item yang dihapus: " + removedItem);
        System.out.println(arr);

    
        ArrayList arr1 = new ArrayList();
        arr1.add("Bahrul");
        arr1.add("DZUL");
        arr1.add(null);
        System.out.println(arr1);

        System.out.println("element yang terambil: ");
        for (int i = 0; i < arr1.size(); i++) {
            System.out.println(arr1.get(i)+ " ");
        }

        arr.addAll(arr1);
        System.out.println("Array setelah digabungkan: " + arr);

        ArrayList<Integer> nomerMahasiswa = new ArrayList<>();
        nomerMahasiswa.add(101);
        nomerMahasiswa.add(102);
        nomerMahasiswa.add(103);
        System.out.println("Nomer Mahasiswa: " + nomerMahasiswa);
    }
}