package org.iesvdm.order;

import java.util.Arrays;

public class Customer {

    public final static int ORDERS_LENGTH = 10;

    private String name;
    private String address;
    private Order[] orders = new Order[ORDERS_LENGTH];
    private int indexOrders = 0;
    
    public Customer(String name) {
        this.name = name;
    }

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void addOrder(Order order) {
        if (indexOrders < ORDERS_LENGTH) {
            this.orders[indexOrders++] = order;
        } else {
            IO.println("Alcanzado tamaño máximo del buffer de pedidos");
        }
    }

    @Override
    public String toString() {
        return "Customer [name=" + name + ", address=" + address + ", orders=" + Arrays.toString(orders)
                + ", indexOrders=" + indexOrders + "]";
    }
    
    
}
