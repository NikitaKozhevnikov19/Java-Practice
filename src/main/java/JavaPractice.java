public class JavaPractice {
    public int sum(int a, int b) {
        return a + b;
    }

    public int minus(int a, int b) {
        return a - b;
    }

    public int division(int a, int b) {
        return a * b;
    }

    public int multiply(int a, int b) {
        return a / b;
    }

    public double someArithmeticOperations(int a, int b, double x, double y) {

        return (a - y) + x * b;

    }

    public void doublelogicOperations(int a, int b, double x, double y) {

        boolean result1 = a > b;
        boolean result2 = x < y;
        boolean result3 = a >= 20;
        boolean result4 = x <= 3.14;

        System.out.println("a > b: " + result1);
        System.out.println("x < y: " + result2);
        System.out.println("a >= 20: " + result3);
        System.out.println("x <= 3.14: " + result4);
    }

    public void dataTypeRanges() {
        System.out.println("Integer MAX: " + Integer.MAX_VALUE);
        System.out.println("Integer MIN: " + Integer.MIN_VALUE);
        System.out.println("Double MAX: " + Double.MAX_VALUE);
        System.out.println("Double MIN: " + Double.MIN_VALUE);
    }

    public int overflowExample(int x) {

        return Integer.MAX_VALUE+x;
    }
}
