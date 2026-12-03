package com.kodypay.grpc.ecom.v1

import com.kodypay.grpc.ecom.v1.KodyEcomPaymentsServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.
 */
public object KodyEcomPaymentsServiceGrpcKt {
  public const val SERVICE_NAME: String = KodyEcomPaymentsServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val initiatePaymentMethod:
      MethodDescriptor<PaymentInitiationRequest, PaymentInitiationResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod()

  public val initiatePaymentStreamMethod:
      MethodDescriptor<PaymentInitiationRequest, PaymentDetailsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod()

  public val paymentDetailsMethod: MethodDescriptor<PaymentDetailsRequest, PaymentDetailsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod()

  public val paymentDetailsStreamMethod:
      MethodDescriptor<PaymentDetailsRequest, PaymentDetailsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod()

  public val getPaymentsMethod: MethodDescriptor<GetPaymentsRequest, GetPaymentsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod()

  public val getPaymentTransactionListMethod:
      MethodDescriptor<GetPaymentTransactionListRequest, GetPaymentTransactionListResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod()

  public val refundMethod: MethodDescriptor<RefundRequest, RefundResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getRefundMethod()

  public val createCardTokenMethod: MethodDescriptor<CreateTokenRequest, CreateTokenResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod()

  public val getCardTokenMethod: MethodDescriptor<GetCardTokenRequest, GetCardTokenResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod()

  public val deleteCardTokenMethod:
      MethodDescriptor<DeleteCardTokenRequest, DeleteCardTokenResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod()

  public val getCardTokensMethod: MethodDescriptor<GetCardTokensRequest, GetCardTokensResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod()

  public val payWithCardTokenMethod:
      MethodDescriptor<PayWithCardTokenRequest, PaymentDetailsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod()

  public val getTokenPaymentDetailsMethod:
      MethodDescriptor<PaymentDetailsRequest, PaymentDetailsResponse>
    @JvmStatic
    get() = KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService service as
   * suspending coroutines.
   */
  @StubFor(KodyEcomPaymentsServiceGrpc::class)
  public class KodyEcomPaymentsServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<KodyEcomPaymentsServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions):
        KodyEcomPaymentsServiceCoroutineStub = KodyEcomPaymentsServiceCoroutineStub(channel,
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
    public suspend fun initiatePayment(request: PaymentInitiationRequest, headers: Metadata =
        Metadata()): PaymentInitiationResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod(),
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
    public fun initiatePaymentStream(request: PaymentInitiationRequest, headers: Metadata =
        Metadata()): Flow<PaymentDetailsResponse> = serverStreamingRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod(),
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
        Metadata()): PaymentDetailsResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod(),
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
    public fun paymentDetailsStream(request: PaymentDetailsRequest, headers: Metadata = Metadata()):
        Flow<PaymentDetailsResponse> = serverStreamingRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod(),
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
    public suspend fun getPayments(request: GetPaymentsRequest, headers: Metadata = Metadata()):
        GetPaymentsResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod(),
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
    public suspend fun getPaymentTransactionList(request: GetPaymentTransactionListRequest,
        headers: Metadata = Metadata()): GetPaymentTransactionListResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod(),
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
      KodyEcomPaymentsServiceGrpc.getRefundMethod(),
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
    public suspend fun createCardToken(request: CreateTokenRequest, headers: Metadata = Metadata()):
        CreateTokenResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod(),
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
    public suspend fun getCardToken(request: GetCardTokenRequest, headers: Metadata = Metadata()):
        GetCardTokenResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod(),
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
    public suspend fun deleteCardToken(request: DeleteCardTokenRequest, headers: Metadata =
        Metadata()): DeleteCardTokenResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod(),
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
    public suspend fun getCardTokens(request: GetCardTokensRequest, headers: Metadata = Metadata()):
        GetCardTokensResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod(),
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
    public suspend fun payWithCardToken(request: PayWithCardTokenRequest, headers: Metadata =
        Metadata()): PaymentDetailsResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod(),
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
    public suspend fun getTokenPaymentDetails(request: PaymentDetailsRequest, headers: Metadata =
        Metadata()): PaymentDetailsResponse = unaryRpc(
      channel,
      KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService service based
   * on Kotlin coroutines.
   */
  public abstract class KodyEcomPaymentsServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.InitiatePayment.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun initiatePayment(request: PaymentInitiationRequest):
        PaymentInitiationResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.InitiatePayment is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.InitiatePaymentStream.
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
    public open fun initiatePaymentStream(request: PaymentInitiationRequest):
        Flow<PaymentDetailsResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.InitiatePaymentStream is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PaymentDetails.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun paymentDetails(request: PaymentDetailsRequest): PaymentDetailsResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PaymentDetails is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PaymentDetailsStream.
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
    public open fun paymentDetailsStream(request: PaymentDetailsRequest):
        Flow<PaymentDetailsResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PaymentDetailsStream is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetPayments.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPayments(request: GetPaymentsRequest): GetPaymentsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetPayments is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetPaymentTransactionList.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPaymentTransactionList(request: GetPaymentTransactionListRequest):
        GetPaymentTransactionListResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetPaymentTransactionList is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.Refund.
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
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.Refund is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.CreateCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createCardToken(request: CreateTokenRequest): CreateTokenResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.CreateCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getCardToken(request: GetCardTokenRequest): GetCardTokenResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.DeleteCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteCardToken(request: DeleteCardTokenRequest):
        DeleteCardTokenResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.DeleteCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetCardTokens.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getCardTokens(request: GetCardTokensRequest): GetCardTokensResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetCardTokens is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PayWithCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun payWithCardToken(request: PayWithCardTokenRequest):
        PaymentDetailsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.PayWithCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetTokenPaymentDetails.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getTokenPaymentDetails(request: PaymentDetailsRequest):
        PaymentDetailsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService.GetTokenPaymentDetails is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getInitiatePaymentMethod(),
      implementation = ::initiatePayment
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getInitiatePaymentStreamMethod(),
      implementation = ::initiatePaymentStream
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getPaymentDetailsMethod(),
      implementation = ::paymentDetails
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getPaymentDetailsStreamMethod(),
      implementation = ::paymentDetailsStream
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getGetPaymentsMethod(),
      implementation = ::getPayments
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getGetPaymentTransactionListMethod(),
      implementation = ::getPaymentTransactionList
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getRefundMethod(),
      implementation = ::refund
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getCreateCardTokenMethod(),
      implementation = ::createCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getGetCardTokenMethod(),
      implementation = ::getCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getDeleteCardTokenMethod(),
      implementation = ::deleteCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getGetCardTokensMethod(),
      implementation = ::getCardTokens
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getPayWithCardTokenMethod(),
      implementation = ::payWithCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyEcomPaymentsServiceGrpc.getGetTokenPaymentDetailsMethod(),
      implementation = ::getTokenPaymentDetails
    )).build()
  }
}
