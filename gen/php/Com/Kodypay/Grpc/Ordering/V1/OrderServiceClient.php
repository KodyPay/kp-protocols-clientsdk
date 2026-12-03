<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Ordering\V1;

/**
 * Service definition for managing Ordering orders.
 */
class OrderServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * RPC to retrieve orders based on filter criteria.
     * @param \Com\Kodypay\Grpc\Ordering\V1\GetOrdersRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetOrders(\Com\Kodypay\Grpc\Ordering\V1\GetOrdersRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.OrderService/GetOrders',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\GetOrdersResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ordering\V1\UpdateOrderStatusRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function UpdateOrderStatus(\Com\Kodypay\Grpc\Ordering\V1\UpdateOrderStatusRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.OrderService/UpdateOrderStatus',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\UpdateOrderStatusResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * RPC to refund a specific item in an order.
     * @param \Com\Kodypay\Grpc\Ordering\V1\RefundItemRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function RefundItem(\Com\Kodypay\Grpc\Ordering\V1\RefundItemRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.OrderService/RefundItem',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\RefundItemResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * RPC to refund an entire order.
     * @param \Com\Kodypay\Grpc\Ordering\V1\RefundOrderRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function RefundOrder(\Com\Kodypay\Grpc\Ordering\V1\RefundOrderRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.OrderService/RefundOrder',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\RefundOrderResponse', 'decode'],
        $metadata, $options);
    }

}
