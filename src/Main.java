public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double loan = 1_000_000;
        double rate = 9.99;

        // Расчет на 1 год
        double payment1Year = service.calculate(loan, rate, 1);
        System.out.println("Ежемесячный платеж на 1 год: " + (int)payment1Year + " ₽");

        // Расчет на 2 года
        double payment2Years = service.calculate(loan, rate, 2);
        System.out.println("Ежемесячный платеж на 2 года: " + (int)payment2Years + " ₽");

        // Расчет на 3 года
        double payment3Years = service.calculate(loan, rate, 3);
        System.out.println("Ежемесячный платеж на 3 года: " + (int)payment3Years + " ₽");
    }
}