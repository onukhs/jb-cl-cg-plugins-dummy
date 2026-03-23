package app.code_g_exmpl.extention.payment;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:36:46 PM
 * To change this template use File | Settings | File Templates.
 */
public class CreditCardProcessor implements PaymentProcessor{
    public void process(double amount) {
        System.out.println("Processing credit card payment: " + amount);
    }

    public String getProcessorName() {
        return "CreditCardProcessor";
    }
}
