package com.kodypay.grpc.ecom.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * All service requests require X-API-Key header with 'API Key' value
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: com/kodypay/grpc/ecom/v1/ecom.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KodyEcomPaymentsServiceGrpc {

  private KodyEcomPaymentsServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
      com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> getInitiatePaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InitiatePayment",
      requestType = com.kodypay.grpc.ecom.v1.PaymentInitiationRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentInitiationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
      com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> getInitiatePaymentMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest, com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> getInitiatePaymentMethod;
    if ((getInitiatePaymentMethod = KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getInitiatePaymentMethod = KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod = getInitiatePaymentMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest, com.kodypay.grpc.ecom.v1.PaymentInitiationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InitiatePayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentInitiationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentInitiationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("InitiatePayment"))
              .build();
        }
      }
    }
    return getInitiatePaymentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getInitiatePaymentStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InitiatePaymentStream",
      requestType = com.kodypay.grpc.ecom.v1.PaymentInitiationRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getInitiatePaymentStreamMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getInitiatePaymentStreamMethod;
    if ((getInitiatePaymentStreamMethod = KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getInitiatePaymentStreamMethod = KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod = getInitiatePaymentStreamMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PaymentInitiationRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InitiatePaymentStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentInitiationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("InitiatePaymentStream"))
              .build();
        }
      }
    }
    return getInitiatePaymentStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PaymentDetails",
      requestType = com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsMethod;
    if ((getPaymentDetailsMethod = KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getPaymentDetailsMethod = KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod = getPaymentDetailsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PaymentDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("PaymentDetails"))
              .build();
        }
      }
    }
    return getPaymentDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PaymentDetailsStream",
      requestType = com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsStreamMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPaymentDetailsStreamMethod;
    if ((getPaymentDetailsStreamMethod = KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getPaymentDetailsStreamMethod = KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod = getPaymentDetailsStreamMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PaymentDetailsStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("PaymentDetailsStream"))
              .build();
        }
      }
    }
    return getPaymentDetailsStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentsRequest,
      com.kodypay.grpc.ecom.v1.GetPaymentsResponse> getGetPaymentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPayments",
      requestType = com.kodypay.grpc.ecom.v1.GetPaymentsRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.GetPaymentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentsRequest,
      com.kodypay.grpc.ecom.v1.GetPaymentsResponse> getGetPaymentsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentsRequest, com.kodypay.grpc.ecom.v1.GetPaymentsResponse> getGetPaymentsMethod;
    if ((getGetPaymentsMethod = KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getGetPaymentsMethod = KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod = getGetPaymentsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.GetPaymentsRequest, com.kodypay.grpc.ecom.v1.GetPaymentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPayments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetPaymentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetPaymentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("GetPayments"))
              .build();
        }
      }
    }
    return getGetPaymentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest,
      com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> getGetPaymentTransactionListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPaymentTransactionList",
      requestType = com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest,
      com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> getGetPaymentTransactionListMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest, com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> getGetPaymentTransactionListMethod;
    if ((getGetPaymentTransactionListMethod = KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getGetPaymentTransactionListMethod = KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod = getGetPaymentTransactionListMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest, com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPaymentTransactionList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("GetPaymentTransactionList"))
              .build();
        }
      }
    }
    return getGetPaymentTransactionListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.RefundRequest,
      com.kodypay.grpc.ecom.v1.RefundResponse> getRefundMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Refund",
      requestType = com.kodypay.grpc.ecom.v1.RefundRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.RefundResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.RefundRequest,
      com.kodypay.grpc.ecom.v1.RefundResponse> getRefundMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.RefundRequest, com.kodypay.grpc.ecom.v1.RefundResponse> getRefundMethod;
    if ((getRefundMethod = KodyEcomPaymentsServiceGrpc.getRefundMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getRefundMethod = KodyEcomPaymentsServiceGrpc.getRefundMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getRefundMethod = getRefundMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.RefundRequest, com.kodypay.grpc.ecom.v1.RefundResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Refund"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.RefundRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.RefundResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("Refund"))
              .build();
        }
      }
    }
    return getRefundMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.CreateTokenRequest,
      com.kodypay.grpc.ecom.v1.CreateTokenResponse> getCreateCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCardToken",
      requestType = com.kodypay.grpc.ecom.v1.CreateTokenRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.CreateTokenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.CreateTokenRequest,
      com.kodypay.grpc.ecom.v1.CreateTokenResponse> getCreateCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.CreateTokenRequest, com.kodypay.grpc.ecom.v1.CreateTokenResponse> getCreateCardTokenMethod;
    if ((getCreateCardTokenMethod = KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getCreateCardTokenMethod = KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod = getCreateCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.CreateTokenRequest, com.kodypay.grpc.ecom.v1.CreateTokenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.CreateTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.CreateTokenResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("CreateCardToken"))
              .build();
        }
      }
    }
    return getCreateCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokenRequest,
      com.kodypay.grpc.ecom.v1.GetCardTokenResponse> getGetCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCardToken",
      requestType = com.kodypay.grpc.ecom.v1.GetCardTokenRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.GetCardTokenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokenRequest,
      com.kodypay.grpc.ecom.v1.GetCardTokenResponse> getGetCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokenRequest, com.kodypay.grpc.ecom.v1.GetCardTokenResponse> getGetCardTokenMethod;
    if ((getGetCardTokenMethod = KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getGetCardTokenMethod = KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod = getGetCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.GetCardTokenRequest, com.kodypay.grpc.ecom.v1.GetCardTokenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetCardTokenResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("GetCardToken"))
              .build();
        }
      }
    }
    return getGetCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest,
      com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> getDeleteCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCardToken",
      requestType = com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest,
      com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> getDeleteCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest, com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> getDeleteCardTokenMethod;
    if ((getDeleteCardTokenMethod = KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getDeleteCardTokenMethod = KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod = getDeleteCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest, com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("DeleteCardToken"))
              .build();
        }
      }
    }
    return getDeleteCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokensRequest,
      com.kodypay.grpc.ecom.v1.GetCardTokensResponse> getGetCardTokensMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCardTokens",
      requestType = com.kodypay.grpc.ecom.v1.GetCardTokensRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.GetCardTokensResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokensRequest,
      com.kodypay.grpc.ecom.v1.GetCardTokensResponse> getGetCardTokensMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.GetCardTokensRequest, com.kodypay.grpc.ecom.v1.GetCardTokensResponse> getGetCardTokensMethod;
    if ((getGetCardTokensMethod = KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getGetCardTokensMethod = KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod = getGetCardTokensMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.GetCardTokensRequest, com.kodypay.grpc.ecom.v1.GetCardTokensResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCardTokens"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetCardTokensRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.GetCardTokensResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("GetCardTokens"))
              .build();
        }
      }
    }
    return getGetCardTokensMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPayWithCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PayWithCardToken",
      requestType = com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPayWithCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getPayWithCardTokenMethod;
    if ((getPayWithCardTokenMethod = KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getPayWithCardTokenMethod = KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod = getPayWithCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PayWithCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("PayWithCardToken"))
              .build();
        }
      }
    }
    return getPayWithCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getGetTokenPaymentDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTokenPaymentDetails",
      requestType = com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.class,
      responseType = com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
      com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getGetTokenPaymentDetailsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getGetTokenPaymentDetailsMethod;
    if ((getGetTokenPaymentDetailsMethod = KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod) == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        if ((getGetTokenPaymentDetailsMethod = KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod) == null) {
          KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod = getGetTokenPaymentDetailsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ecom.v1.PaymentDetailsRequest, com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTokenPaymentDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ecom.v1.PaymentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyEcomPaymentsServiceMethodDescriptorSupplier("GetTokenPaymentDetails"))
              .build();
        }
      }
    }
    return getGetTokenPaymentDetailsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KodyEcomPaymentsServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceStub>() {
        @java.lang.Override
        public KodyEcomPaymentsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyEcomPaymentsServiceStub(channel, callOptions);
        }
      };
    return KodyEcomPaymentsServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KodyEcomPaymentsServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceBlockingStub>() {
        @java.lang.Override
        public KodyEcomPaymentsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyEcomPaymentsServiceBlockingStub(channel, callOptions);
        }
      };
    return KodyEcomPaymentsServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KodyEcomPaymentsServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyEcomPaymentsServiceFutureStub>() {
        @java.lang.Override
        public KodyEcomPaymentsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyEcomPaymentsServiceFutureStub(channel, callOptions);
        }
      };
    return KodyEcomPaymentsServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Initiates a payment and returns a URL for the user to complete payment
     * </pre>
     */
    default void initiatePayment(com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitiatePaymentMethod(), responseObserver);
    }

    /**
     */
    default void initiatePaymentStream(com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitiatePaymentStreamMethod(), responseObserver);
    }

    /**
     */
    default void paymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPaymentDetailsMethod(), responseObserver);
    }

    /**
     */
    default void paymentDetailsStream(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPaymentDetailsStreamMethod(), responseObserver);
    }

    /**
     */
    default void getPayments(com.kodypay.grpc.ecom.v1.GetPaymentsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPaymentsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Transaction-level Sales reporting data for one store: the same rows, and the same value in
     * every field, as Kody Universe &gt; Sales &gt; Transactions &gt; Download.
     * Reports one calendar day, evaluated in the store's own timezone. Any day can be asked for,
     * including today and dates arbitrarily far back; a day with no transactions comes back empty.
     * Paging runs within the day that was selected and never reaches outside it.
     * </pre>
     */
    default void getPaymentTransactionList(com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPaymentTransactionListMethod(), responseObserver);
    }

    /**
     */
    default void refund(com.kodypay.grpc.ecom.v1.RefundRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.RefundResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundMethod(), responseObserver);
    }

    /**
     */
    default void createCardToken(com.kodypay.grpc.ecom.v1.CreateTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.CreateTokenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void getCardToken(com.kodypay.grpc.ecom.v1.GetCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void deleteCardToken(com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void getCardTokens(com.kodypay.grpc.ecom.v1.GetCardTokensRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokensResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCardTokensMethod(), responseObserver);
    }

    /**
     */
    default void payWithCardToken(com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPayWithCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void getTokenPaymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTokenPaymentDetailsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KodyEcomPaymentsService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static abstract class KodyEcomPaymentsServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KodyEcomPaymentsServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KodyEcomPaymentsService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyEcomPaymentsServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KodyEcomPaymentsServiceStub> {
    private KodyEcomPaymentsServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyEcomPaymentsServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyEcomPaymentsServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Initiates a payment and returns a URL for the user to complete payment
     * </pre>
     */
    public void initiatePayment(com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitiatePaymentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void initiatePaymentStream(com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getInitiatePaymentStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void paymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPaymentDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void paymentDetailsStream(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getPaymentDetailsStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getPayments(com.kodypay.grpc.ecom.v1.GetPaymentsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPaymentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Transaction-level Sales reporting data for one store: the same rows, and the same value in
     * every field, as Kody Universe &gt; Sales &gt; Transactions &gt; Download.
     * Reports one calendar day, evaluated in the store's own timezone. Any day can be asked for,
     * including today and dates arbitrarily far back; a day with no transactions comes back empty.
     * Paging runs within the day that was selected and never reaches outside it.
     * </pre>
     */
    public void getPaymentTransactionList(com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPaymentTransactionListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void refund(com.kodypay.grpc.ecom.v1.RefundRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.RefundResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getRefundMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createCardToken(com.kodypay.grpc.ecom.v1.CreateTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.CreateTokenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCardToken(com.kodypay.grpc.ecom.v1.GetCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteCardToken(com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCardTokens(com.kodypay.grpc.ecom.v1.GetCardTokensRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokensResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCardTokensMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void payWithCardToken(com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPayWithCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getTokenPaymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTokenPaymentDetailsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KodyEcomPaymentsService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyEcomPaymentsServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KodyEcomPaymentsServiceBlockingStub> {
    private KodyEcomPaymentsServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyEcomPaymentsServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyEcomPaymentsServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Initiates a payment and returns a URL for the user to complete payment
     * </pre>
     */
    public com.kodypay.grpc.ecom.v1.PaymentInitiationResponse initiatePayment(com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitiatePaymentMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> initiatePaymentStream(
        com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getInitiatePaymentStreamMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.PaymentDetailsResponse paymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPaymentDetailsMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> paymentDetailsStream(
        com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getPaymentDetailsStreamMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.GetPaymentsResponse getPayments(com.kodypay.grpc.ecom.v1.GetPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPaymentsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Transaction-level Sales reporting data for one store: the same rows, and the same value in
     * every field, as Kody Universe &gt; Sales &gt; Transactions &gt; Download.
     * Reports one calendar day, evaluated in the store's own timezone. Any day can be asked for,
     * including today and dates arbitrarily far back; a day with no transactions comes back empty.
     * Paging runs within the day that was selected and never reaches outside it.
     * </pre>
     */
    public com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse getPaymentTransactionList(com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPaymentTransactionListMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.ecom.v1.RefundResponse> refund(
        com.kodypay.grpc.ecom.v1.RefundRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getRefundMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.CreateTokenResponse createCardToken(com.kodypay.grpc.ecom.v1.CreateTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.GetCardTokenResponse getCardToken(com.kodypay.grpc.ecom.v1.GetCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse deleteCardToken(com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.GetCardTokensResponse getCardTokens(com.kodypay.grpc.ecom.v1.GetCardTokensRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCardTokensMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.PaymentDetailsResponse payWithCardToken(com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPayWithCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ecom.v1.PaymentDetailsResponse getTokenPaymentDetails(com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTokenPaymentDetailsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KodyEcomPaymentsService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyEcomPaymentsServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KodyEcomPaymentsServiceFutureStub> {
    private KodyEcomPaymentsServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyEcomPaymentsServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyEcomPaymentsServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Initiates a payment and returns a URL for the user to complete payment
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.PaymentInitiationResponse> initiatePayment(
        com.kodypay.grpc.ecom.v1.PaymentInitiationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitiatePaymentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> paymentDetails(
        com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPaymentDetailsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.GetPaymentsResponse> getPayments(
        com.kodypay.grpc.ecom.v1.GetPaymentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPaymentsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Transaction-level Sales reporting data for one store: the same rows, and the same value in
     * every field, as Kody Universe &gt; Sales &gt; Transactions &gt; Download.
     * Reports one calendar day, evaluated in the store's own timezone. Any day can be asked for,
     * including today and dates arbitrarily far back; a day with no transactions comes back empty.
     * Paging runs within the day that was selected and never reaches outside it.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse> getPaymentTransactionList(
        com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPaymentTransactionListMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.CreateTokenResponse> createCardToken(
        com.kodypay.grpc.ecom.v1.CreateTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.GetCardTokenResponse> getCardToken(
        com.kodypay.grpc.ecom.v1.GetCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse> deleteCardToken(
        com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.GetCardTokensResponse> getCardTokens(
        com.kodypay.grpc.ecom.v1.GetCardTokensRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCardTokensMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> payWithCardToken(
        com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPayWithCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse> getTokenPaymentDetails(
        com.kodypay.grpc.ecom.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTokenPaymentDetailsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INITIATE_PAYMENT = 0;
  private static final int METHODID_INITIATE_PAYMENT_STREAM = 1;
  private static final int METHODID_PAYMENT_DETAILS = 2;
  private static final int METHODID_PAYMENT_DETAILS_STREAM = 3;
  private static final int METHODID_GET_PAYMENTS = 4;
  private static final int METHODID_GET_PAYMENT_TRANSACTION_LIST = 5;
  private static final int METHODID_REFUND = 6;
  private static final int METHODID_CREATE_CARD_TOKEN = 7;
  private static final int METHODID_GET_CARD_TOKEN = 8;
  private static final int METHODID_DELETE_CARD_TOKEN = 9;
  private static final int METHODID_GET_CARD_TOKENS = 10;
  private static final int METHODID_PAY_WITH_CARD_TOKEN = 11;
  private static final int METHODID_GET_TOKEN_PAYMENT_DETAILS = 12;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_INITIATE_PAYMENT:
          serviceImpl.initiatePayment((com.kodypay.grpc.ecom.v1.PaymentInitiationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentInitiationResponse>) responseObserver);
          break;
        case METHODID_INITIATE_PAYMENT_STREAM:
          serviceImpl.initiatePaymentStream((com.kodypay.grpc.ecom.v1.PaymentInitiationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>) responseObserver);
          break;
        case METHODID_PAYMENT_DETAILS:
          serviceImpl.paymentDetails((com.kodypay.grpc.ecom.v1.PaymentDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>) responseObserver);
          break;
        case METHODID_PAYMENT_DETAILS_STREAM:
          serviceImpl.paymentDetailsStream((com.kodypay.grpc.ecom.v1.PaymentDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>) responseObserver);
          break;
        case METHODID_GET_PAYMENTS:
          serviceImpl.getPayments((com.kodypay.grpc.ecom.v1.GetPaymentsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentsResponse>) responseObserver);
          break;
        case METHODID_GET_PAYMENT_TRANSACTION_LIST:
          serviceImpl.getPaymentTransactionList((com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse>) responseObserver);
          break;
        case METHODID_REFUND:
          serviceImpl.refund((com.kodypay.grpc.ecom.v1.RefundRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.RefundResponse>) responseObserver);
          break;
        case METHODID_CREATE_CARD_TOKEN:
          serviceImpl.createCardToken((com.kodypay.grpc.ecom.v1.CreateTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.CreateTokenResponse>) responseObserver);
          break;
        case METHODID_GET_CARD_TOKEN:
          serviceImpl.getCardToken((com.kodypay.grpc.ecom.v1.GetCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokenResponse>) responseObserver);
          break;
        case METHODID_DELETE_CARD_TOKEN:
          serviceImpl.deleteCardToken((com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse>) responseObserver);
          break;
        case METHODID_GET_CARD_TOKENS:
          serviceImpl.getCardTokens((com.kodypay.grpc.ecom.v1.GetCardTokensRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.GetCardTokensResponse>) responseObserver);
          break;
        case METHODID_PAY_WITH_CARD_TOKEN:
          serviceImpl.payWithCardToken((com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>) responseObserver);
          break;
        case METHODID_GET_TOKEN_PAYMENT_DETAILS:
          serviceImpl.getTokenPaymentDetails((com.kodypay.grpc.ecom.v1.PaymentDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getInitiatePaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
              com.kodypay.grpc.ecom.v1.PaymentInitiationResponse>(
                service, METHODID_INITIATE_PAYMENT)))
        .addMethod(
          getInitiatePaymentStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PaymentInitiationRequest,
              com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>(
                service, METHODID_INITIATE_PAYMENT_STREAM)))
        .addMethod(
          getPaymentDetailsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
              com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>(
                service, METHODID_PAYMENT_DETAILS)))
        .addMethod(
          getPaymentDetailsStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
              com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>(
                service, METHODID_PAYMENT_DETAILS_STREAM)))
        .addMethod(
          getGetPaymentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.GetPaymentsRequest,
              com.kodypay.grpc.ecom.v1.GetPaymentsResponse>(
                service, METHODID_GET_PAYMENTS)))
        .addMethod(
          getGetPaymentTransactionListMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.GetPaymentTransactionListRequest,
              com.kodypay.grpc.ecom.v1.GetPaymentTransactionListResponse>(
                service, METHODID_GET_PAYMENT_TRANSACTION_LIST)))
        .addMethod(
          getRefundMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.RefundRequest,
              com.kodypay.grpc.ecom.v1.RefundResponse>(
                service, METHODID_REFUND)))
        .addMethod(
          getCreateCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.CreateTokenRequest,
              com.kodypay.grpc.ecom.v1.CreateTokenResponse>(
                service, METHODID_CREATE_CARD_TOKEN)))
        .addMethod(
          getGetCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.GetCardTokenRequest,
              com.kodypay.grpc.ecom.v1.GetCardTokenResponse>(
                service, METHODID_GET_CARD_TOKEN)))
        .addMethod(
          getDeleteCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.DeleteCardTokenRequest,
              com.kodypay.grpc.ecom.v1.DeleteCardTokenResponse>(
                service, METHODID_DELETE_CARD_TOKEN)))
        .addMethod(
          getGetCardTokensMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.GetCardTokensRequest,
              com.kodypay.grpc.ecom.v1.GetCardTokensResponse>(
                service, METHODID_GET_CARD_TOKENS)))
        .addMethod(
          getPayWithCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PayWithCardTokenRequest,
              com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>(
                service, METHODID_PAY_WITH_CARD_TOKEN)))
        .addMethod(
          getGetTokenPaymentDetailsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ecom.v1.PaymentDetailsRequest,
              com.kodypay.grpc.ecom.v1.PaymentDetailsResponse>(
                service, METHODID_GET_TOKEN_PAYMENT_DETAILS)))
        .build();
  }

  private static abstract class KodyEcomPaymentsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KodyEcomPaymentsServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.ecom.v1.KodyEcomPaymentsProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KodyEcomPaymentsService");
    }
  }

  private static final class KodyEcomPaymentsServiceFileDescriptorSupplier
      extends KodyEcomPaymentsServiceBaseDescriptorSupplier {
    KodyEcomPaymentsServiceFileDescriptorSupplier() {}
  }

  private static final class KodyEcomPaymentsServiceMethodDescriptorSupplier
      extends KodyEcomPaymentsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KodyEcomPaymentsServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (KodyEcomPaymentsServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KodyEcomPaymentsServiceFileDescriptorSupplier())
              .addMethod(getInitiatePaymentMethod())
              .addMethod(getInitiatePaymentStreamMethod())
              .addMethod(getPaymentDetailsMethod())
              .addMethod(getPaymentDetailsStreamMethod())
              .addMethod(getGetPaymentsMethod())
              .addMethod(getGetPaymentTransactionListMethod())
              .addMethod(getRefundMethod())
              .addMethod(getCreateCardTokenMethod())
              .addMethod(getGetCardTokenMethod())
              .addMethod(getDeleteCardTokenMethod())
              .addMethod(getGetCardTokensMethod())
              .addMethod(getPayWithCardTokenMethod())
              .addMethod(getGetTokenPaymentDetailsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
