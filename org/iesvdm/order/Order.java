package org.iesvdm.order;

import java.util.Date;

public class Order {
    
    private Date dateReceived;
    private Boolean isPrepaid;
    private String number;
    private double price;
    private String tipoMoneda;
    private Customer customer;

    //Constructores
    public Order(Date dateReceived,
                    Boolean isPrepaid, 
                    String number, 
                    double price, 
                    String tipoMoneda, 
                    Customer customer) {
        this.dateReceived = dateReceived;
        this.isPrepaid = isPrepaid;
        this.number = number;
        this.price = price;
        this.tipoMoneda = tipoMoneda;
        this.customer = customer;
    }


    //Getters y Setters
    public Date getDateReceived() {
        return dateReceived;
    }

    public void setDateReceived(Date dateReceived) {
        this.dateReceived = dateReceived;
    }

    public Boolean getIsPrepaid() {
        return isPrepaid;
    }

    public void setIsPrepaid(Boolean isPrepaid) {
        this.isPrepaid = isPrepaid;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTipoMoneda() {
        return tipoMoneda;
    }

    public void setTipoMoneda(String tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }

    @Override
    public String toString() {
        return "Order [dateReceived=" + dateReceived + ", isPrepaid=" + isPrepaid + ", number=" + number + ", price="
                + price + ", tipoMoneda=" + tipoMoneda + ", customer.name=" + customer.getName() + ", customer.address=" + customer.getAddress()  + "]";
    }


    public Customer getCustomer() {
        return customer;
    }


    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    

}
