package com.kodypay.grpc.preauth.v1

import com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.
 */
public object KodyPreAuthTerminalServiceGrpcKt {
  public const val SERVICE_NAME: String = KodyPreAuthTerminalServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val preAuthoriseMethod: MethodDescriptor<PreAuthorisationRequest, PreAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod()

  public val preAuthoriseWithCardTokenMethod:
      MethodDescriptor<PreAuthoriseWithCardTokenRequest, PreAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod()

  public val topUpAuthorisationMethod:
      MethodDescriptor<TopUpAuthorisationRequest, TopUpAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod()

  public val captureAuthorisationMethod:
      MethodDescriptor<CaptureAuthorisationRequest, CaptureAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod()

  public val releaseAuthorisationMethod:
      MethodDescriptor<ReleaseAuthorisationRequest, ReleaseAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod()

  public val getPreAuthorisationMethod:
      MethodDescriptor<GetPreAuthorisationRequest, GetPreAuthorisationResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod()

  public val refundCaptureMethod: MethodDescriptor<RefundCaptureRequest, RefundCaptureResponse>
    @JvmStatic
    get() = KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService service
   * as suspending coroutines.
   */
  @StubFor(KodyPreAuthTerminalServiceGrpc::class)
  public class KodyPreAuthTerminalServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<KodyPreAuthTerminalServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions):
        KodyPreAuthTerminalServiceCoroutineStub = KodyPreAuthTerminalServiceCoroutineStub(channel,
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
    public fun preAuthorise(request: PreAuthorisationRequest, headers: Metadata = Metadata()):
        Flow<PreAuthorisationResponse> = serverStreamingRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod(),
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
    public fun preAuthoriseWithCardToken(request: PreAuthoriseWithCardTokenRequest,
        headers: Metadata = Metadata()): Flow<PreAuthorisationResponse> = serverStreamingRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod(),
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
    public fun topUpAuthorisation(request: TopUpAuthorisationRequest, headers: Metadata =
        Metadata()): Flow<TopUpAuthorisationResponse> = serverStreamingRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod(),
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
    public suspend fun captureAuthorisation(request: CaptureAuthorisationRequest, headers: Metadata
        = Metadata()): CaptureAuthorisationResponse = unaryRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod(),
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
    public suspend fun releaseAuthorisation(request: ReleaseAuthorisationRequest, headers: Metadata
        = Metadata()): ReleaseAuthorisationResponse = unaryRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod(),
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
    public suspend fun getPreAuthorisation(request: GetPreAuthorisationRequest, headers: Metadata =
        Metadata()): GetPreAuthorisationResponse = unaryRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod(),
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
    public suspend fun refundCapture(request: RefundCaptureRequest, headers: Metadata = Metadata()):
        RefundCaptureResponse = unaryRpc(
      channel,
      KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService service
   * based on Kotlin coroutines.
   */
  public abstract class KodyPreAuthTerminalServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.PreAuthorise.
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
    public open fun preAuthorise(request: PreAuthorisationRequest): Flow<PreAuthorisationResponse> =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.PreAuthorise is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.PreAuthoriseWithCardToken.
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
    public open fun preAuthoriseWithCardToken(request: PreAuthoriseWithCardTokenRequest):
        Flow<PreAuthorisationResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.PreAuthoriseWithCardToken is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.TopUpAuthorisation.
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
    public open fun topUpAuthorisation(request: TopUpAuthorisationRequest):
        Flow<TopUpAuthorisationResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.TopUpAuthorisation is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.CaptureAuthorisation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun captureAuthorisation(request: CaptureAuthorisationRequest):
        CaptureAuthorisationResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.CaptureAuthorisation is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.ReleaseAuthorisation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun releaseAuthorisation(request: ReleaseAuthorisationRequest):
        ReleaseAuthorisationResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.ReleaseAuthorisation is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.GetPreAuthorisation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getPreAuthorisation(request: GetPreAuthorisationRequest):
        GetPreAuthorisationResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.GetPreAuthorisation is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.RefundCapture.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun refundCapture(request: RefundCaptureRequest): RefundCaptureResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService.RefundCapture is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseMethod(),
      implementation = ::preAuthorise
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getPreAuthoriseWithCardTokenMethod(),
      implementation = ::preAuthoriseWithCardToken
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getTopUpAuthorisationMethod(),
      implementation = ::topUpAuthorisation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getCaptureAuthorisationMethod(),
      implementation = ::captureAuthorisation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getReleaseAuthorisationMethod(),
      implementation = ::releaseAuthorisation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getGetPreAuthorisationMethod(),
      implementation = ::getPreAuthorisation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KodyPreAuthTerminalServiceGrpc.getRefundCaptureMethod(),
      implementation = ::refundCapture
    )).build()
  }
}
