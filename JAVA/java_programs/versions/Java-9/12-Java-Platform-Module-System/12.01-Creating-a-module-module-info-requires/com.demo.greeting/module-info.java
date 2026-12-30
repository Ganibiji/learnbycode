// The library module exports only its API package
module com.demo.greeting {
    exports com.demo.greeting.api;          // public API
    // com.demo.greeting.internal is NOT exported
}
