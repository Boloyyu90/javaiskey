public class OperasiMatematika {
    public static void main(String[] args) {
        int a = 100;
        int b = 10;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        //Augmented Assignments
        a -= 10;
        a *= 10;
        a /= 10;
        a %= 10;

        System.out.println(a += 10);

        //Unary Operators
        int d = +100;
        d++;
        d--;

        boolean iniBool = true;

        System.out.println(d);
        System.out.println(!iniBool);
    }
}
