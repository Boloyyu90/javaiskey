public class Variabel {
    public static void main(String[] args) {
        int wow = 20;

        String name;
        name = "I Gede Bala Putra";

        int age = 23;
        String address = "Indonesia";

        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age);
        System.out.println("Alamat: " + address);

        // Java support "var" yang type inference sama kek JS atau PHP (tidak direkomendasikan karena mengurangi keterbacaan code)
        var name2 = "Bolo";
        var age2 = 23;
        var address2 = "Indo";

        System.out.println(name2);

        // Kata kunci "final" = datanya tidak dapat diubah kalau di JS itu kek "const"
        final String name3 = "Uncle Bolo";
        // name3 = "Ubah nama";

        // System.out.println(name3); // error

    }
}
