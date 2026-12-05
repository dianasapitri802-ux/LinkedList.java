import java.util.LinkedList;

public class sampleLinkedList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("Arwa");
        list.add("Maryam");
        list.add("Yusuf");
        list.add("Joseph");
        list.add("Neva");

        System.out.println(list.get(2));
        System.out.println(list.size());

        // menampilkan semua data 
        for (String name : list) {
            System.out.println(name);
        }

        // menghapus data index 3
        list.remove(3);

        for (String name : list) {
            System.out.println(name);
        }

        // mengubah data index 3
        list.set(3, "Dalia");

        for (String name : list) {
            System.out.println(name);
        }

        // menghaps semua data
        list.clear();

        System.out.println(list.size());
    }
}
