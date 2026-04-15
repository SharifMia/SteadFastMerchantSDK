package com.sharifmia.steadfastmerchantsdk;

import java.util.List;

public class BulkOrderResponse {
    private List<BulkOrderItem> data;

    public List<BulkOrderItem> getData() {
        return data;
    }

    public static class BulkOrderItem {
        private String invoice;
        private String recipient_name;
        private String recipient_address;
        private String recipient_phone;
        private String cod_amount;
        private String note;
        private Integer consignment_id;
        private String tracking_code;
        private String status;

        public String getInvoice() {
            return invoice;
        }

        public String getRecipientName() {
            return recipient_name;
        }

        public String getRecipientAddress() {
            return recipient_address;
        }

        public String getRecipientPhone() {
            return recipient_phone;
        }

        public String getCodAmount() {
            return cod_amount;
        }

        public String getNote() {
            return note;
        }

        public Integer getConsignmentId() {
            return consignment_id;
        }

        public String getTrackingCode() {
            return tracking_code;
        }

        public String getStatus() {
            return status;
        }
    }
}