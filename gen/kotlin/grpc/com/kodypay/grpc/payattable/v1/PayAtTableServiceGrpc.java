package com.kodypay.grpc.payattable.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Service definition for Pay&#64;Table operations
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: com/kodypay/grpc/payattable/v1/pay_at_table.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PayAtTableServiceGrpc {

  private PayAtTableServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.payattable.v1.PayAtTableService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest,
      com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> getFindChecksMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FindChecks",
      requestType = com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest.class,
      responseType = com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest,
      com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> getFindChecksMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest, com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> getFindChecksMethod;
    if ((getFindChecksMethod = PayAtTableServiceGrpc.getFindChecksMethod) == null) {
      synchronized (PayAtTableServiceGrpc.class) {
        if ((getFindChecksMethod = PayAtTableServiceGrpc.getFindChecksMethod) == null) {
          PayAtTableServiceGrpc.getFindChecksMethod = getFindChecksMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest, com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FindChecks"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PayAtTableServiceMethodDescriptorSupplier("FindChecks"))
              .build();
        }
      }
    }
    return getFindChecksMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PayAtTableServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceStub>() {
        @java.lang.Override
        public PayAtTableServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PayAtTableServiceStub(channel, callOptions);
        }
      };
    return PayAtTableServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PayAtTableServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceBlockingStub>() {
        @java.lang.Override
        public PayAtTableServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PayAtTableServiceBlockingStub(channel, callOptions);
        }
      };
    return PayAtTableServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PayAtTableServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PayAtTableServiceFutureStub>() {
        @java.lang.Override
        public PayAtTableServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PayAtTableServiceFutureStub(channel, callOptions);
        }
      };
    return PayAtTableServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Service definition for Pay&#64;Table operations
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Find open checks based on search criteria (e.g., table number, check number)
     * </pre>
     */
    default void findChecks(com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindChecksMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PayAtTableService.
   * <pre>
   * Service definition for Pay&#64;Table operations
   * </pre>
   */
  public static abstract class PayAtTableServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PayAtTableServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PayAtTableService.
   * <pre>
   * Service definition for Pay&#64;Table operations
   * </pre>
   */
  public static final class PayAtTableServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PayAtTableServiceStub> {
    private PayAtTableServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PayAtTableServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PayAtTableServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Find open checks based on search criteria (e.g., table number, check number)
     * </pre>
     */
    public void findChecks(com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindChecksMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PayAtTableService.
   * <pre>
   * Service definition for Pay&#64;Table operations
   * </pre>
   */
  public static final class PayAtTableServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PayAtTableServiceBlockingStub> {
    private PayAtTableServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PayAtTableServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PayAtTableServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Find open checks based on search criteria (e.g., table number, check number)
     * </pre>
     */
    public com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse findChecks(com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindChecksMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PayAtTableService.
   * <pre>
   * Service definition for Pay&#64;Table operations
   * </pre>
   */
  public static final class PayAtTableServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PayAtTableServiceFutureStub> {
    private PayAtTableServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PayAtTableServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PayAtTableServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Find open checks based on search criteria (e.g., table number, check number)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse> findChecks(
        com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindChecksMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_CHECKS = 0;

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
        case METHODID_FIND_CHECKS:
          serviceImpl.findChecks((com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse>) responseObserver);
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
          getFindChecksMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksRequest,
              com.kodypay.grpc.payattable.v1.PayAtTable.FindChecksResponse>(
                service, METHODID_FIND_CHECKS)))
        .build();
  }

  private static abstract class PayAtTableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PayAtTableServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.payattable.v1.PayAtTable.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PayAtTableService");
    }
  }

  private static final class PayAtTableServiceFileDescriptorSupplier
      extends PayAtTableServiceBaseDescriptorSupplier {
    PayAtTableServiceFileDescriptorSupplier() {}
  }

  private static final class PayAtTableServiceMethodDescriptorSupplier
      extends PayAtTableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PayAtTableServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PayAtTableServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PayAtTableServiceFileDescriptorSupplier())
              .addMethod(getFindChecksMethod())
              .build();
        }
      }
    }
    return result;
  }
}
