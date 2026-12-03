package com.kodypay.grpc.pci.v1

import com.kodypay.grpc.pci.v1.PciTokenServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.pci.v1.PciTokenService.
 */
public object PciTokenServiceGrpcKt {
  public const val SERVICE_NAME: String = PciTokenServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val tokeniseCardMethod: MethodDescriptor<TokeniseCardRequest, TokeniseCardResponse>
    @JvmStatic
    get() = PciTokenServiceGrpc.getTokeniseCardMethod()

  public val detokeniseCardMethod: MethodDescriptor<DetokeniseCardRequest, DetokeniseCardResponse>
    @JvmStatic
    get() = PciTokenServiceGrpc.getDetokeniseCardMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.pci.v1.PciTokenService service as suspending
   * coroutines.
   */
  @StubFor(PciTokenServiceGrpc::class)
  public class PciTokenServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<PciTokenServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): PciTokenServiceCoroutineStub =
        PciTokenServiceCoroutineStub(channel, callOptions)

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
    public suspend fun tokeniseCard(request: TokeniseCardRequest, headers: Metadata = Metadata()):
        TokeniseCardResponse = unaryRpc(
      channel,
      PciTokenServiceGrpc.getTokeniseCardMethod(),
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
    public suspend fun detokeniseCard(request: DetokeniseCardRequest, headers: Metadata =
        Metadata()): DetokeniseCardResponse = unaryRpc(
      channel,
      PciTokenServiceGrpc.getDetokeniseCardMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.pci.v1.PciTokenService service based on Kotlin
   * coroutines.
   */
  public abstract class PciTokenServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for com.kodypay.grpc.pci.v1.PciTokenService.TokeniseCard.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun tokeniseCard(request: TokeniseCardRequest): TokeniseCardResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pci.v1.PciTokenService.TokeniseCard is unimplemented"))

    /**
     * Returns the response to an RPC for com.kodypay.grpc.pci.v1.PciTokenService.DetokeniseCard.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun detokeniseCard(request: DetokeniseCardRequest): DetokeniseCardResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.pci.v1.PciTokenService.DetokeniseCard is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PciTokenServiceGrpc.getTokeniseCardMethod(),
      implementation = ::tokeniseCard
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = PciTokenServiceGrpc.getDetokeniseCardMethod(),
      implementation = ::detokeniseCard
    )).build()
  }
}
