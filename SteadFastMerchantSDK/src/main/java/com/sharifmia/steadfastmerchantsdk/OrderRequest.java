package com.sharifmia.steadfastmerchantsdk;

public class OrderRequest {
    private String invoice;
    private String recipient_name;
    private String recipient_phone;
    private String recipient_address;
    private double cod_amount;
    private String note;

    public OrderRequest(String invoice, String recipient_name, String recipient_phone, String recipient_address, double cod_amount, String note) {
        this.invoice = invoice;
        this.recipient_name = recipient_name;
        this.recipient_phone = recipient_phone;
        this.recipient_address = recipient_address;
        this.cod_amount = cod_amount;
        this.note = note;
    }
}
