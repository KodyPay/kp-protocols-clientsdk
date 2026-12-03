package com.kodypay.grpc.utils.v1

import com.kodypay.grpc.utils.v1.LoggingServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.utils.v1.LoggingService.
 */
public object LoggingServiceGrpcKt {
  public const val SERVICE_NAME: String = LoggingServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val getLogsMethod: MethodDescriptor<GetLogsRequest, GetLogsResponse>
    @JvmStatic
    get() = LoggingServiceGrpc.getGetLogsMethod()

  public val getLogsStreamMethod: MethodDescriptor<GetLogsRequest, GetLogsResponse>
    @JvmStatic
    get() = LoggingServiceGrpc.getGetLogsStreamMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.utils.v1.LoggingService service as suspending
   * coroutines.
   */
  @StubFor(LoggingServiceGrpc::class)
  public class LoggingServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<LoggingServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): LoggingServiceCoroutineStub =
        LoggingServiceCoroutineStub(channel, callOptions)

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
    public suspend fun getLogs(request: GetLogsRequest, headers: Metadata = Metadata()):
        GetLogsResponse = unaryRpc(
      channel,
      LoggingServiceGrpc.getGetLogsMethod(),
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
    public fun getLogsStream(request: GetLogsRequest, headers: Metadata = Metadata()):
        Flow<GetLogsResponse> = serverStreamingRpc(
      channel,
      LoggingServiceGrpc.getGetLogsStreamMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.utils.v1.LoggingService service based on Kotlin
   * coroutines.
   */
  public abstract class LoggingServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for com.kodypay.grpc.utils.v1.LoggingService.GetLogs.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getLogs(request: GetLogsRequest): GetLogsResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.utils.v1.LoggingService.GetLogs is unimplemented"))

    /**
     * Returns a [Flow] of responses to an RPC for
     * com.kodypay.grpc.utils.v1.LoggingService.GetLogsStream.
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
    public open fun getLogsStream(request: GetLogsRequest): Flow<GetLogsResponse> = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.utils.v1.LoggingService.GetLogsStream is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = LoggingServiceGrpc.getGetLogsMethod(),
      implementation = ::getLogs
    ))
      .addMethod(serverStreamingServerMethodDefinition(
      context = this.context,
      descriptor = LoggingServiceGrpc.getGetLogsStreamMethod(),
      implementation = ::getLogsStream
    )).build()
  }
}
