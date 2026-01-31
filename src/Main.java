public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        int expected = 87911;
        int monthlyPayment = service.calculate(1_000_000, 9.99, 1);
        System.out.println("1. " + expected + " == ? == " + monthlyPayment);

        expected = 46140;
        monthlyPayment = service.calculate(1_000_000, 9.99, 2);
        System.out.println("2. " + expected + " == ? == " + monthlyPayment);

        expected = 32262;
        monthlyPayment = service.calculate(1_000_000, 9.99, 3);
        System.out.println("3. " + expected + " == ? == " + monthlyPayment);

    }
}