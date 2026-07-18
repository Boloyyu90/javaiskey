public class TipeDataNumber {
    public static void main(String[] args) {
        // byte - short - int - long - float - double
        // Jumlah base/limitasi Binary Digit  (bit)
        // ini = variabel;
        byte iniByte = 100; // 8 bits (bits bentuk plural dari bit, 1 byte = 8 bit)
        short iniShort = 1000; // 16 bits
        int iniInt = 10000; // 32 bits
        long iniLong = 1000000L; // 64 bits

        float iniFloat = 10.12F;
        double iniDouble = 10.12;

        //Decimal
        //decimal int = pecahan 10
        int decimalInt = 34;
        //hexa decimal = pecahan 16 -> '0x'
        int hexaDecimal = 0xFFFFF;
        //binary decimal = biner -> '0b'
        int binaryDecimal = 0b01010101;

        //Note: syntax Underscore - Mempermudah pembacaan Number
        int amount = 1000_000_000;

    }
}
