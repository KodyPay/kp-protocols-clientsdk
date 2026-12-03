package com.kodypay.grpc.pay.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: com/kodypay/grpc/pay/v1/pay.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KodyPayTerminalServiceGrpc {

  private KodyPayTerminalServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.pay.v1.KodyPayTerminalService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.TerminalsRequest,
      com.kodypay.grpc.pay.v1.TerminalsResponse> getTerminalsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Terminals",
      requestType = com.kodypay.grpc.pay.v1.TerminalsRequest.class,
      responseType = com.kodypay.grpc.pay.v1.TerminalsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.TerminalsRequest,
      com.kodypay.grpc.pay.v1.TerminalsResponse> getTerminalsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.TerminalsRequest, com.kodypay.grpc.pay.v1.TerminalsResponse> getTerminalsMethod;
    if ((getTerminalsMethod = KodyPayTerminalServiceGrpc.getTerminalsMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getTerminalsMethod = KodyPayTerminalServiceGrpc.getTerminalsMethod) == null) {
          KodyPayTerminalServiceGrpc.getTerminalsMethod = getTerminalsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.TerminalsRequest, com.kodypay.grpc.pay.v1.TerminalsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Terminals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TerminalsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TerminalsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("Terminals"))
              .build();
        }
      }
    }
    return getTerminalsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayRequest,
      com.kodypay.grpc.pay.v1.PayResponse> getPayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Pay",
      requestType = com.kodypay.grpc.pay.v1.PayRequest.class,
      responseType = com.kodypay.grpc.pay.v1.PayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayRequest,
      com.kodypay.grpc.pay.v1.PayResponse> getPayMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayRequest, com.kodypay.grpc.pay.v1.PayResponse> getPayMethod;
    if ((getPayMethod = KodyPayTerminalServiceGrpc.getPayMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getPayMethod = KodyPayTerminalServiceGrpc.getPayMethod) == null) {
          KodyPayTerminalServiceGrpc.getPayMethod = getPayMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.PayRequest, com.kodypay.grpc.pay.v1.PayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Pay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.PayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.PayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("Pay"))
              .build();
        }
      }
    }
    return getPayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CancelRequest,
      com.kodypay.grpc.pay.v1.CancelResponse> getCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Cancel",
      requestType = com.kodypay.grpc.pay.v1.CancelRequest.class,
      responseType = com.kodypay.grpc.pay.v1.CancelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CancelRequest,
      com.kodypay.grpc.pay.v1.CancelResponse> getCancelMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CancelRequest, com.kodypay.grpc.pay.v1.CancelResponse> getCancelMethod;
    if ((getCancelMethod = KodyPayTerminalServiceGrpc.getCancelMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getCancelMethod = KodyPayTerminalServiceGrpc.getCancelMethod) == null) {
          KodyPayTerminalServiceGrpc.getCancelMethod = getCancelMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.CancelRequest, com.kodypay.grpc.pay.v1.CancelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Cancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.CancelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.CancelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("Cancel"))
              .build();
        }
      }
    }
    return getCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PaymentDetailsRequest,
      com.kodypay.grpc.pay.v1.PayResponse> getPaymentDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PaymentDetails",
      requestType = com.kodypay.grpc.pay.v1.PaymentDetailsRequest.class,
      responseType = com.kodypay.grpc.pay.v1.PayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PaymentDetailsRequest,
      com.kodypay.grpc.pay.v1.PayResponse> getPaymentDetailsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PaymentDetailsRequest, com.kodypay.grpc.pay.v1.PayResponse> getPaymentDetailsMethod;
    if ((getPaymentDetailsMethod = KodyPayTerminalServiceGrpc.getPaymentDetailsMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getPaymentDetailsMethod = KodyPayTerminalServiceGrpc.getPaymentDetailsMethod) == null) {
          KodyPayTerminalServiceGrpc.getPaymentDetailsMethod = getPaymentDetailsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.PaymentDetailsRequest, com.kodypay.grpc.pay.v1.PayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PaymentDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.PaymentDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.PayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("PaymentDetails"))
              .build();
        }
      }
    }
    return getPaymentDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.RefundRequest,
      com.kodypay.grpc.pay.v1.RefundResponse> getRefundMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Refund",
      requestType = com.kodypay.grpc.pay.v1.RefundRequest.class,
      responseType = com.kodypay.grpc.pay.v1.RefundResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.RefundRequest,
      com.kodypay.grpc.pay.v1.RefundResponse> getRefundMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.RefundRequest, com.kodypay.grpc.pay.v1.RefundResponse> getRefundMethod;
    if ((getRefundMethod = KodyPayTerminalServiceGrpc.getRefundMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getRefundMethod = KodyPayTerminalServiceGrpc.getRefundMethod) == null) {
          KodyPayTerminalServiceGrpc.getRefundMethod = getRefundMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.RefundRequest, com.kodypay.grpc.pay.v1.RefundResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Refund"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.RefundRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.RefundResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("Refund"))
              .build();
        }
      }
    }
    return getRefundMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.VoidPaymentRequest,
      com.kodypay.grpc.pay.v1.VoidPaymentResponse> getVoidMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Void",
      requestType = com.kodypay.grpc.pay.v1.VoidPaymentRequest.class,
      responseType = com.kodypay.grpc.pay.v1.VoidPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.VoidPaymentRequest,
      com.kodypay.grpc.pay.v1.VoidPaymentResponse> getVoidMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.VoidPaymentRequest, com.kodypay.grpc.pay.v1.VoidPaymentResponse> getVoidMethod;
    if ((getVoidMethod = KodyPayTerminalServiceGrpc.getVoidMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getVoidMethod = KodyPayTerminalServiceGrpc.getVoidMethod) == null) {
          KodyPayTerminalServiceGrpc.getVoidMethod = getVoidMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.VoidPaymentRequest, com.kodypay.grpc.pay.v1.VoidPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Void"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.VoidPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.VoidPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("Void"))
              .build();
        }
      }
    }
    return getVoidMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CloseBatchRequest,
      com.kodypay.grpc.pay.v1.CloseBatchResponse> getCloseBatchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CloseBatch",
      requestType = com.kodypay.grpc.pay.v1.CloseBatchRequest.class,
      responseType = com.kodypay.grpc.pay.v1.CloseBatchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CloseBatchRequest,
      com.kodypay.grpc.pay.v1.CloseBatchResponse> getCloseBatchMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CloseBatchRequest, com.kodypay.grpc.pay.v1.CloseBatchResponse> getCloseBatchMethod;
    if ((getCloseBatchMethod = KodyPayTerminalServiceGrpc.getCloseBatchMethod) == null) {
      synchronized (KodyPayTerminalServiceGrpc.class) {
        if ((getCloseBatchMethod = KodyPayTerminalServiceGrpc.getCloseBatchMethod) == null) {
          KodyPayTerminalServiceGrpc.getCloseBatchMethod = getCloseBatchMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.CloseBatchRequest, com.kodypay.grpc.pay.v1.CloseBatchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CloseBatch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.CloseBatchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.CloseBatchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPayTerminalServiceMethodDescriptorSupplier("CloseBatch"))
              .build();
        }
      }
    }
    return getCloseBatchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KodyPayTerminalServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceStub>() {
        @java.lang.Override
        public KodyPayTerminalServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPayTerminalServiceStub(channel, callOptions);
        }
      };
    return KodyPayTerminalServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KodyPayTerminalServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceBlockingStub>() {
        @java.lang.Override
        public KodyPayTerminalServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPayTerminalServiceBlockingStub(channel, callOptions);
        }
      };
    return KodyPayTerminalServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KodyPayTerminalServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPayTerminalServiceFutureStub>() {
        @java.lang.Override
        public KodyPayTerminalServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPayTerminalServiceFutureStub(channel, callOptions);
        }
      };
    return KodyPayTerminalServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void terminals(com.kodypay.grpc.pay.v1.TerminalsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TerminalsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTerminalsMethod(), responseObserver);
    }

    /**
     */
    default void pay(com.kodypay.grpc.pay.v1.PayRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPayMethod(), responseObserver);
    }

    /**
     */
    default void cancel(com.kodypay.grpc.pay.v1.CancelRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CancelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelMethod(), responseObserver);
    }

    /**
     */
    default void paymentDetails(com.kodypay.grpc.pay.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPaymentDetailsMethod(), responseObserver);
    }

    /**
     */
    default void refund(com.kodypay.grpc.pay.v1.RefundRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.RefundResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundMethod(), responseObserver);
    }

    /**
     */
    default void void_(com.kodypay.grpc.pay.v1.VoidPaymentRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.VoidPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVoidMethod(), responseObserver);
    }

    /**
     */
    default void closeBatch(com.kodypay.grpc.pay.v1.CloseBatchRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CloseBatchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCloseBatchMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KodyPayTerminalService.
   */
  public static abstract class KodyPayTerminalServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KodyPayTerminalServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KodyPayTerminalService.
   */
  public static final class KodyPayTerminalServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KodyPayTerminalServiceStub> {
    private KodyPayTerminalServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPayTerminalServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPayTerminalServiceStub(channel, callOptions);
    }

    /**
     */
    public void terminals(com.kodypay.grpc.pay.v1.TerminalsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TerminalsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTerminalsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void pay(com.kodypay.grpc.pay.v1.PayRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getPayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void cancel(com.kodypay.grpc.pay.v1.CancelRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CancelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void paymentDetails(com.kodypay.grpc.pay.v1.PaymentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPaymentDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void refund(com.kodypay.grpc.pay.v1.RefundRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.RefundResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getRefundMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void void_(com.kodypay.grpc.pay.v1.VoidPaymentRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.VoidPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVoidMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void closeBatch(com.kodypay.grpc.pay.v1.CloseBatchRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CloseBatchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCloseBatchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KodyPayTerminalService.
   */
  public static final class KodyPayTerminalServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KodyPayTerminalServiceBlockingStub> {
    private KodyPayTerminalServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPayTerminalServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPayTerminalServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.TerminalsResponse terminals(com.kodypay.grpc.pay.v1.TerminalsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTerminalsMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.pay.v1.PayResponse> pay(
        com.kodypay.grpc.pay.v1.PayRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getPayMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.CancelResponse cancel(com.kodypay.grpc.pay.v1.CancelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.PayResponse paymentDetails(com.kodypay.grpc.pay.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPaymentDetailsMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.pay.v1.RefundResponse> refund(
        com.kodypay.grpc.pay.v1.RefundRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getRefundMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.VoidPaymentResponse void_(com.kodypay.grpc.pay.v1.VoidPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVoidMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.CloseBatchResponse closeBatch(com.kodypay.grpc.pay.v1.CloseBatchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCloseBatchMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KodyPayTerminalService.
   */
  public static final class KodyPayTerminalServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KodyPayTerminalServiceFutureStub> {
    private KodyPayTerminalServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPayTerminalServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPayTerminalServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.TerminalsResponse> terminals(
        com.kodypay.grpc.pay.v1.TerminalsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTerminalsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.CancelResponse> cancel(
        com.kodypay.grpc.pay.v1.CancelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.PayResponse> paymentDetails(
        com.kodypay.grpc.pay.v1.PaymentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPaymentDetailsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.VoidPaymentResponse> void_(
        com.kodypay.grpc.pay.v1.VoidPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVoidMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.CloseBatchResponse> closeBatch(
        com.kodypay.grpc.pay.v1.CloseBatchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCloseBatchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TERMINALS = 0;
  private static final int METHODID_PAY = 1;
  private static final int METHODID_CANCEL = 2;
  private static final int METHODID_PAYMENT_DETAILS = 3;
  private static final int METHODID_REFUND = 4;
  private static final int METHODID_VOID = 5;
  private static final int METHODID_CLOSE_BATCH = 6;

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
        case METHODID_TERMINALS:
          serviceImpl.terminals((com.kodypay.grpc.pay.v1.TerminalsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TerminalsResponse>) responseObserver);
          break;
        case METHODID_PAY:
          serviceImpl.pay((com.kodypay.grpc.pay.v1.PayRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse>) responseObserver);
          break;
        case METHODID_CANCEL:
          serviceImpl.cancel((com.kodypay.grpc.pay.v1.CancelRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CancelResponse>) responseObserver);
          break;
        case METHODID_PAYMENT_DETAILS:
          serviceImpl.paymentDetails((com.kodypay.grpc.pay.v1.PaymentDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.PayResponse>) responseObserver);
          break;
        case METHODID_REFUND:
          serviceImpl.refund((com.kodypay.grpc.pay.v1.RefundRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.RefundResponse>) responseObserver);
          break;
        case METHODID_VOID:
          serviceImpl.void_((com.kodypay.grpc.pay.v1.VoidPaymentRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.VoidPaymentResponse>) responseObserver);
          break;
        case METHODID_CLOSE_BATCH:
          serviceImpl.closeBatch((com.kodypay.grpc.pay.v1.CloseBatchRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.CloseBatchResponse>) responseObserver);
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
          getTerminalsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.TerminalsRequest,
              com.kodypay.grpc.pay.v1.TerminalsResponse>(
                service, METHODID_TERMINALS)))
        .addMethod(
          getPayMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.PayRequest,
              com.kodypay.grpc.pay.v1.PayResponse>(
                service, METHODID_PAY)))
        .addMethod(
          getCancelMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.CancelRequest,
              com.kodypay.grpc.pay.v1.CancelResponse>(
                service, METHODID_CANCEL)))
        .addMethod(
          getPaymentDetailsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.PaymentDetailsRequest,
              com.kodypay.grpc.pay.v1.PayResponse>(
                service, METHODID_PAYMENT_DETAILS)))
        .addMethod(
          getRefundMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.RefundRequest,
              com.kodypay.grpc.pay.v1.RefundResponse>(
                service, METHODID_REFUND)))
        .addMethod(
          getVoidMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.VoidPaymentRequest,
              com.kodypay.grpc.pay.v1.VoidPaymentResponse>(
                service, METHODID_VOID)))
        .addMethod(
          getCloseBatchMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.CloseBatchRequest,
              com.kodypay.grpc.pay.v1.CloseBatchResponse>(
                service, METHODID_CLOSE_BATCH)))
        .build();
  }

  private static abstract class KodyPayTerminalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KodyPayTerminalServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.pay.v1.KodyPayTerminalProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KodyPayTerminalService");
    }
  }

  private static final class KodyPayTerminalServiceFileDescriptorSupplier
      extends KodyPayTerminalServiceBaseDescriptorSupplier {
    KodyPayTerminalServiceFileDescriptorSupplier() {}
  }

  private static final class KodyPayTerminalServiceMethodDescriptorSupplier
      extends KodyPayTerminalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KodyPayTerminalServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (KodyPayTerminalServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KodyPayTerminalServiceFileDescriptorSupplier())
              .addMethod(getTerminalsMethod())
              .addMethod(getPayMethod())
              .addMethod(getCancelMethod())
              .addMethod(getPaymentDetailsMethod())
              .addMethod(getRefundMethod())
              .addMethod(getVoidMethod())
              .addMethod(getCloseBatchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
