import Ferry.Conducteur;
import Payment.OrangePayment;
import Payment.PaypalPayment;
import Payment.Store;
import contrats.Payment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Conducteur conducteur = new Conducteur("Doe", "jhon",  LocalDate.of(2000,01,01) , "Bonamossadi");
        System.out.println(conducteur);

        Store store = new Store();

        store.pay(new OrangePayment());
        store.pay(new PaypalPayment());

        List<Payment> payments1 = new ArrayList<>();
        List<Payment> payments2 = new ArrayList<>();

        payments1.add(new PaypalPayment());
        payments2.add(new OrangePayment());
    }
}