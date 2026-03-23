package app.code_g_exmpl.extention.payment;

/**
 * Created by IntelliJ IDEA.
 * User: dimay
 * Date: Mar 23, 2026
 * Time: 10:36:33 PM
 * To change this template use File | Settings | File Templates.
 */
public interface PaymentProcessor {
    void process(double amount);
    String getProcessorName();
}
