import java.util.Scanner;

class MethodsLevel1 {

    public static double simpleInterest(double p, double r, double t) {
        return (p * r * t) / 100;
    }

    public static int handshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static double rounds(double a, double b, double c) {
        double perimeter = a + b + c;
        return 5000 / perimeter;
    }

    public static int numberType(int n) {
        if (n > 0) return 1;
        else if (n < 0) return -1;
        else return 0;
    }

    public static boolean isSpring(int month, int day) {
        return (month == 3 && day >= 20) ||
               (month > 3 && month < 6) ||
               (month == 6 && day <= 20);
    }

    public static int sumNatural(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }

    public static int[] smallestLargest(int a, int b, int c) {
        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));
        return new int[]{min, max};
    }

    public static int[] quotientRemainder(int a, int b) {
        return new int[]{a / b, a % b};
    }

    public static double windChill(double t, double v) {
        return 35.74 + 0.6215 * t - 35.75 * Math.pow(v, 0.16) + 0.4275 * t * Math.pow(v, 0.16);
    }

    public static double[] trig(double angle) {
        double rad = Math.toRadians(angle);
        return new double[]{Math.sin(rad), Math.cos(rad), Math.tan(rad)};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double p = input.nextDouble();
        double r = input.nextDouble();
        double t = input.nextDouble();

        System.out.println(simpleInterest(p, r, t));

        int n = input.nextInt();
        System.out.println(handshakes(n));

        System.out.println(rounds(100, 120, 140));

        System.out.println(numberType(n));

        System.out.println(isSpring(4, 10));

        System.out.println(sumNatural(n));

        int[] res = smallestLargest(10, 20, 5);
        System.out.println("Min=" + res[0] + " Max=" + res[1]);

        int[] qr = quotientRemainder(10, 3);
        System.out.println("Q=" + qr[0] + " R=" + qr[1]);

        System.out.println(windChill(30, 10));

        double[] tr = trig(45);
        System.out.println("Sin=" + tr[0] + " Cos=" + tr[1] + " Tan=" + tr[2]);
    }
}