package com.sharifmia.steadfastmerchantsdk;

public class OrderResponse {
    private int status;
    private String message;
    private Consignment consignment;

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Consignment getConsignment() {
        return consignment;
    }

    public class Consignment {
        private int consignment_id;
        private String invoice;
        private String tracking_code;
        private String recipient_name;
        private String recipient_phone;
        private String recipient_address;
        private double cod_amount;
        private String status;
        private String created_at;

        public int getConsignmentId() {
            return consignment_id;
        }

        public String getTrackingCode() {
            return tracking_code;
        }
    }
}

