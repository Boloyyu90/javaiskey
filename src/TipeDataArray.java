public class TipeDataArray {
    public static void main(String[] args) {
        String[] stringArray;
        stringArray = new String[3];
        stringArray[0] = "Bolo";
        stringArray[1] = "Bala";
        stringArray[2] = "Putra";
        System.out.println(stringArray[0]);


        String[] stringArray2 = {"Bolo", "Bala", "Putra"};
        stringArray2[1] = null;
        System.out.println(stringArray2[1]);

        int[] intArray = {6,7};
        long[] longArray = {10L, 20L};
        longArray[1] = 0;
        System.out.println(longArray.length);
        System.out.println(longArray[1]);

        String[][] members = {
                {"Uncle", "Bolo"},
                {"Bala", "Putra"},
                {"Gede", "Putra"}
        };

        System.out.println(members[2][1]);
    }
}
