<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Ecom\V1;

/**
 * All service requests require X-API-Key header with 'API Key' value
 */
class KodyEcomPaymentsServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * Initiates a payment and returns a URL for the user to complete payment
     * @param \Com\Kodypay\Grpc\Ecom\V1\PaymentInitiationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function InitiatePayment(\Com\Kodypay\Grpc\Ecom\V1\PaymentInitiationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/InitiatePayment',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentInitiationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\PaymentInitiationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function InitiatePaymentStream(\Com\Kodypay\Grpc\Ecom\V1\PaymentInitiationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/InitiatePaymentStream',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function PaymentDetails(\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/PaymentDetails',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function PaymentDetailsStream(\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/PaymentDetailsStream',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\GetPaymentsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetPayments(\Com\Kodypay\Grpc\Ecom\V1\GetPaymentsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/GetPayments',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\GetPaymentsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Transaction-level Sales reporting data for one store: the same rows, and the same value in
     * every field, as Kody Universe > Sales > Transactions > Download.
     *
     * Reports one calendar day, evaluated in the store's own timezone. Any day can be asked for,
     * including today and dates arbitrarily far back; a day with no transactions comes back empty.
     * Paging runs within the day that was selected and never reaches outside it.
     * @param \Com\Kodypay\Grpc\Ecom\V1\GetPaymentTransactionListRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetPaymentTransactionList(\Com\Kodypay\Grpc\Ecom\V1\GetPaymentTransactionListRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/GetPaymentTransactionList',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\GetPaymentTransactionListResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\RefundRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function Refund(\Com\Kodypay\Grpc\Ecom\V1\RefundRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/Refund',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\RefundResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\CreateTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function CreateCardToken(\Com\Kodypay\Grpc\Ecom\V1\CreateTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/CreateCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\CreateTokenResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\GetCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetCardToken(\Com\Kodypay\Grpc\Ecom\V1\GetCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/GetCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\GetCardTokenResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\DeleteCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function DeleteCardToken(\Com\Kodypay\Grpc\Ecom\V1\DeleteCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/DeleteCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\DeleteCardTokenResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\GetCardTokensRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetCardTokens(\Com\Kodypay\Grpc\Ecom\V1\GetCardTokensRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/GetCardTokens',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\GetCardTokensResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\PayWithCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function PayWithCardToken(\Com\Kodypay\Grpc\Ecom\V1\PayWithCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/PayWithCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * @param \Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetTokenPaymentDetails(\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.ecom.v1.KodyEcomPaymentsService/GetTokenPaymentDetails',
        $argument,
        ['\Com\Kodypay\Grpc\Ecom\V1\PaymentDetailsResponse', 'decode'],
        $metadata, $options);
    }

}
