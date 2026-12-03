package com.kodypay.grpc.poc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: com/kodypay/grpc/poc/poc.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PocServiceGrpc {

  private PocServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.poc.PocService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.poc.Poc.ErrorCodePocRequest,
      com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> getErrorCodePocMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ErrorCodePoc",
      requestType = com.kodypay.grpc.poc.Poc.ErrorCodePocRequest.class,
      responseType = com.kodypay.grpc.poc.Poc.ErrorCodePocResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.poc.Poc.ErrorCodePocRequest,
      com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> getErrorCodePocMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.poc.Poc.ErrorCodePocRequest, com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> getErrorCodePocMethod;
    if ((getErrorCodePocMethod = PocServiceGrpc.getErrorCodePocMethod) == null) {
      synchronized (PocServiceGrpc.class) {
        if ((getErrorCodePocMethod = PocServiceGrpc.getErrorCodePocMethod) == null) {
          PocServiceGrpc.getErrorCodePocMethod = getErrorCodePocMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.poc.Poc.ErrorCodePocRequest, com.kodypay.grpc.poc.Poc.ErrorCodePocResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ErrorCodePoc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.poc.Poc.ErrorCodePocRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.poc.Poc.ErrorCodePocResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PocServiceMethodDescriptorSupplier("ErrorCodePoc"))
              .build();
        }
      }
    }
    return getErrorCodePocMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PocServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PocServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PocServiceStub>() {
        @java.lang.Override
        public PocServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PocServiceStub(channel, callOptions);
        }
      };
    return PocServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PocServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PocServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PocServiceBlockingStub>() {
        @java.lang.Override
        public PocServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PocServiceBlockingStub(channel, callOptions);
        }
      };
    return PocServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PocServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PocServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PocServiceFutureStub>() {
        @java.lang.Override
        public PocServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PocServiceFutureStub(channel, callOptions);
        }
      };
    return PocServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void errorCodePoc(com.kodypay.grpc.poc.Poc.ErrorCodePocRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getErrorCodePocMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PocService.
   */
  public static abstract class PocServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PocServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PocService.
   */
  public static final class PocServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PocServiceStub> {
    private PocServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PocServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PocServiceStub(channel, callOptions);
    }

    /**
     */
    public void errorCodePoc(com.kodypay.grpc.poc.Poc.ErrorCodePocRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getErrorCodePocMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PocService.
   */
  public static final class PocServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PocServiceBlockingStub> {
    private PocServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PocServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PocServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.kodypay.grpc.poc.Poc.ErrorCodePocResponse errorCodePoc(com.kodypay.grpc.poc.Poc.ErrorCodePocRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getErrorCodePocMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PocService.
   */
  public static final class PocServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PocServiceFutureStub> {
    private PocServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PocServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PocServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.poc.Poc.ErrorCodePocResponse> errorCodePoc(
        com.kodypay.grpc.poc.Poc.ErrorCodePocRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getErrorCodePocMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ERROR_CODE_POC = 0;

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
        case METHODID_ERROR_CODE_POC:
          serviceImpl.errorCodePoc((com.kodypay.grpc.poc.Poc.ErrorCodePocRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.poc.Poc.ErrorCodePocResponse>) responseObserver);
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
          getErrorCodePocMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.poc.Poc.ErrorCodePocRequest,
              com.kodypay.grpc.poc.Poc.ErrorCodePocResponse>(
                service, METHODID_ERROR_CODE_POC)))
        .build();
  }

  private static abstract class PocServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PocServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.poc.Poc.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PocService");
    }
  }

  private static final class PocServiceFileDescriptorSupplier
      extends PocServiceBaseDescriptorSupplier {
    PocServiceFileDescriptorSupplier() {}
  }

  private static final class PocServiceMethodDescriptorSupplier
      extends PocServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PocServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PocServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PocServiceFileDescriptorSupplier())
              .addMethod(getErrorCodePocMethod())
              .build();
        }
      }
    }
    return result;
  }
}
