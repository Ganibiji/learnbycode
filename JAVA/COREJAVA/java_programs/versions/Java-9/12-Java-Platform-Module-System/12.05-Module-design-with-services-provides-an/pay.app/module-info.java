module pay.app {
    requires pay.api;
    requires pay.upi;                 // only so that it is in the module graph
    uses pay.api.PaymentGateway;
}
