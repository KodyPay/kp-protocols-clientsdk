<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Pay\V1;

/**
 * All service requests require X-API-Key header with 'API Key' value
 */
class KodyTerminalTokenServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\CreateCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function CreateCardToken(\Com\Kodypay\Grpc\Pay\V1\CreateCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.pay.v1.KodyTerminalTokenService/CreateCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\TokenDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\GetCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetCardToken(\Com\Kodypay\Grpc\Pay\V1\GetCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyTerminalTokenService/GetCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\TokenDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\PayWithCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function PayWithCardToken(\Com\Kodypay\Grpc\Pay\V1\PayWithCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyTerminalTokenService/PayWithCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\TokenPaymentResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\GetTokenPaymentRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetTokenPayment(\Com\Kodypay\Grpc\Pay\V1\GetTokenPaymentRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyTerminalTokenService/GetTokenPayment',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\TokenPaymentResponse', 'decode'],
        $metadata, $options);
    }

}
