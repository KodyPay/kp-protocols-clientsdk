<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Poc;

/**
 */
class PocServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * @param \Com\Kodypay\Grpc\Poc\ErrorCodePocRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function ErrorCodePoc(\Com\Kodypay\Grpc\Poc\ErrorCodePocRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.poc.PocService/ErrorCodePoc',
        $argument,
        ['\Com\Kodypay\Grpc\Poc\ErrorCodePocResponse', 'decode'],
        $metadata, $options);
    }

}
