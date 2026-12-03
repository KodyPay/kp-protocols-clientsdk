package com.kodypay.grpc.ordering.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Service definition for managing Ordering orders.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: com/kodypay/grpc/ordering/v1/order.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OrderServiceGrpc {

  private OrderServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.kodypay.grpc.ordering.v1.OrderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.GetOrdersRequest,
      com.kodypay.grpc.ordering.v1.GetOrdersResponse> getGetOrdersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOrders",
      requestType = com.kodypay.grpc.ordering.v1.GetOrdersRequest.class,
      responseType = com.kodypay.grpc.ordering.v1.GetOrdersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.GetOrdersRequest,
      com.kodypay.grpc.ordering.v1.GetOrdersResponse> getGetOrdersMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.GetOrdersRequest, com.kodypay.grpc.ordering.v1.GetOrdersResponse> getGetOrdersMethod;
    if ((getGetOrdersMethod = OrderServiceGrpc.getGetOrdersMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetOrdersMethod = OrderServiceGrpc.getGetOrdersMethod) == null) {
          OrderServiceGrpc.getGetOrdersMethod = getGetOrdersMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ordering.v1.GetOrdersRequest, com.kodypay.grpc.ordering.v1.GetOrdersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOrders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.GetOrdersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.GetOrdersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("GetOrders"))
              .build();
        }
      }
    }
    return getGetOrdersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest,
      com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> getUpdateOrderStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateOrderStatus",
      requestType = com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest.class,
      responseType = com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest,
      com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> getUpdateOrderStatusMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest, com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> getUpdateOrderStatusMethod;
    if ((getUpdateOrderStatusMethod = OrderServiceGrpc.getUpdateOrderStatusMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getUpdateOrderStatusMethod = OrderServiceGrpc.getUpdateOrderStatusMethod) == null) {
          OrderServiceGrpc.getUpdateOrderStatusMethod = getUpdateOrderStatusMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest, com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateOrderStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("UpdateOrderStatus"))
              .build();
        }
      }
    }
    return getUpdateOrderStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundItemRequest,
      com.kodypay.grpc.ordering.v1.RefundItemResponse> getRefundItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundItem",
      requestType = com.kodypay.grpc.ordering.v1.RefundItemRequest.class,
      responseType = com.kodypay.grpc.ordering.v1.RefundItemResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundItemRequest,
      com.kodypay.grpc.ordering.v1.RefundItemResponse> getRefundItemMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundItemRequest, com.kodypay.grpc.ordering.v1.RefundItemResponse> getRefundItemMethod;
    if ((getRefundItemMethod = OrderServiceGrpc.getRefundItemMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getRefundItemMethod = OrderServiceGrpc.getRefundItemMethod) == null) {
          OrderServiceGrpc.getRefundItemMethod = getRefundItemMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ordering.v1.RefundItemRequest, com.kodypay.grpc.ordering.v1.RefundItemResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.RefundItemRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.RefundItemResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("RefundItem"))
              .build();
        }
      }
    }
    return getRefundItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundOrderRequest,
      com.kodypay.grpc.ordering.v1.RefundOrderResponse> getRefundOrderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundOrder",
      requestType = com.kodypay.grpc.ordering.v1.RefundOrderRequest.class,
      responseType = com.kodypay.grpc.ordering.v1.RefundOrderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundOrderRequest,
      com.kodypay.grpc.ordering.v1.RefundOrderResponse> getRefundOrderMethod() {
    io.grpc.MethodDescriptor<com.kodypay.grpc.ordering.v1.RefundOrderRequest, com.kodypay.grpc.ordering.v1.RefundOrderResponse> getRefundOrderMethod;
    if ((getRefundOrderMethod = OrderServiceGrpc.getRefundOrderMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getRefundOrderMethod = OrderServiceGrpc.getRefundOrderMethod) == null) {
          OrderServiceGrpc.getRefundOrderMethod = getRefundOrderMethod =
              io.grpc.MethodDescriptor.<com.kodypay.grpc.ordering.v1.RefundOrderRequest, com.kodypay.grpc.ordering.v1.RefundOrderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundOrder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.RefundOrderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.kodypay.grpc.ordering.v1.RefundOrderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("RefundOrder"))
              .build();
        }
      }
    }
    return getRefundOrderMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OrderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceStub>() {
        @java.lang.Override
        public OrderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceStub(channel, callOptions);
        }
      };
    return OrderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OrderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceBlockingStub>() {
        @java.lang.Override
        public OrderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceBlockingStub(channel, callOptions);
        }
      };
    return OrderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OrderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceFutureStub>() {
        @java.lang.Override
        public OrderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceFutureStub(channel, callOptions);
        }
      };
    return OrderServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Service definition for managing Ordering orders.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * RPC to retrieve orders based on filter criteria.
     * </pre>
     */
    default void getOrders(com.kodypay.grpc.ordering.v1.GetOrdersRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.GetOrdersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOrdersMethod(), responseObserver);
    }

    /**
     */
    default void updateOrderStatus(com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateOrderStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * RPC to refund a specific item in an order.
     * </pre>
     */
    default void refundItem(com.kodypay.grpc.ordering.v1.RefundItemRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundItemResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * RPC to refund an entire order.
     * </pre>
     */
    default void refundOrder(com.kodypay.grpc.ordering.v1.RefundOrderRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundOrderResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundOrderMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service OrderService.
   * <pre>
   * Service definition for managing Ordering orders.
   * </pre>
   */
  public static abstract class OrderServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return OrderServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service OrderService.
   * <pre>
   * Service definition for managing Ordering orders.
   * </pre>
   */
  public static final class OrderServiceStub
      extends io.grpc.stub.AbstractAsyncStub<OrderServiceStub> {
    private OrderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * RPC to retrieve orders based on filter criteria.
     * </pre>
     */
    public void getOrders(com.kodypay.grpc.ordering.v1.GetOrdersRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.GetOrdersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOrdersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateOrderStatus(com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateOrderStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RPC to refund a specific item in an order.
     * </pre>
     */
    public void refundItem(com.kodypay.grpc.ordering.v1.RefundItemRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundItemResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RPC to refund an entire order.
     * </pre>
     */
    public void refundOrder(com.kodypay.grpc.ordering.v1.RefundOrderRequest request,
        io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundOrderResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundOrderMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service OrderService.
   * <pre>
   * Service definition for managing Ordering orders.
   * </pre>
   */
  public static final class OrderServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<OrderServiceBlockingStub> {
    private OrderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * RPC to retrieve orders based on filter criteria.
     * </pre>
     */
    public com.kodypay.grpc.ordering.v1.GetOrdersResponse getOrders(com.kodypay.grpc.ordering.v1.GetOrdersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOrdersMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse updateOrderStatus(com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateOrderStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RPC to refund a specific item in an order.
     * </pre>
     */
    public com.kodypay.grpc.ordering.v1.RefundItemResponse refundItem(com.kodypay.grpc.ordering.v1.RefundItemRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RPC to refund an entire order.
     * </pre>
     */
    public com.kodypay.grpc.ordering.v1.RefundOrderResponse refundOrder(com.kodypay.grpc.ordering.v1.RefundOrderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundOrderMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service OrderService.
   * <pre>
   * Service definition for managing Ordering orders.
   * </pre>
   */
  public static final class OrderServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<OrderServiceFutureStub> {
    private OrderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * RPC to retrieve orders based on filter criteria.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ordering.v1.GetOrdersResponse> getOrders(
        com.kodypay.grpc.ordering.v1.GetOrdersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOrdersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse> updateOrderStatus(
        com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateOrderStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RPC to refund a specific item in an order.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ordering.v1.RefundItemResponse> refundItem(
        com.kodypay.grpc.ordering.v1.RefundItemRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RPC to refund an entire order.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.kodypay.grpc.ordering.v1.RefundOrderResponse> refundOrder(
        com.kodypay.grpc.ordering.v1.RefundOrderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundOrderMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ORDERS = 0;
  private static final int METHODID_UPDATE_ORDER_STATUS = 1;
  private static final int METHODID_REFUND_ITEM = 2;
  private static final int METHODID_REFUND_ORDER = 3;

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
        case METHODID_GET_ORDERS:
          serviceImpl.getOrders((com.kodypay.grpc.ordering.v1.GetOrdersRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.GetOrdersResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ORDER_STATUS:
          serviceImpl.updateOrderStatus((com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse>) responseObserver);
          break;
        case METHODID_REFUND_ITEM:
          serviceImpl.refundItem((com.kodypay.grpc.ordering.v1.RefundItemRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundItemResponse>) responseObserver);
          break;
        case METHODID_REFUND_ORDER:
          serviceImpl.refundOrder((com.kodypay.grpc.ordering.v1.RefundOrderRequest) request,
              (io.grpc.stub.StreamObserver<com.kodypay.grpc.ordering.v1.RefundOrderResponse>) responseObserver);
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
          getGetOrdersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ordering.v1.GetOrdersRequest,
              com.kodypay.grpc.ordering.v1.GetOrdersResponse>(
                service, METHODID_GET_ORDERS)))
        .addMethod(
          getUpdateOrderStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ordering.v1.UpdateOrderStatusRequest,
              com.kodypay.grpc.ordering.v1.UpdateOrderStatusResponse>(
                service, METHODID_UPDATE_ORDER_STATUS)))
        .addMethod(
          getRefundItemMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ordering.v1.RefundItemRequest,
              com.kodypay.grpc.ordering.v1.RefundItemResponse>(
                service, METHODID_REFUND_ITEM)))
        .addMethod(
          getRefundOrderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.kodypay.grpc.ordering.v1.RefundOrderRequest,
              com.kodypay.grpc.ordering.v1.RefundOrderResponse>(
                service, METHODID_REFUND_ORDER)))
        .build();
  }

  private static abstract class OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OrderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.kodypay.grpc.ordering.v1.OrderProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OrderService");
    }
  }

  private static final class OrderServiceFileDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier {
    OrderServiceFileDescriptorSupplier() {}
  }

  private static final class OrderServiceMethodDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    OrderServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (OrderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OrderServiceFileDescriptorSupplier())
              .addMethod(getGetOrdersMethod())
              .addMethod(getUpdateOrderStatusMethod())
              .addMethod(getRefundItemMethod())
              .addMethod(getRefundOrderMethod())
              .build();
        }
      }
    }
    return result;
  }
}
