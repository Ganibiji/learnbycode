// One package is opened for reflection, the other is only exported
module demo.model {
    exports demo.model.open;
    exports demo.model.closed;
    opens demo.model.open;            // deep reflection allowed for this package only
}
