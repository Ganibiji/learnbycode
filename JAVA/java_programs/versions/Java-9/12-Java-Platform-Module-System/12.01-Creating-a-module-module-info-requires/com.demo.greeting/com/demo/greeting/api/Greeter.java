package com.demo.greeting.api;

import com.demo.greeting.internal.Templates;

public class Greeter {
    public String greet(String name) {
        return Templates.HELLO + name;      // same module: internal is visible
    }
}
