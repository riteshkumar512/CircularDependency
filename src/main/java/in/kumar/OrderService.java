package in.kumar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    private PaymentService paymentService;

//    public OrderService(PaymentService paymentService){
//        this.paymentService=paymentService;
//    }
    public void placeOrder(){
        paymentService.pay();
        //call here
        orderDetail();
        System.out.println("Order Placed!");
    }
    public void orderDetail(){
        System.out.println("Received Order Detail");
    }
}
