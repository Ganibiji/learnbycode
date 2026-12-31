module shop.orders {
    requires transitive shop.money;   // readers of shop.orders also read shop.money
    exports shop.orders;
}
