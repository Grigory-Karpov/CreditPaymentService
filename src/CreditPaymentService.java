public class CreditPaymentService {
    public double calculate(double loanAmount, double annualRate, int termInYears) {
        int termInMonths = termInYears * 12;
        double monthlyRate = annualRate / 100 / 12;
        // Для возведения в степень используем Math.pow(основание, степень)
        double payment = loanAmount * (monthlyRate * Math.pow(1 + monthlyRate, termInMonths)) / (Math.pow(1 + monthlyRate, termInMonths) - 1);
        return payment;
    }
}
