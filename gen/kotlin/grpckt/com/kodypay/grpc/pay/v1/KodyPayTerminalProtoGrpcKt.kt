package com.kodypay.grpc.pay.v1

import com.kodypay.grpc.pay.v1.KodyPayTerminalServiceGrpc.getServiceDescriptor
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
import io.grpc.kotlin.ClientCalls.serverStreamingRpc
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.serverStreamingServerMethodDefinition
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic
import kotlinx.coroutines.flow.Flow

/**
 * Holder for Kotlin coroutine-based client and server APIs for
 * com.kodypay.grpc.pay.v1.KodyPayTerminalService.
 */
public object KodyPayTerminalServiceGrpcKt {
  public const val SERVICE_NAME: String = KodyPayTerminalServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val terminalsMethod: MethodDescriptor<TerminalsRequest, TerminalsResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getTerminalsMethod()

  public val payMethod: MethodDescriptor<PayRequest, PayResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getPayMethod()

  public val cancelMethod: MethodDescriptor<CancelRequest, CancelResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getCancelMethod()

  public val paymentDetailsMethod: MethodDescriptor<PaymentDetailsRequest, PayResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getPaymentDetailsMethod()

  public val refundMethod: MethodDescriptor<RefundRequest, RefundResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getRefundMethod()

  public val voidMethod: MethodDescriptor<VoidPaymentRequest, VoidPaymentResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getVoidMethod()

  public val closeBatchMethod: MethodDescriptor<CloseBatchRequest, CloseBatchResponse>
    @JvmStatic
    get() = KodyPayTerminalServiceGrpc.getCloseBatchMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.pay.v1.KodyPayTerminalService service as
   * suspending coroutines.
   */
  @StubFor(KodyPayTerminalServiceGrpc::class)
  public class KodyPayTerminalServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<KodyPayTerminalServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions):
        KodyPayTerminalServiceCoroutineStub = KodyPayTerminalServiceCoroutineStub(channel,
        callOptions)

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
    public suspend fun terminals(request: TerminalsRequest, headers: Metadata = Metadata()):
        TerminalsResponse = unaryRpc(
      channel,
      KodyPayTerminalServiceGrpc.getTerminalsMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Returns a [Flow] that, when collected, executes this RPC and emits responses from the
     * server as they arrive.  That flow finishes normally if the server closes its response with
     * [`Status.OK`][io.grpc.Status], and fails by throwing a [StatusException] otherwise.  If
     * collecting the flow downstream fails exceptionally (including via cancellation), the RPC
     * is cancelled with that exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return A flow that, when collected, emits the responses from the server.
     */
    public fun pay(request: PayRequest, headers: Metadata = Metadata()): Flow<PayResponse> =
        serverStreamingRpc(
      channel,
      KodyPayTerminalServiceGrpc.getPayMethod(),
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
    public suspend fun cancel(request: CancelRequest, headers: Metadata = Metadata()):
        CancelResponse = unaryRpc(
      channel,
      KodyPayTerminalServiceGrpc.getCancelMethod(),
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
    public suspend fun paymentDetails(request: PaymentDetailsRequest, headers: Metadata =
        Metadata()): PayResponse = unaryRpc(
      channel,
      KodyPayTerminalServiceGrpc.getPaymentDetailsMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Returns a [Flow] that, when collected, executes this RPC and emits responses from the
     * server as they arrive.  That flow finishes normally if the server closes its response with
     * [`Status.OK`][io.grpc.Status], and fails by throwing a [StatusException] otherwise.  If
     * collecting the flow downstream fails exceptionally (including via cancellation), the RPC
     * is cancelled with that exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return A flow that, when collected, emits the responses from the server.
     */
    public fun refund(request: RefundRequest, headers: Metadata = Metadata()): Flow<RefundResponse>
        = serverStreamingRpc(
      channel,
      KodyPayTerminalServiceGrpc.getRefundMethod(),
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
    public suspend fun void(request: VoidPaymentRequest, headers: Metadata = Metadata()):
        VoidPaymentResponse = unaryRpc(
      channel,
      KodyPayTerminalServiceGrpc.getVoidMethod(),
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
    public suspend fun closeBatch(request: CloseBatchRequest, headers: Metadata = Metadata()):
        CloseBatchResponse = unaryRpc(
      channel,
      KodyPayTerminalServiceGrpc.getCloseBatchMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.pay.v1.KodyPayTerminalService service based on
   * Kotlin coroutines.
   */
  public abstract class KodyPayTerminalServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for com.kodypay.grpc.pay.v1.KodyPayTerminalService.Terminals.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun terminals(request: TerminalsRequest): TerminalsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.Terminals is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.pay.v1.KodyPayTerminalService.Pay.
     *
     * If creating or collecting the returned flow fails with a [StatusException], the RPC
     * will fail with the corresponding [io.grpc.Status].  If it fails with a
     * [java.util.concurrent.CancellationException], the RPC will fail with status
     * `Status.CANCELLED`.  If creating
     * or collecting the returned flow fails for any other reason, the RPC will fail with
     * `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open fun pay(request: PayRequest): Flow<PayResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.Pay is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.pay.v1.KodyPayTerminalService.Cancel.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun cancel(request: CancelRequest): CancelResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.Cancel is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.pay.v1.KodyPayTerminalService.PaymentDetails.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun paymentDetails(request: PaymentDetailsRequest): PayResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.PaymentDetails is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.pay.v1.KodyPayTerminalService.Refund.
     *
     * If creating or collecting the returned flow fails with a [StatusException], the RPC
     * will fail with the corresponding [io.grpc.Status].  If it fails with a
     * [java.util.concurrent.CancellationException], the RPC will fail with status
     * `Status.CANCELLED`.  If creating
     * or collecting the returned flow fails for any other reason, the RPC will fail with
     * `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open fun refund(request: RefundRequest): Flow<RefundResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.Refund is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.pay.v1.KodyPayTerminalService.Void.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun void(request: VoidPaymentRequest): VoidPaymentResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.Void is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.pay.v1.KodyPayTerminalService.CloseBatch.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun closeBatch(request: CloseBatchRequest): CloseBatchResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyPayTerminalService.CloseBatch is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getTerminalsMethod(),
      implementation = ::terminals
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getPayMethod(),
      implementation = ::pay
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getCancelMethod(),
      implementation = ::cancel
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getPaymentDetailsMethod(),
      implementation = ::paymentDetails
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getRefundMethod(),
      implementation = ::refund
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getVoidMethod(),
      implementation = ::void
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPayTerminalServiceGrpc.getCloseBatchMethod(),
      implementation = ::closeBatch
    )).build()
  }
}
