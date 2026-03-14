public class MainStudent {
    public static void main(String[] args) {

        Student s1 = new Student("Anna", "Malang", 20);
        Student s2 = new Student("Chris", "Kediri", 21);
        Student s3 = new Student("Budi", "Blitar", 19);

        s1.displayMessage();
        System.out.println("=================");

        s2.displayMessage();
        System.out.println("=================");

        s3.displayMessage();
        System.out.println("=================");

        // menampilkan jumlah objek yang telah dibuat
        Student.jumlahObjek();
    }
}