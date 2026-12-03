package com.kodypay.grpc.ordering.v1

import com.kodypay.grpc.ordering.v1.OrderServiceGrpc.getServiceDescriptor
import io.grpc.CallOptions
import io.grpc.CallOptions.DEFAULT
import io.grpc.Channel
import io.grpc.Metadata
import io.grpc.MethodDescriptor
import io.grpc.ServerServiceDefinition
import io.grpc.ServerServiceDefinition.builder
import io.grpc.ServiceDescriptor
import io.grpc.Status.UNIMPLEMENTED
import io.grpc.StatusException
import io.grpc.kotlin.AbstractCoroutineServerImpl
import io.grpc.kotlin.AbstractCoroutineStub
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic

/**
 * Holder for Kotlin coroutine-based client and server APIs for
 * com.kodypay.grpc.ordering.v1.OrderService.
 */
public object OrderServiceGrpcKt {
  public const val SERVICE_NAME: String = OrderServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val getOrdersMethod: MethodDescriptor<GetOrdersRequest, GetOrdersResponse>
    @JvmStatic
    get() = OrderServiceGrpc.getGetOrdersMethod()

  public val updateOrderStatusMethod:
      MethodDescriptor<UpdateOrderStatusRequest, UpdateOrderStatusResponse>
    @JvmStatic
    get() = OrderServiceGrpc.getUpdateOrderStatusMethod()

  public val refundItemMethod: MethodDescriptor<RefundItemRequest, RefundItemResponse>
    @JvmStatic
    get() = OrderServiceGrpc.getRefundItemMethod()

  public val refundOrderMethod: MethodDescriptor<RefundOrderRequest, RefundOrderResponse>
    @JvmStatic
    get() = OrderServiceGrpc.getRefundOrderMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.ordering.v1.OrderService service as suspending
   * coroutines.
   */
  @StubFor(OrderServiceGrpc::class)
  public class OrderServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<OrderServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): OrderServiceCoroutineStub =
        OrderServiceCoroutineStub(channel, callOptions)

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun getOrders(request: GetOrdersRequest, headers: Metadata = Metadata()):
        GetOrdersResponse = unaryRpc(
      channel,
      OrderServiceGrpc.getGetOrdersMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun updateOrderStatus(request: UpdateOrderStatusRequest, headers: Metadata =
        Metadata()): UpdateOrderStatusResponse = unaryRpc(
      channel,
      OrderServiceGrpc.getUpdateOrderStatusMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun refundItem(request: RefundItemRequest, headers: Metadata = Metadata()):
        RefundItemResponse = unaryRpc(
      channel,
      OrderServiceGrpc.getRefundItemMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a
     * corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun refundOrder(request: RefundOrderRequest, headers: Metadata = Metadata()):
        RefundOrderResponse = unaryRpc(
      channel,
      OrderServiceGrpc.getRefundOrderMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.ordering.v1.OrderService service based on
   * Kotlin coroutines.
   */
  public abstract class OrderServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for com.kodypay.grpc.ordering.v1.OrderService.GetOrders.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getOrders(request: GetOrdersRequest): GetOrdersResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.OrderService.GetOrders is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ordering.v1.OrderService.UpdateOrderStatus.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateOrderStatus(request: UpdateOrderStatusRequest):
        UpdateOrderStatusResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.OrderService.UpdateOrderStatus is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.ordering.v1.OrderService.RefundItem.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun refundItem(request: RefundItemRequest): RefundItemResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.OrderService.RefundItem is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.ordering.v1.OrderService.RefundOrder.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun refundOrder(request: RefundOrderRequest): RefundOrderResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.OrderService.RefundOrder is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = OrderServiceGrpc.getGetOrdersMethod(),
      implementation = ::getOrders
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = OrderServiceGrpc.getUpdateOrderStatusMethod(),
      implementation = ::updateOrderStatus
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = OrderServiceGrpc.getRefundItemMethod(),
      implementation = ::refundItem
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = OrderServiceGrpc.getRefundOrderMethod(),
      implementation = ::refundOrder
    )).build()
  }
}
