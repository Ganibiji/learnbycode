package com.demo.app;

import com.demo.greeting.api.Greeter;
// import com.demo.greeting.internal.Templates;   // compile error: package is not visible

public class Main {
    public static void main(String[] args) {
        System.out.println(new Greeter().greet("modules"));

        // Ask the runtime about the modules
        Module me = Main.class.getModule();
        Module lib = Greeter.class.getModule();
        System.out.println("app module:     " + me.getName());
        System.out.println("library module: " + lib.getName());
        System.out.println("api exported:      " + lib.isExported("com.demo.greeting.api", me));
        System.out.println("internal exported: " + lib.isExported("com.demo.greeting.internal", me));
    }
}
