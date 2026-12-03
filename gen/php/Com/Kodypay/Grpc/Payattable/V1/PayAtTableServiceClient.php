<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Payattable\V1;

/**
 * Service definition for Pay@Table operations
 */
class PayAtTableServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * Find open checks based on search criteria (e.g., table number, check number)
     * @param \Com\Kodypay\Grpc\Payattable\V1\FindChecksRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function FindChecks(\Com\Kodypay\Grpc\Payattable\V1\FindChecksRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.payattable.v1.PayAtTableService/FindChecks',
        $argument,
        ['\Com\Kodypay\Grpc\Payattable\V1\FindChecksResponse', 'decode'],
        $metadata, $options);
    }

}
