<?php
// GENERATED CODE -- DO NOT EDIT!

namespace Com\Kodypay\Grpc\Preauth\V1;

/**
 */
class KodyPreAuthTerminalServiceClient extends \Grpc\BaseStub {

    /**
     * @param string $hostname hostname
     * @param array $opts channel options
     * @param \Grpc\Channel $channel (optional) re-use channel object
     */
    public function __construct($hostname, $opts, $channel = null) {
        parent::__construct($hostname, $opts, $channel);
    }

    /**
     * Initiates a pre-authorisation on a specific payment terminal.
     * The terminal will then prompt the customer to present their card.
     * @param \Com\Kodypay\Grpc\Preauth\V1\PreAuthorisationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function PreAuthorise(\Com\Kodypay\Grpc\Preauth\V1\PreAuthorisationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/PreAuthorise',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\PreAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Initiates a pre-authorisation using a stored card token.
     * @param \Com\Kodypay\Grpc\Preauth\V1\PreAuthoriseWithCardTokenRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function PreAuthoriseWithCardToken(\Com\Kodypay\Grpc\Preauth\V1\PreAuthoriseWithCardTokenRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/PreAuthoriseWithCardToken',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\PreAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Increases the authorised amount on an existing pre-authorisation.
     * @param \Com\Kodypay\Grpc\Preauth\V1\TopUpAuthorisationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\ServerStreamingCall
     */
    public function TopUpAuthorisation(\Com\Kodypay\Grpc\Preauth\V1\TopUpAuthorisationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_serverStreamRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/TopUpAuthorisation',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\TopUpAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Captures the funds from an existing pre-authorisation to finalise a payment.
     * @param \Com\Kodypay\Grpc\Preauth\V1\CaptureAuthorisationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function CaptureAuthorisation(\Com\Kodypay\Grpc\Preauth\V1\CaptureAuthorisationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/CaptureAuthorisation',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\CaptureAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Releases the hold on funds from an existing pre-authorisation.
     * @param \Com\Kodypay\Grpc\Preauth\V1\ReleaseAuthorisationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function ReleaseAuthorisation(\Com\Kodypay\Grpc\Preauth\V1\ReleaseAuthorisationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/ReleaseAuthorisation',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\ReleaseAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Retrieves the current state and details of a pre-authorisation.
     * @param \Com\Kodypay\Grpc\Preauth\V1\GetPreAuthorisationRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function GetPreAuthorisation(\Com\Kodypay\Grpc\Preauth\V1\GetPreAuthorisationRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/GetPreAuthorisation',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\GetPreAuthorisationResponse', 'decode'],
        $metadata, $options);
    }

    /**
     * Issues a refund against a previously captured authorisation using the capture_id.
     * @param \Com\Kodypay\Grpc\Preauth\V1\RefundCaptureRequest $argument input argument
     * @param array $metadata metadata
     * @param array $options call options
     * @return \Grpc\UnaryCall
     */
    public function RefundCapture(\Com\Kodypay\Grpc\Preauth\V1\RefundCaptureRequest $argument,
      $metadata = [], $options = []) {
        return $this->_simpleRequest('/com.kodypay.grpc.preauth.v1.KodyPreAuthTerminalService/RefundCapture',
        $argument,
        ['\Com\Kodypay\Grpc\Preauth\V1\RefundCaptureResponse', 'decode'],
        $metadata, $options);
    }

}
