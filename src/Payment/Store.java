package Payment;

import contrats.Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Store {
//    public void payByOrange(OrangePayment payment){
//        payment.deposit();
//    }
//    public void payByPaypal(OrangePayment payment){
//        payment.deposit();
//    }

    public void pay (Payment payment){
        payment.deposit();

    }


}
