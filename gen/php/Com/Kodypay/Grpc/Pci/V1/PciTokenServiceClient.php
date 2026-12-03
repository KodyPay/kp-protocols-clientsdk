<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Pci\V1;

/**
 * All service requests require X-API-Key header with 'API Key' value.
 */
class PciTokenServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pci\V1\TokeniseCardRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function TokeniseCard(\Com\Kodypay\Grpc\Pci\V1\TokeniseCardRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pci.v1.PciTokenService/TokeniseCard',
        $argument,
        ['\Com\Kodypay\Grpc\Pci\V1\TokeniseCardResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pci\V1\DetokeniseCardRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function DetokeniseCard(\Com\Kodypay\Grpc\Pci\V1\DetokeniseCardRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pci.v1.PciTokenService/DetokeniseCard',
        $argument,
        ['\Com\Kodypay\Grpc\Pci\V1\DetokeniseCardResponse', 'decode'],
        $metadata, $options);
    }

}
