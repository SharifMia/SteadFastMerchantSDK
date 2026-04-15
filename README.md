# SteadFast Merchant SDK for Android

[![](https://jitpack.io/v/SharifMia/SteadFastMerchantSDK.svg)](https://jitpack.io/#SharifMia/SteadFastMerchantSDK)
![Platform](https://img.shields.io/badge/platform-Android-green)
![Language](https://img.shields.io/badge/language-Java-orange)
![License](https://img.shields.io/badge/license-MIT-blue)

A simple and easy-to-use Android SDK for integrating the [Steadfast Courier](https://steadfast.com.bd) API into your Android application. This SDK allows you to create orders, track shipments, place bulk orders, and check your account balance.

---

## Features

- ✅ Place a single order
- ✅ Place bulk orders
- ✅ Track order status by Consignment ID
- ✅ Track order status by Invoice ID
- ✅ Track order status by Tracking Code
- ✅ Check current account balance

---

## Requirements

- Android **minSdkVersion 21+**
- Java 8+
- Internet permission in your `AndroidManifest.xml`

---

## Installation

### Step 1 — Add JitPack to your root `build.gradle`

```gradle
allprojects {
    repositories {
        ...
        maven { url 'https://jitpack.io' }
    }
}
```

> If you're using **Android Gradle Plugin 7.0+**, add it to your `settings.gradle` instead:

```gradle
dependencyResolutionManagement {
    repositories {
        ...
        maven { url 'https://jitpack.io' }
    }
}
```

### Step 2 — Add the dependency to your app-level `build.gradle`

```gradle
dependencies {
    implementation 'com.github.SharifMia:SteadFastMerchantSDK:latest-version'
}
```

> Replace `latest-version` with the latest release tag from [JitPack](https://jitpack.io/#SharifMia/SteadFastMerchantSDK).

### Step 3 — Add Internet Permission

In your `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

---

## Setup

Get your **API Key** and **Secret Key** from your [Steadfast merchant portal](https://steadfast.com.bd/user/api).

Build the API client once (e.g., in your `Application` class or a helper class):

```java
SteadfastApi api = ApiClient.getClient().create(SteadfastApi.class);

String API_KEY    = "your_api_key_here";
String SECRET_KEY = "your_secret_key_here";
```

---

## Usage

### 1. Place a Single Order

```java
OrderRequest orderRequest = new OrderRequest(
    "INV-001",           // Invoice number
    "John Doe",          // Recipient name
    "01700000000",       // Recipient phone
    "Dhaka, Bangladesh", // Recipient address
    500.00,              // COD amount
    "Handle with care"   // Note (optional)
);

Call<OrderResponse> call = api.createOrder(API_KEY, SECRET_KEY, "application/json", orderRequest);

call.enqueue(new Callback<OrderResponse>() {
    @Override
    public void onResponse(Call<OrderResponse> call, Response<OrderResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            OrderResponse result = response.body();
            Log.d("SDK", "Status: " + result.getStatus());
            Log.d("SDK", "Message: " + result.getMessage());
            Log.d("SDK", "Tracking Code: " + result.getConsignment().getTrackingCode());
            Log.d("SDK", "Consignment ID: " + result.getConsignment().getConsignmentId());
        }
    }

    @Override
    public void onFailure(Call<OrderResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

### 2. Place a Bulk Order

```java
List<OrderRequest> orders = new ArrayList<>();

orders.add(new OrderRequest("INV-001", "John Doe",  "01700000000", "Dhaka",     500.00, "Note 1"));
orders.add(new OrderRequest("INV-002", "Jane Smith","01811111111", "Chittagong", 750.00, "Note 2"));
orders.add(new OrderRequest("INV-003", "Alice",     "01922222222", "Sylhet",     300.00, "Note 3"));

BulkOrderRequest bulkRequest = new BulkOrderRequest(orders);

Call<BulkOrderResponse> call = api.createBulkOrder(API_KEY, SECRET_KEY, "application/json", bulkRequest);

call.enqueue(new Callback<BulkOrderResponse>() {
    @Override
    public void onResponse(Call<BulkOrderResponse> call, Response<BulkOrderResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            List<BulkOrderResponse.BulkOrderItem> items = response.body().getData();
            for (BulkOrderResponse.BulkOrderItem item : items) {
                Log.d("SDK", "Invoice: "       + item.getInvoice());
                Log.d("SDK", "Tracking Code: " + item.getTrackingCode());
                Log.d("SDK", "Status: "        + item.getStatus());
            }
        }
    }

    @Override
    public void onFailure(Call<BulkOrderResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

### 3. Check Order Status by Consignment ID

```java
int consignmentId = 123456;

Call<StatusResponse> call = api.getStatusByConsignmentId(API_KEY, SECRET_KEY, consignmentId);

call.enqueue(new Callback<StatusResponse>() {
    @Override
    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            Log.d("SDK", "Delivery Status: " + response.body().getDeliveryStatus());
        }
    }

    @Override
    public void onFailure(Call<StatusResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

### 4. Check Order Status by Invoice ID

```java
Call<StatusResponse> call = api.getStatusByInvoice(API_KEY, SECRET_KEY, "INV-001");

call.enqueue(new Callback<StatusResponse>() {
    @Override
    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            Log.d("SDK", "Delivery Status: " + response.body().getDeliveryStatus());
        }
    }

    @Override
    public void onFailure(Call<StatusResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

### 5. Check Order Status by Tracking Code

```java
Call<StatusResponse> call = api.getStatusByTrackingCode(API_KEY, SECRET_KEY, "TRK123456");

call.enqueue(new Callback<StatusResponse>() {
    @Override
    public void onResponse(Call<StatusResponse> call, Response<StatusResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            Log.d("SDK", "Delivery Status: " + response.body().getDeliveryStatus());
        }
    }

    @Override
    public void onFailure(Call<StatusResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

### 6. Check Current Account Balance

```java
Call<BalanceResponse> call = api.getBalance(API_KEY, SECRET_KEY);

call.enqueue(new Callback<BalanceResponse>() {
    @Override
    public void onResponse(Call<BalanceResponse> call, Response<BalanceResponse> response) {
        if (response.isSuccessful() && response.body() != null) {
            double balance = response.body().getCurrentBalance();
            Log.d("SDK", "Current Balance: " + balance);
        }
    }

    @Override
    public void onFailure(Call<BalanceResponse> call, Throwable t) {
        Log.e("SDK", "Error: " + t.getMessage());
    }
});
```

---

## API Reference

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `create_order` | Place a single order |
| `POST` | `create_order/bulk-order` | Place multiple orders at once |
| `GET`  | `status_by_cid/{id}` | Get status by Consignment ID |
| `GET`  | `status_by_invoice/{invoice}` | Get status by Invoice ID |
| `GET`  | `status_by_trackingcode/{trackingCode}` | Get status by Tracking Code |
| `GET`  | `get_balance` | Get current account balance |

### Required Headers

All API calls require the following headers:

| Header | Description |
|--------|-------------|
| `Api-Key` | Your Steadfast API key |
| `Secret-Key` | Your Steadfast secret key |
| `Content-Type` | `application/json` (required for POST requests) |

### OrderRequest Fields

| Field | Type | Description |
|-------|------|-------------|
| `invoice` | `String` | Unique invoice number |
| `recipient_name` | `String` | Full name of the recipient |
| `recipient_phone` | `String` | Recipient's phone number |
| `recipient_address` | `String` | Delivery address |
| `cod_amount` | `double` | Cash on delivery amount |
| `note` | `String` | Optional delivery note |

---

## ProGuard Rules

If you use ProGuard / R8, add these rules to your `proguard-rules.pro`:

```proguard
# Retrofit
-keepattributes Signature
-keepattributes Exceptions
-keep class retrofit2.** { *; }

# Gson
-keep class com.google.gson.** { *; }
-keep class com.sharifmia.steadfastmerchantsdk.** { *; }
```

---

## Dependencies Used

This SDK uses the following libraries internally:

```gradle
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'
```

---

## License

```
MIT License

Copyright (c) 2026 Md Sharif Mia

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in
all copies or substantial portions of the Software.
```

---

## Author

** Md Sharif Mia**
- GitHub: [@SharifMia](https://github.com/SharifMia)
- Website : https://www.sharifmia.com
---

## Issues & Contributions

Found a bug or want to improve the SDK? Feel free to [open an issue](https://github.com/SharifMia/SteadFastMerchantSDK/issues) or submit a pull request. Contributions are welcome!
