package com.kodypay.grpc.pay.v1

import com.kodypay.grpc.pay.v1.KodyTerminalTokenServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.pay.v1.KodyTerminalTokenService.
 */
public object KodyTerminalTokenServiceGrpcKt {
  public const val SERVICE_NAME: String = KodyTerminalTokenServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val createCardTokenMethod: MethodDescriptor<CreateCardTokenRequest, TokenDetailsResponse>
    @JvmStatic
    get() = KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod()

  public val getCardTokenMethod: MethodDescriptor<GetCardTokenRequest, TokenDetailsResponse>
    @JvmStatic
    get() = KodyTerminalTokenServiceGrpc.getGetCardTokenMethod()

  public val payWithCardTokenMethod: MethodDescriptor<PayWithCardTokenRequest, TokenPaymentResponse>
    @JvmStatic
    get() = KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod()

  public val getTokenPaymentMethod: MethodDescriptor<GetTokenPaymentRequest, TokenPaymentResponse>
    @JvmStatic
    get() = KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.pay.v1.KodyTerminalTokenService service as
   * suspending coroutines.
   */
  @StubFor(KodyTerminalTokenServiceGrpc::class)
  public class KodyTerminalTokenServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<KodyTerminalTokenServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions):
        KodyTerminalTokenServiceCoroutineStub = KodyTerminalTokenServiceCoroutineStub(channel,
        callOptions)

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
    public fun createCardToken(request: CreateCardTokenRequest, headers: Metadata = Metadata()):
        Flow<TokenDetailsResponse> = serverStreamingRpc(
      channel,
      KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod(),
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
        TokenDetailsResponse = unaryRpc(
      channel,
      KodyTerminalTokenServiceGrpc.getGetCardTokenMethod(),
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
        Metadata()): TokenPaymentResponse = unaryRpc(
      channel,
      KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod(),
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
    public suspend fun getTokenPayment(request: GetTokenPaymentRequest, headers: Metadata =
        Metadata()): TokenPaymentResponse = unaryRpc(
      channel,
      KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.pay.v1.KodyTerminalTokenService service based
   * on Kotlin coroutines.
   */
  public abstract class KodyTerminalTokenServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.pay.v1.KodyTerminalTokenService.CreateCardToken.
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
    public open fun createCardToken(request: CreateCardTokenRequest): Flow<TokenDetailsResponse> =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyTerminalTokenService.CreateCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.pay.v1.KodyTerminalTokenService.GetCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getCardToken(request: GetCardTokenRequest): TokenDetailsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyTerminalTokenService.GetCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.pay.v1.KodyTerminalTokenService.PayWithCardToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun payWithCardToken(request: PayWithCardTokenRequest): TokenPaymentResponse
        = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyTerminalTokenService.PayWithCardToken is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.pay.v1.KodyTerminalTokenService.GetTokenPayment.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getTokenPayment(request: GetTokenPaymentRequest): TokenPaymentResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pay.v1.KodyTerminalTokenService.GetTokenPayment is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyTerminalTokenServiceGrpc.getCreateCardTokenMethod(),
      implementation = ::createCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyTerminalTokenServiceGrpc.getGetCardTokenMethod(),
      implementation = ::getCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyTerminalTokenServiceGrpc.getPayWithCardTokenMethod(),
      implementation = ::payWithCardToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyTerminalTokenServiceGrpc.getGetTokenPaymentMethod(),
      implementation = ::getTokenPayment
    )).build()
  }
}
