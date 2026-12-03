<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Ordering\V1;

/**
 */
class InventoryServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * Retrieve full inventory or items filtered by category
     * @param \Com\Kodypay\Grpc\Ordering\V1\GetInventoryRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetInventory(\Com\Kodypay\Grpc\Ordering\V1\GetInventoryRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.InventoryService/GetInventory',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\GetInventoryResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Retrieve all categories for a store
     * @param \Com\Kodypay\Grpc\Ordering\V1\GetCategoriesRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetCategories(\Com\Kodypay\Grpc\Ordering\V1\GetCategoriesRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ordering.v1.InventoryService/GetCategories',
        $argument,
        ['\Com\Kodypay\Grpc\Ordering\V1\GetCategoriesResponse', 'decode'],
        $metadata, $options);
    }

}
