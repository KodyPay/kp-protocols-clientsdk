package com.kodypay.grpc.utils.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: com/kodypay/grpc/utils/v1/logging.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LoggingServiceGrpc {

  private LoggingServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.utils.v1.LoggingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest,
      com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLogs",
      requestType = com.kodypay.grpc.utils.v1.GetLogsRequest.class,
      responseType = com.kodypay.grpc.utils.v1.GetLogsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest,
      com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest, com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsMethod;
    if ((getGetLogsMethod = LoggingServiceGrpc.getGetLogsMethod) == null) {
      synchronized (LoggingServiceGrpc.class) {
        if ((getGetLogsMethod = LoggingServiceGrpc.getGetLogsMethod) == null) {
          LoggingServiceGrpc.getGetLogsMethod = getGetLogsMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.utils.v1.GetLogsRequest, com.kodypay.grpc.utils.v1.GetLogsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLogs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.utils.v1.GetLogsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.utils.v1.GetLogsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoggingServiceMethodDescriptorSupplier("GetLogs"))
              .build();
        }
      }
    }
    return getGetLogsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest,
      com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLogsStream",
      requestType = com.kodypay.grpc.utils.v1.GetLogsRequest.class,
      responseType = com.kodypay.grpc.utils.v1.GetLogsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest,
      com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsStreamMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.utils.v1.GetLogsRequest, com.kodypay.grpc.utils.v1.GetLogsResponse> getGetLogsStreamMethod;
    if ((getGetLogsStreamMethod = LoggingServiceGrpc.getGetLogsStreamMethod) == null) {
      synchronized (LoggingServiceGrpc.class) {
        if ((getGetLogsStreamMethod = LoggingServiceGrpc.getGetLogsStreamMethod) == null) {
          LoggingServiceGrpc.getGetLogsStreamMethod = getGetLogsStreamMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.utils.v1.GetLogsRequest, com.kodypay.grpc.utils.v1.GetLogsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLogsStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.utils.v1.GetLogsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.utils.v1.GetLogsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoggingServiceMethodDescriptorSupplier("GetLogsStream"))
              .build();
        }
      }
    }
    return getGetLogsStreamMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LoggingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceStub>() {
        @java.lang.Override
        public LoggingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceStub(channel, callOptions);
        }
      };
    return LoggingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LoggingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceBlockingStub>() {
        @java.lang.Override
        public LoggingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceBlockingStub(channel, callOptions);
        }
      };
    return LoggingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LoggingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoggingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoggingServiceFutureStub>() {
        @java.lang.Override
        public LoggingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoggingServiceFutureStub(channel, callOptions);
        }
      };
    return LoggingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getLogs(com.kodypay.grpc.utils.v1.GetLogsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLogsMethod(), responseObserver);
    }

    /**
     */
    default void getLogsStream(com.kodypay.grpc.utils.v1.GetLogsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLogsStreamMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LoggingService.
   */
  public static abstract class LoggingServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LoggingServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LoggingService.
   */
  public static final class LoggingServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LoggingServiceStub> {
    private LoggingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceStub(channel, callOptions);
    }

    /**
     */
    public void getLogs(com.kodypay.grpc.utils.v1.GetLogsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLogsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getLogsStream(com.kodypay.grpc.utils.v1.GetLogsRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getGetLogsStreamMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LoggingService.
   */
  public static final class LoggingServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LoggingServiceBlockingStub> {
    private LoggingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.kodypay.grpc.utils.v1.GetLogsResponse getLogs(com.kodypay.grpc.utils.v1.GetLogsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLogsMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.kodypay.grpc.utils.v1.GetLogsResponse> getLogsStream(
        com.kodypay.grpc.utils.v1.GetLogsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getGetLogsStreamMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LoggingService.
   */
  public static final class LoggingServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LoggingServiceFutureStub> {
    private LoggingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoggingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoggingServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.utils.v1.GetLogsResponse> getLogs(
        com.kodypay.grpc.utils.v1.GetLogsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLogsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LOGS = 0;
  private static final int METHODID_GET_LOGS_STREAM = 1;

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
        case METHODID_GET_LOGS:
          serviceImpl.getLogs((com.kodypay.grpc.utils.v1.GetLogsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse>) responseObserver);
          break;
        case METHODID_GET_LOGS_STREAM:
          serviceImpl.getLogsStream((com.kodypay.grpc.utils.v1.GetLogsRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.utils.v1.GetLogsResponse>) responseObserver);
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
          getGetLogsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.utils.v1.GetLogsRequest,
              com.kodypay.grpc.utils.v1.GetLogsResponse>(
                service, METHODID_GET_LOGS)))
        .addMethod(
          getGetLogsStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.kodypay.grpc.utils.v1.GetLogsRequest,
              com.kodypay.grpc.utils.v1.GetLogsResponse>(
                service, METHODID_GET_LOGS_STREAM)))
        .build();
  }

  private static abstract class LoggingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LoggingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.utils.v1.LoggingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LoggingService");
    }
  }

  private static final class LoggingServiceFileDescriptorSupplier
      extends LoggingServiceBaseDescriptorSupplier {
    LoggingServiceFileDescriptorSupplier() {}
  }

  private static final class LoggingServiceMethodDescriptorSupplier
      extends LoggingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    LoggingServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (LoggingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LoggingServiceFileDescriptorSupplier())
              .addMethod(getGetLogsMethod())
              .addMethod(getGetLogsStreamMethod())
              .build();
        }
      }
    }
    return result;
  }
}
