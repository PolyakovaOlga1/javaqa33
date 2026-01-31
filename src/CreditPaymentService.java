public class CreditPaymentService {

    public int calculate(int amount, double annualRate, int years) {
        double monthlyRate = annualRate / 12 / 100;     // месячная процентная ставка
        int months = years * 12;

        // k - коэффициент аннуитета
        double k = (monthlyRate * Math.pow(1 + monthlyRate, months)) / (Math.pow(1 + monthlyRate, months) - 1);

        double payment = amount * k;        // аннуитетный платеж = сумма кредита * коэффициент

        return (int) payment;
    }
}