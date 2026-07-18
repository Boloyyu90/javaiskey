public class KonversiNumber {
    public static void main(String[] args) {
        // Konversi Tipe Data Number
        // Widening Casting (Otomatis): byte -> short -> int -> long -> float -> double
        byte iniByte = 10;
        short iniShort = iniByte;
        int iniInt = iniShort;
        long iniLong = iniInt;
        float iniFloat = iniLong;
        double iniDouble = iniFloat;

        // Narrowing Casting (Manual): double -> float -> long -> int -> short -> byte
       float iniFloat2 = (float) iniDouble;
       long iniLong2 = (long) iniFloat2;
       int iniInt2 = (int) iniLong2;
       short iniShort2 = (short) iniInt2;

       // Note: Hati-hati Number Overflow ketika NarrowCasting(konversi dari storage BESAR ke KECIL)
        //Contoh
        int i = 128;
        byte b = (byte) i;
        System.out.println(b); // Output: -128
        // The Why (incase dibutuhin)
        // Intinya kesalahan perilaku pembulatan ukuran bits, nilai integer 128 kan 0000 0000 0000 0000 0000 0000 1000 0000 ( 32 bit sebagai nilai maksimum).
        // Nah JVM cuma ngeliat/ngebuang semuanya kecuali 8 bit terendah/ 0000 0000 0000 0000 0000 0000 Ini doang -> "1000 0000" (biner). Jadi bilangan decimal dari 1000 0000 -> -128

    }
}
