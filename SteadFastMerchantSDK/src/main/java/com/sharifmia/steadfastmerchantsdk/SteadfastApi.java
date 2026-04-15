package com.sharifmia.steadfastmerchantsdk;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface SteadfastApi {

    // Place an order
    @POST("create_order")
    Call<OrderResponse> createOrder(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey,
            @Header("Content-Type") String contentType,
            @Body OrderRequest orderRequest
    );

    // Bulk Order
    @POST("create_order/bulk-order")
    Call<BulkOrderResponse> createBulkOrder(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey,
            @Header("Content-Type") String contentType,
            @Body BulkOrderRequest bulkOrderRequest
    );

    // Check order status by Consignment ID
    @GET("status_by_cid/{id}")
    Call<StatusResponse> getStatusByConsignmentId(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey,
            @Path("id") int consignmentId
    );

    // Check order status by Invoice ID
    @GET("status_by_invoice/{invoice}")
    Call<StatusResponse> getStatusByInvoice(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey,
            @Path("invoice") String invoice
    );

    // Check order status by Tracking Code
    @GET("status_by_trackingcode/{trackingCode}")
    Call<StatusResponse> getStatusByTrackingCode(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey,
            @Path("trackingCode") String trackingCode
    );

    // Check current balance
    @GET("get_balance")
    Call<BalanceResponse> getBalance(
            @Header("Api-Key") String apiKey,
            @Header("Secret-Key") String secretKey
    );
}

