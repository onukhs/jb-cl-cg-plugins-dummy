package app.code_g_exmpl.extention.payment;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:41:03 PM
 * To change this template use File | Settings | File Templates.
 */
public class CashProcessor implements PaymentProcessor {
    public void process(double amount) {
        System.out.println("Processing cash payment: " + amount);
    }

    public String getProcessorName() {
        return "CashProcessor";
    }
}
