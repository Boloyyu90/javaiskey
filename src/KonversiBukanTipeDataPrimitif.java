public class KonversiBukanTipeDataPrimitif {
    public static void main(String[] args) {
        int iniInt = 100;
        Integer iniIntObject = iniInt;

        short iniShort = iniIntObject.shortValue();
        long iniLong2 = iniIntObject.longValue();
        float iniFloat = iniIntObject.floatValue();

        Long amount = 100000L;
    }
}
