package org.iesvdm.order;

import java.util.Date;

public class Main {

    public static void main(String[] args) {
        
        Customer objCustomerJose = new Customer("jose", "C/Portugal,Nº 3");
        IO.println(objCustomerJose);

        Order objOrder = new Order(new Date(), true, "123", 249.57d, "EUR", objCustomerJose);
        IO.println(objOrder);

        objCustomerJose.addOrder(objOrder);
        IO.println(objCustomerJose);

    }

}
