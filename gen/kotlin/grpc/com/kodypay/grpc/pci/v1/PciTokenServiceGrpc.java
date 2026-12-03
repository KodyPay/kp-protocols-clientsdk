package com.kodypay.grpc.pci.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * All service requests require X-API-Key header with 'API Key' value.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: com/kodypay/grpc/pci/v1/pci.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PciTokenServiceGrpc {

  private PciTokenServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.pci.v1.PciTokenService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.TokeniseCardRequest,
      com.kodypay.grpc.pci.v1.TokeniseCardResponse> getTokeniseCardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TokeniseCard",
      requestType = com.kodypay.grpc.pci.v1.TokeniseCardRequest.class,
      responseType = com.kodypay.grpc.pci.v1.TokeniseCardResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.TokeniseCardRequest,
      com.kodypay.grpc.pci.v1.TokeniseCardResponse> getTokeniseCardMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.TokeniseCardRequest, com.kodypay.grpc.pci.v1.TokeniseCardResponse> getTokeniseCardMethod;
    if ((getTokeniseCardMethod = PciTokenServiceGrpc.getTokeniseCardMethod) == null) {
      synchronized (PciTokenServiceGrpc.class) {
        if ((getTokeniseCardMethod = PciTokenServiceGrpc.getTokeniseCardMethod) == null) {
          PciTokenServiceGrpc.getTokeniseCardMethod = getTokeniseCardMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pci.v1.TokeniseCardRequest, com.kodypay.grpc.pci.v1.TokeniseCardResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TokeniseCard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pci.v1.TokeniseCardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pci.v1.TokeniseCardResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PciTokenServiceMethodDescriptorSupplier("TokeniseCard"))
              .build();
        }
      }
    }
    return getTokeniseCardMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.DetokeniseCardRequest,
      com.kodypay.grpc.pci.v1.DetokeniseCardResponse> getDetokeniseCardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DetokeniseCard",
      requestType = com.kodypay.grpc.pci.v1.DetokeniseCardRequest.class,
      responseType = com.kodypay.grpc.pci.v1.DetokeniseCardResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.DetokeniseCardRequest,
      com.kodypay.grpc.pci.v1.DetokeniseCardResponse> getDetokeniseCardMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.pci.v1.DetokeniseCardRequest, com.kodypay.grpc.pci.v1.DetokeniseCardResponse> getDetokeniseCardMethod;
    if ((getDetokeniseCardMethod = PciTokenServiceGrpc.getDetokeniseCardMethod) == null) {
      synchronized (PciTokenServiceGrpc.class) {
        if ((getDetokeniseCardMethod = PciTokenServiceGrpc.getDetokeniseCardMethod) == null) {
          PciTokenServiceGrpc.getDetokeniseCardMethod = getDetokeniseCardMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.pci.v1.DetokeniseCardRequest, com.kodypay.grpc.pci.v1.DetokeniseCardResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DetokeniseCard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pci.v1.DetokeniseCardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.pci.v1.DetokeniseCardResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PciTokenServiceMethodDescriptorSupplier("DetokeniseCard"))
              .build();
        }
      }
    }
    return getDetokeniseCardMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PciTokenServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceStub>() {
        @java.lang.Override
        public PciTokenServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PciTokenServiceStub(channel, callOptions);
        }
      };
    return PciTokenServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PciTokenServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceBlockingStub>() {
        @java.lang.Override
        public PciTokenServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PciTokenServiceBlockingStub(channel, callOptions);
        }
      };
    return PciTokenServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PciTokenServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PciTokenServiceFutureStub>() {
        @java.lang.Override
        public PciTokenServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PciTokenServiceFutureStub(channel, callOptions);
        }
      };
    return PciTokenServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value.
   * </pre>
   */
  public interface AsyncService {

    /**
     */
    default void tokeniseCard(com.kodypay.grpc.pci.v1.TokeniseCardRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.TokeniseCardResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTokeniseCardMethod(), responseObserver);
    }

    /**
     */
    default void detokeniseCard(com.kodypay.grpc.pci.v1.DetokeniseCardRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.DetokeniseCardResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetokeniseCardMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PciTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value.
   * </pre>
   */
  public static abstract class PciTokenServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PciTokenServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PciTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value.
   * </pre>
   */
  public static final class PciTokenServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PciTokenServiceStub> {
    private PciTokenServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PciTokenServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PciTokenServiceStub(channel, callOptions);
    }

    /**
     */
    public void tokeniseCard(com.kodypay.grpc.pci.v1.TokeniseCardRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.TokeniseCardResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTokeniseCardMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void detokeniseCard(com.kodypay.grpc.pci.v1.DetokeniseCardRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.DetokeniseCardResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetokeniseCardMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PciTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value.
   * </pre>
   */
  public static final class PciTokenServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PciTokenServiceBlockingStub> {
    private PciTokenServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PciTokenServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PciTokenServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.kodypay.grpc.pci.v1.TokeniseCardResponse tokeniseCard(com.kodypay.grpc.pci.v1.TokeniseCardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTokeniseCardMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.pci.v1.DetokeniseCardResponse detokeniseCard(com.kodypay.grpc.pci.v1.DetokeniseCardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetokeniseCardMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PciTokenService.
   * <pre>
   * All service requests require X-API-Key header with 'API Key' value.
   * </pre>
   */
  public static final class PciTokenServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PciTokenServiceFutureStub> {
    private PciTokenServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PciTokenServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PciTokenServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pci.v1.TokeniseCardResponse> tokeniseCard(
        com.kodypay.grpc.pci.v1.TokeniseCardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTokeniseCardMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.pci.v1.DetokeniseCardResponse> detokeniseCard(
        com.kodypay.grpc.pci.v1.DetokeniseCardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetokeniseCardMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TOKENISE_CARD = 0;
  private static final int METHODID_DETOKENISE_CARD = 1;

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
        case METHODID_TOKENISE_CARD:
          serviceImpl.tokeniseCard((com.kodypay.grpc.pci.v1.TokeniseCardRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.TokeniseCardResponse>) responseObserver);
          break;
        case METHODID_DETOKENISE_CARD:
          serviceImpl.detokeniseCard((com.kodypay.grpc.pci.v1.DetokeniseCardRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.pci.v1.DetokeniseCardResponse>) responseObserver);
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
          getTokeniseCardMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pci.v1.TokeniseCardRequest,
              com.kodypay.grpc.pci.v1.TokeniseCardResponse>(
                service, METHODID_TOKENISE_CARD)))
        .addMethod(
          getDetokeniseCardMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.pci.v1.DetokeniseCardRequest,
              com.kodypay.grpc.pci.v1.DetokeniseCardResponse>(
                service, METHODID_DETOKENISE_CARD)))
        .build();
  }

  private static abstract class PciTokenServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PciTokenServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.pci.v1.KodyPciTokenProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PciTokenService");
    }
  }

  private static final class PciTokenServiceFileDescriptorSupplier
      extends PciTokenServiceBaseDescriptorSupplier {
    PciTokenServiceFileDescriptorSupplier() {}
  }

  private static final class PciTokenServiceMethodDescriptorSupplier
      extends PciTokenServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PciTokenServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PciTokenServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PciTokenServiceFileDescriptorSupplier())
              .addMethod(getTokeniseCardMethod())
              .addMethod(getDetokeniseCardMethod())
              .build();
        }
      }
    }
    return result;
  }
}
