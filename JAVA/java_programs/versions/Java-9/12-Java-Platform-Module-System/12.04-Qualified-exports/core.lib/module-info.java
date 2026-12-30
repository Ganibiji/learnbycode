module core.lib {
    // A qualified export names who may use the package
    exports core.lib.spi to core.admin;   // only core.admin may use it
}
