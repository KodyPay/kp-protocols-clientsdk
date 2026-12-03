package com.kodypay.grpc.pay.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * All service requests require X-API-Key header with 'API Key' value
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: com/kodypay/grpc/pay/v1/token.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KodyTerminalTokenServiceGrpc {

  private KodyTerminalTokenServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.pay.v1.KodyTerminalTokenService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CreateCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenDetailsResponse> getCreateCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCardToken",
      requestType = com.kodypay.grpc.pay.v1.CreateCardTokenRequest.class,
      responseType = com.kodypay.grpc.pay.v1.TokenDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CreateCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenDetailsResponse> getCreateCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.CreateCardTokenRequest, com.kodypay.grpc.pay.v1.TokenDetailsResponse> getCreateCardTokenMethod;
    if ((getCreateCardTokenMethod = KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod) == null) {
      synchronized (KodyTerminalTokenServiceGrpc.class) {
        if ((getCreateCardTokenMethod = KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod) == null) {
          KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod = getCreateCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.CreateCardTokenRequest, com.kodypay.grpc.pay.v1.TokenDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.CreateCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TokenDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyTerminalTokenServiceMethodDescriptorSupplier("CreateCardToken"))
              .build();
        }
      }
    }
    return getCreateCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenDetailsResponse> getGetCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCardToken",
      requestType = com.kodypay.grpc.pay.v1.GetCardTokenRequest.class,
      responseType = com.kodypay.grpc.pay.v1.TokenDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenDetailsResponse> getGetCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetCardTokenRequest, com.kodypay.grpc.pay.v1.TokenDetailsResponse> getGetCardTokenMethod;
    if ((getGetCardTokenMethod = KodyTerminalTokenServiceGrpc.getGetCardTokenMethod) == null) {
      synchronized (KodyTerminalTokenServiceGrpc.class) {
        if ((getGetCardTokenMethod = KodyTerminalTokenServiceGrpc.getGetCardTokenMethod) == null) {
          KodyTerminalTokenServiceGrpc.getGetCardTokenMethod = getGetCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.GetCardTokenRequest, com.kodypay.grpc.pay.v1.TokenDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.GetCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TokenDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyTerminalTokenServiceMethodDescriptorSupplier("GetCardToken"))
              .build();
        }
      }
    }
    return getGetCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayWithCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenPaymentResponse> getPayWithCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PayWithCardToken",
      requestType = com.kodypay.grpc.pay.v1.PayWithCardTokenRequest.class,
      responseType = com.kodypay.grpc.pay.v1.TokenPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayWithCardTokenRequest,
      com.kodypay.grpc.pay.v1.TokenPaymentResponse> getPayWithCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.PayWithCardTokenRequest, com.kodypay.grpc.pay.v1.TokenPaymentResponse> getPayWithCardTokenMethod;
    if ((getPayWithCardTokenMethod = KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod) == null) {
      synchronized (KodyTerminalTokenServiceGrpc.class) {
        if ((getPayWithCardTokenMethod = KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod) == null) {
          KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod = getPayWithCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.PayWithCardTokenRequest, com.kodypay.grpc.pay.v1.TokenPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PayWithCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.PayWithCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TokenPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyTerminalTokenServiceMethodDescriptorSupplier("PayWithCardToken"))
              .build();
        }
      }
    }
    return getPayWithCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetTokenPaymentRequest,
      com.kodypay.grpc.pay.v1.TokenPaymentResponse> getGetTokenPaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTokenPayment",
      requestType = com.kodypay.grpc.pay.v1.GetTokenPaymentRequest.class,
      responseType = com.kodypay.grpc.pay.v1.TokenPaymentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetTokenPaymentRequest,
      com.kodypay.grpc.pay.v1.TokenPaymentResponse> getGetTokenPaymentMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pay.v1.GetTokenPaymentRequest, com.kodypay.grpc.pay.v1.TokenPaymentResponse> getGetTokenPaymentMethod;
    if ((getGetTokenPaymentMethod = KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod) == null) {
      synchronized (KodyTerminalTokenServiceGrpc.class) {
        if ((getGetTokenPaymentMethod = KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod) == null) {
          KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod = getGetTokenPaymentMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pay.v1.GetTokenPaymentRequest, com.kodypay.grpc.pay.v1.TokenPaymentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTokenPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.GetTokenPaymentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pay.v1.TokenPaymentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyTerminalTokenServiceMethodDescriptorSupplier("GetTokenPayment"))
              .build();
        }
      }
    }
    return getGetTokenPaymentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KodyTerminalTokenServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceStub>() {
        @java.lang.Override
        public KodyTerminalTokenServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyTerminalTokenServiceStub(channel, callOptions);
        }
      };
    return KodyTerminalTokenServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KodyTerminalTokenServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceBlockingStub>() {
        @java.lang.Override
        public KodyTerminalTokenServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyTerminalTokenServiceBlockingStub(channel, callOptions);
        }
      };
    return KodyTerminalTokenServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KodyTerminalTokenServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyTerminalTokenServiceFutureStub>() {
        @java.lang.Override
        public KodyTerminalTokenServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyTerminalTokenServiceFutureStub(channel, callOptions);
        }
      };
    return KodyTerminalTokenServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void createCardToken(com.kodypay.grpc.pay.v1.CreateCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void getCardToken(com.kodypay.grpc.pay.v1.GetCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void payWithCardToken(com.kodypay.grpc.pay.v1.PayWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPayWithCardTokenMethod(), responseObserver);
    }

    /**
     */
    default void getTokenPayment(com.kodypay.grpc.pay.v1.GetTokenPaymentRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTokenPaymentMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KodyTerminalTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static abstract class KodyTerminalTokenServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KodyTerminalTokenServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KodyTerminalTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyTerminalTokenServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KodyTerminalTokenServiceStub> {
    private KodyTerminalTokenServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyTerminalTokenServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyTerminalTokenServiceStub(channel, callOptions);
    }

    /**
     */
    public void createCardToken(com.kodypay.grpc.pay.v1.CreateCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getCreateCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCardToken(com.kodypay.grpc.pay.v1.GetCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void payWithCardToken(com.kodypay.grpc.pay.v1.PayWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPayWithCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getTokenPayment(com.kodypay.grpc.pay.v1.GetTokenPaymentRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTokenPaymentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KodyTerminalTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyTerminalTokenServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KodyTerminalTokenServiceBlockingStub> {
    private KodyTerminalTokenServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyTerminalTokenServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyTerminalTokenServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.pay.v1.TokenDetailsResponse> createCardToken(
        com.kodypay.grpc.pay.v1.CreateCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getCreateCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.TokenDetailsResponse getCardToken(com.kodypay.grpc.pay.v1.GetCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.TokenPaymentResponse payWithCardToken(com.kodypay.grpc.pay.v1.PayWithCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPayWithCardTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pay.v1.TokenPaymentResponse getTokenPayment(com.kodypay.grpc.pay.v1.GetTokenPaymentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTokenPaymentMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KodyTerminalTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value
   * </pre>
   */
  public static final class KodyTerminalTokenServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KodyTerminalTokenServiceFutureStub> {
    private KodyTerminalTokenServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyTerminalTokenServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyTerminalTokenServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.TokenDetailsResponse> getCardToken(
        com.kodypay.grpc.pay.v1.GetCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.TokenPaymentResponse> payWithCardToken(
        com.kodypay.grpc.pay.v1.PayWithCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPayWithCardTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pay.v1.TokenPaymentResponse> getTokenPayment(
        com.kodypay.grpc.pay.v1.GetTokenPaymentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTokenPaymentMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_CARD_TOKEN = 0;
  private static final int METHODID_GET_CARD_TOKEN = 1;
  private static final int METHODID_PAY_WITH_CARD_TOKEN = 2;
  private static final int METHODID_GET_TOKEN_PAYMENT = 3;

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
        case METHODID_CREATE_CARD_TOKEN:
          serviceImpl.createCardToken((com.kodypay.grpc.pay.v1.CreateCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse>) responseObserver);
          break;
        case METHODID_GET_CARD_TOKEN:
          serviceImpl.getCardToken((com.kodypay.grpc.pay.v1.GetCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenDetailsResponse>) responseObserver);
          break;
        case METHODID_PAY_WITH_CARD_TOKEN:
          serviceImpl.payWithCardToken((com.kodypay.grpc.pay.v1.PayWithCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse>) responseObserver);
          break;
        case METHODID_GET_TOKEN_PAYMENT:
          serviceImpl.getTokenPayment((com.kodypay.grpc.pay.v1.GetTokenPaymentRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pay.v1.TokenPaymentResponse>) responseObserver);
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
          getCreateCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.CreateCardTokenRequest,
              com.kodypay.grpc.pay.v1.TokenDetailsResponse>(
                service, METHODID_CREATE_CARD_TOKEN)))
        .addMethod(
          getGetCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.GetCardTokenRequest,
              com.kodypay.grpc.pay.v1.TokenDetailsResponse>(
                service, METHODID_GET_CARD_TOKEN)))
        .addMethod(
          getPayWithCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.PayWithCardTokenRequest,
              com.kodypay.grpc.pay.v1.TokenPaymentResponse>(
                service, METHODID_PAY_WITH_CARD_TOKEN)))
        .addMethod(
          getGetTokenPaymentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pay.v1.GetTokenPaymentRequest,
              com.kodypay.grpc.pay.v1.TokenPaymentResponse>(
                service, METHODID_GET_TOKEN_PAYMENT)))
        .build();
  }

  private static abstract class KodyTerminalTokenServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KodyTerminalTokenServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.pay.v1.KodyTerminalTokenProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KodyTerminalTokenService");
    }
  }

  private static final class KodyTerminalTokenServiceFileDescriptorSupplier
      extends KodyTerminalTokenServiceBaseDescriptorSupplier {
    KodyTerminalTokenServiceFileDescriptorSupplier() {}
  }

  private static final class KodyTerminalTokenServiceMethodDescriptorSupplier
      extends KodyTerminalTokenServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KodyTerminalTokenServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (KodyTerminalTokenServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KodyTerminalTokenServiceFileDescriptorSupplier())
              .addMethod(getCreateCardTokenMethod())
              .addMethod(getGetCardTokenMethod())
              .addMethod(getPayWithCardTokenMethod())
              .addMethod(getGetTokenPaymentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
