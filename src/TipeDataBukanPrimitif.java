public class TipeDataBukanPrimitif {
    public static void main(String[] args) {

        Integer iniInteger = 100;
        Long iniLong = 10000L;
        Byte iniByte =1;

        System.out.println(iniByte);

        int iniInt = 100;
        Integer iniIntObject = iniInt;

        short iniShort = iniIntObject.shortValue();
        long iniLong2 = iniIntObject.longValue();
        float iniFloat = iniIntObject.floatValue();

        Long amount = 100000L;

    }
}
