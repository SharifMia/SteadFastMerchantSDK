package com.sharifmia.steadfastmerchantsdk;

import java.util.List;

public class BulkOrderRequest {
    private List<OrderRequest> data;

    public BulkOrderRequest(List<OrderRequest> data) {
        this.data = data;
    }
}
