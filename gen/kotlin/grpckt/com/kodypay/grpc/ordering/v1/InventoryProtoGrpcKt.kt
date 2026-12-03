package com.kodypay.grpc.ordering.v1

import com.kodypay.grpc.ordering.v1.InventoryServiceGrpc.getServiceDescriptor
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
 * com.kodypay.grpc.ordering.v1.InventoryService.
 */
public object InventoryServiceGrpcKt {
  public const val SERVICE_NAME: String = InventoryServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val getInventoryMethod: MethodDescriptor<GetInventoryRequest, GetInventoryResponse>
    @JvmStatic
    get() = InventoryServiceGrpc.getGetInventoryMethod()

  public val getCategoriesMethod: MethodDescriptor<GetCategoriesRequest, GetCategoriesResponse>
    @JvmStatic
    get() = InventoryServiceGrpc.getGetCategoriesMethod()

  /**
   * A stub for issuing RPCs to a(n) com.kodypay.grpc.ordering.v1.InventoryService service as
   * suspending coroutines.
   */
  @StubFor(InventoryServiceGrpc::class)
  public class InventoryServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<InventoryServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): InventoryServiceCoroutineStub =
        InventoryServiceCoroutineStub(channel, callOptions)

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
    public suspend fun getInventory(request: GetInventoryRequest, headers: Metadata = Metadata()):
        GetInventoryResponse = unaryRpc(
      channel,
      InventoryServiceGrpc.getGetInventoryMethod(),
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
    public suspend fun getCategories(request: GetCategoriesRequest, headers: Metadata = Metadata()):
        GetCategoriesResponse = unaryRpc(
      channel,
      InventoryServiceGrpc.getGetCategoriesMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the com.kodypay.grpc.ordering.v1.InventoryService service based on
   * Kotlin coroutines.
   */
  public abstract class InventoryServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ordering.v1.InventoryService.GetInventory.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getInventory(request: GetInventoryRequest): GetInventoryResponse = throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.InventoryService.GetInventory is unimplemented"))

    /**
     * Returns the response to an RPC for
     * com.kodypay.grpc.ordering.v1.InventoryService.GetCategories.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException],
     * the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getCategories(request: GetCategoriesRequest): GetCategoriesResponse =
        throw
        StatusException(UNIMPLEMENTED.withDescription("Method com.kodypay.grpc.ordering.v1.InventoryService.GetCategories is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = InventoryServiceGrpc.getGetInventoryMethod(),
      implementation = ::getInventory
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = InventoryServiceGrpc.getGetCategoriesMethod(),
      implementation = ::getCategories
    )).build()
  }
}
