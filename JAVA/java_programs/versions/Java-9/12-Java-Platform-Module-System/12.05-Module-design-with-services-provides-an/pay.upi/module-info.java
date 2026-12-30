module pay.upi {
    requires pay.api;
    provides pay.api.PaymentGateway with pay.upi.UpiGateway;   // implementation stays hidden
}
