package com.kodypay.grpc.preauth.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: com/kodypay/grpc/preauth/v1/preauth.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KodyPreAuthTerminalServiceGrpc {

  private KodyPreAuthTerminalServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreAuthorise",
      requestType = com.kodypay.grpc.preauth.v1.PreAuthorisationRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.PreAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthorisationRequest, com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseMethod;
    if ((getPreAuthoriseMethod = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getPreAuthoriseMethod = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod = getPreAuthoriseMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.PreAuthorisationRequest, com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreAuthorise"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.PreAuthorisationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.PreAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("PreAuthorise"))
              .build();
        }
      }
    }
    return getPreAuthoriseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest,
      com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseWithCardTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreAuthoriseWithCardToken",
      requestType = com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.PreAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest,
      com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseWithCardTokenMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest, com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> getPreAuthoriseWithCardTokenMethod;
    if ((getPreAuthoriseWithCardTokenMethod = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getPreAuthoriseWithCardTokenMethod = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod = getPreAuthoriseWithCardTokenMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest, com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreAuthoriseWithCardToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.PreAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("PreAuthoriseWithCardToken"))
              .build();
        }
      }
    }
    return getPreAuthoriseWithCardTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> getTopUpAuthorisationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TopUpAuthorisation",
      requestType = com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> getTopUpAuthorisationMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest, com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> getTopUpAuthorisationMethod;
    if ((getTopUpAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getTopUpAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod = getTopUpAuthorisationMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest, com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TopUpAuthorisation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("TopUpAuthorisation"))
              .build();
        }
      }
    }
    return getTopUpAuthorisationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> getCaptureAuthorisationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CaptureAuthorisation",
      requestType = com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> getCaptureAuthorisationMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest, com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> getCaptureAuthorisationMethod;
    if ((getCaptureAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getCaptureAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod = getCaptureAuthorisationMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest, com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CaptureAuthorisation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("CaptureAuthorisation"))
              .build();
        }
      }
    }
    return getCaptureAuthorisationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> getReleaseAuthorisationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReleaseAuthorisation",
      requestType = com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> getReleaseAuthorisationMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest, com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> getReleaseAuthorisationMethod;
    if ((getReleaseAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getReleaseAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod = getReleaseAuthorisationMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest, com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReleaseAuthorisation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("ReleaseAuthorisation"))
              .build();
        }
      }
    }
    return getReleaseAuthorisationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> getGetPreAuthorisationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPreAuthorisation",
      requestType = com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest,
      com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> getGetPreAuthorisationMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest, com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> getGetPreAuthorisationMethod;
    if ((getGetPreAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getGetPreAuthorisationMethod = KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod = getGetPreAuthorisationMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest, com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPreAuthorisation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("GetPreAuthorisation"))
              .build();
        }
      }
    }
    return getGetPreAuthorisationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.RefundCaptureRequest,
      com.kodypay.grpc.preauth.v1.RefundCaptureResponse> getRefundCaptureMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundCapture",
      requestType = com.kodypay.grpc.preauth.v1.RefundCaptureRequest.class,
      responseType = com.kodypay.grpc.preauth.v1.RefundCaptureResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.RefundCaptureRequest,
      com.kodypay.grpc.preauth.v1.RefundCaptureResponse> getRefundCaptureMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.preauth.v1.RefundCaptureRequest, com.kodypay.grpc.preauth.v1.RefundCaptureResponse> getRefundCaptureMethod;
    if ((getRefundCaptureMethod = KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod) == null) {
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        if ((getRefundCaptureMethod = KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod) == null) {
          KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod = getRefundCaptureMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.preauth.v1.RefundCaptureRequest, com.kodypay.grpc.preauth.v1.RefundCaptureResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundCapture"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.RefundCaptureRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.preauth.v1.RefundCaptureResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceMethodDescriptorSupplier("RefundCapture"))
              .build();
        }
      }
    }
    return getRefundCaptureMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KodyPreAuthTerminalServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceStub>() {
        @java.lang.Override
        public KodyPreAuthTerminalServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPreAuthTerminalServiceStub(channel, callOptions);
        }
      };
    return KodyPreAuthTerminalServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KodyPreAuthTerminalServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceBlockingStub>() {
        @java.lang.Override
        public KodyPreAuthTerminalServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPreAuthTerminalServiceBlockingStub(channel, callOptions);
        }
      };
    return KodyPreAuthTerminalServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KodyPreAuthTerminalServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KodyPreAuthTerminalServiceFutureStub>() {
        @java.lang.Override
        public KodyPreAuthTerminalServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KodyPreAuthTerminalServiceFutureStub(channel, callOptions);
        }
      };
    return KodyPreAuthTerminalServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     * <pre>
     * Initiates a pre-authorisation on a specific payment terminal.
     * The terminal will then prompt the customer to present their card.
     * </pre>
     */
    default void preAuthorise(com.kodypay.grpc.preauth.v1.PreAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreAuthoriseMethod(), responseObserver);
    }

    /**
     * <pre>
     * Initiates a pre-authorisation using a stored card token.
     * </pre>
     */
    default void preAuthoriseWithCardToken(com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreAuthoriseWithCardTokenMethod(), responseObserver);
    }

    /**
     * <pre>
     * Increases the authorised amount on an existing pre-authorisation.
     * </pre>
     */
    default void topUpAuthorisation(com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTopUpAuthorisationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Captures the funds from an existing pre-authorisation to finalise a payment.
     * </pre>
     */
    default void captureAuthorisation(com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCaptureAuthorisationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Releases the hold on funds from an existing pre-authorisation.
     * </pre>
     */
    default void releaseAuthorisation(com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReleaseAuthorisationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Retrieves the current state and details of a pre-authorisation.
     * </pre>
     */
    default void getPreAuthorisation(com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPreAuthorisationMethod(), responseObserver);
    }

    /**
     * <pre>
     * Issues a refund against a previously captured authorisation using the capture_id.
     * </pre>
     */
    default void refundCapture(com.kodypay.grpc.preauth.v1.RefundCaptureRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.RefundCaptureResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundCaptureMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KodyPreAuthTerminalService.
   */
  public static abstract class KodyPreAuthTerminalServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KodyPreAuthTerminalServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KodyPreAuthTerminalService.
   */
  public static final class KodyPreAuthTerminalServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KodyPreAuthTerminalServiceStub> {
    private KodyPreAuthTerminalServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPreAuthTerminalServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPreAuthTerminalServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Initiates a pre-authorisation on a specific payment terminal.
     * The terminal will then prompt the customer to present their card.
     * </pre>
     */
    public void preAuthorise(com.kodypay.grpc.preauth.v1.PreAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getPreAuthoriseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Initiates a pre-authorisation using a stored card token.
     * </pre>
     */
    public void preAuthoriseWithCardToken(com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getPreAuthoriseWithCardTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Increases the authorised amount on an existing pre-authorisation.
     * </pre>
     */
    public void topUpAuthorisation(com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getTopUpAuthorisationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Captures the funds from an existing pre-authorisation to finalise a payment.
     * </pre>
     */
    public void captureAuthorisation(com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCaptureAuthorisationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Releases the hold on funds from an existing pre-authorisation.
     * </pre>
     */
    public void releaseAuthorisation(com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReleaseAuthorisationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Retrieves the current state and details of a pre-authorisation.
     * </pre>
     */
    public void getPreAuthorisation(com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPreAuthorisationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Issues a refund against a previously captured authorisation using the capture_id.
     * </pre>
     */
    public void refundCapture(com.kodypay.grpc.preauth.v1.RefundCaptureRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.RefundCaptureResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundCaptureMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KodyPreAuthTerminalService.
   */
  public static final class KodyPreAuthTerminalServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KodyPreAuthTerminalServiceBlockingStub> {
    private KodyPreAuthTerminalServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPreAuthTerminalServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPreAuthTerminalServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Initiates a pre-authorisation on a specific payment terminal.
     * The terminal will then prompt the customer to present their card.
     * </pre>
     */
    public java.util.Iterator<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> preAuthorise(
        com.kodypay.grpc.preauth.v1.PreAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getPreAuthoriseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Initiates a pre-authorisation using a stored card token.
     * </pre>
     */
    public java.util.Iterator<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse> preAuthoriseWithCardToken(
        com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getPreAuthoriseWithCardTokenMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Increases the authorised amount on an existing pre-authorisation.
     * </pre>
     */
    public java.util.Iterator<com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse> topUpAuthorisation(
        com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getTopUpAuthorisationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Captures the funds from an existing pre-authorisation to finalise a payment.
     * </pre>
     */
    public com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse captureAuthorisation(com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCaptureAuthorisationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Releases the hold on funds from an existing pre-authorisation.
     * </pre>
     */
    public com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse releaseAuthorisation(com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReleaseAuthorisationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Retrieves the current state and details of a pre-authorisation.
     * </pre>
     */
    public com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse getPreAuthorisation(com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPreAuthorisationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Issues a refund against a previously captured authorisation using the capture_id.
     * </pre>
     */
    public com.kodypay.grpc.preauth.v1.RefundCaptureResponse refundCapture(com.kodypay.grpc.preauth.v1.RefundCaptureRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundCaptureMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KodyPreAuthTerminalService.
   */
  public static final class KodyPreAuthTerminalServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KodyPreAuthTerminalServiceFutureStub> {
    private KodyPreAuthTerminalServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KodyPreAuthTerminalServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KodyPreAuthTerminalServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Captures the funds from an existing pre-authorisation to finalise a payment.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse> captureAuthorisation(
        com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCaptureAuthorisationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Releases the hold on funds from an existing pre-authorisation.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse> releaseAuthorisation(
        com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReleaseAuthorisationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Retrieves the current state and details of a pre-authorisation.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse> getPreAuthorisation(
        com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPreAuthorisationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Issues a refund against a previously captured authorisation using the capture_id.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.preauth.v1.RefundCaptureResponse> refundCapture(
        com.kodypay.grpc.preauth.v1.RefundCaptureRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundCaptureMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PRE_AUTHORISE = 0;
  private static final int METHODID_PRE_AUTHORISE_WITH_CARD_TOKEN = 1;
  private static final int METHODID_TOP_UP_AUTHORISATION = 2;
  private static final int METHODID_CAPTURE_AUTHORISATION = 3;
  private static final int METHODID_RELEASE_AUTHORISATION = 4;
  private static final int METHODID_GET_PRE_AUTHORISATION = 5;
  private static final int METHODID_REFUND_CAPTURE = 6;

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
        case METHODID_PRE_AUTHORISE:
          serviceImpl.preAuthorise((com.kodypay.grpc.preauth.v1.PreAuthorisationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>) responseObserver);
          break;
        case METHODID_PRE_AUTHORISE_WITH_CARD_TOKEN:
          serviceImpl.preAuthoriseWithCardToken((com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>) responseObserver);
          break;
        case METHODID_TOP_UP_AUTHORISATION:
          serviceImpl.topUpAuthorisation((com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse>) responseObserver);
          break;
        case METHODID_CAPTURE_AUTHORISATION:
          serviceImpl.captureAuthorisation((com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse>) responseObserver);
          break;
        case METHODID_RELEASE_AUTHORISATION:
          serviceImpl.releaseAuthorisation((com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse>) responseObserver);
          break;
        case METHODID_GET_PRE_AUTHORISATION:
          serviceImpl.getPreAuthorisation((com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse>) responseObserver);
          break;
        case METHODID_REFUND_CAPTURE:
          serviceImpl.refundCapture((com.kodypay.grpc.preauth.v1.RefundCaptureRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.preauth.v1.RefundCaptureResponse>) responseObserver);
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
          getPreAuthoriseMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.PreAuthorisationRequest,
              com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>(
                service, METHODID_PRE_AUTHORISE)))
        .addMethod(
          getPreAuthoriseWithCardTokenMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.PreAuthoriseWithCardTokenRequest,
              com.kodypay.grpc.preauth.v1.PreAuthorisationResponse>(
                service, METHODID_PRE_AUTHORISE_WITH_CARD_TOKEN)))
        .addMethod(
          getTopUpAuthorisationMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.TopUpAuthorisationRequest,
              com.kodypay.grpc.preauth.v1.TopUpAuthorisationResponse>(
                service, METHODID_TOP_UP_AUTHORISATION)))
        .addMethod(
          getCaptureAuthorisationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.CaptureAuthorisationRequest,
              com.kodypay.grpc.preauth.v1.CaptureAuthorisationResponse>(
                service, METHODID_CAPTURE_AUTHORISATION)))
        .addMethod(
          getReleaseAuthorisationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.ReleaseAuthorisationRequest,
              com.kodypay.grpc.preauth.v1.ReleaseAuthorisationResponse>(
                service, METHODID_RELEASE_AUTHORISATION)))
        .addMethod(
          getGetPreAuthorisationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.GetPreAuthorisationRequest,
              com.kodypay.grpc.preauth.v1.GetPreAuthorisationResponse>(
                service, METHODID_GET_PRE_AUTHORISATION)))
        .addMethod(
          getRefundCaptureMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.preauth.v1.RefundCaptureRequest,
              com.kodypay.grpc.preauth.v1.RefundCaptureResponse>(
                service, METHODID_REFUND_CAPTURE)))
        .build();
  }

  private static abstract class KodyPreAuthTerminalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KodyPreAuthTerminalServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.preauth.v1.KodyPreAuthProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KodyPreAuthTerminalService");
    }
  }

  private static final class KodyPreAuthTerminalServiceFileDescriptorSupplier
      extends KodyPreAuthTerminalServiceBaseDescriptorSupplier {
    KodyPreAuthTerminalServiceFileDescriptorSupplier() {}
  }

  private static final class KodyPreAuthTerminalServiceMethodDescriptorSupplier
      extends KodyPreAuthTerminalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KodyPreAuthTerminalServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (KodyPreAuthTerminalServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KodyPreAuthTerminalServiceFileDescriptorSupplier())
              .addMethod(getPreAuthoriseMethod())
              .addMethod(getPreAuthoriseWithCardTokenMethod())
              .addMethod(getTopUpAuthorisationMethod())
              .addMethod(getCaptureAuthorisationMethod())
              .addMethod(getReleaseAuthorisationMethod())
              .addMethod(getGetPreAuthorisationMethod())
              .addMethod(getRefundCaptureMethod())
              .build();
        }
      }
    }
    return result;
  }
}
