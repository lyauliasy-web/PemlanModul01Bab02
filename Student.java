public class Student {
    private String name;
    private String address;
    private int age;

    private static int jumlahObjek = 0; // penghitung jumlah objek

    public Student(){
        name = "";
        address = "";
        age = 0;
        jumlahObjek++; // setiap objek dibuat, nilai bertambah
    }

    public Student(String n, String a, int ag){
        name = n;
        address = a;
        age = ag;
        jumlahObjek++; // menambah jumlah objek
    }

    public void displayMessage(){
        System.out.println("Nama: " + name);
        System.out.println("Alamat: " + address);
        System.out.println("Umur: " + age);
    }

    // method untuk menampilkan jumlah objek
    public static void jumlahObjek(){
        System.out.println("Jumlah objek Student yang dibuat: " + jumlahObjek);
    }
}