<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Utils\V1;

/**
 */
class LoggingServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * @param \Com\Kodypay\Grpc\Utils\V1\GetLogsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetLogs(\Com\Kodypay\Grpc\Utils\V1\GetLogsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.utils.v1.LoggingService/GetLogs',
        $argument,
        ['\Com\Kodypay\Grpc\Utils\V1\GetLogsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Utils\V1\GetLogsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function GetLogsStream(\Com\Kodypay\Grpc\Utils\V1\GetLogsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.utils.v1.LoggingService/GetLogsStream',
        $argument,
        ['\Com\Kodypay\Grpc\Utils\V1\GetLogsResponse', 'decode'],
        $metadata, $options);
    }

}
