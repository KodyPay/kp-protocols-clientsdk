<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Pay\V1;

/**
 */
class KodyPayTerminalServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\TerminalsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function Terminals(\Com\Kodypay\Grpc\Pay\V1\TerminalsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/Terminals',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\TerminalsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\PayRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function Pay(\Com\Kodypay\Grpc\Pay\V1\PayRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/Pay',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\PayResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\CancelRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function Cancel(\Com\Kodypay\Grpc\Pay\V1\CancelRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/Cancel',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\CancelResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\PaymentDetailsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function PaymentDetails(\Com\Kodypay\Grpc\Pay\V1\PaymentDetailsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/PaymentDetails',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\PayResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\RefundRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function Refund(\Com\Kodypay\Grpc\Pay\V1\RefundRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/Refund',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\RefundResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\VoidPaymentRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function Void(\Com\Kodypay\Grpc\Pay\V1\VoidPaymentRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/Void',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\VoidPaymentResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Pay\V1\CloseBatchRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function CloseBatch(\Com\Kodypay\Grpc\Pay\V1\CloseBatchRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.pay.v1.KodyPayTerminalService/CloseBatch',
        $argument,
        ['\Com\Kodypay\Grpc\Pay\V1\CloseBatchResponse', 'decode'],
        $metadata, $options);
    }

}
