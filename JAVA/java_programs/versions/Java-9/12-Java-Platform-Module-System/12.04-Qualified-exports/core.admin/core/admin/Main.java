package core.admin;

import core.lib.spi.Maintenance;

public class Main {
    public static void main(String[] args) {
        // Allowed, because this module is named in the export
        System.out.println(Maintenance.purge());
        Module lib = Maintenance.class.getModule();
        System.out.println(lib.isExported("core.lib.spi", Main.class.getModule()));
        System.out.println(lib.isExported("core.lib.spi"));   // not exported to everyone
    }
}
