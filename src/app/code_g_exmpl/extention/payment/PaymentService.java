package app.code_g_exmpl.extention.payment;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:40:48 PM
 * To change this template use File | Settings | File Templates.
 */
public class PaymentService {
     public void executePayment(PaymentProcessor processor, double amount) {
        System.out.println("Using: " + processor.getProcessorName());
        processor.process(amount);
    }

    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        service.executePayment(new CreditCardProcessor(), 100.0);
        service.executePayment(new PayPalProcessor(), 55.5);
        service.executePayment(new CashProcessor(), 20.0);
    }
}
