package org.example.hexlet;

import io.javalin.Javalin;

public class App1 {

    public static Javalin getApp() {

        // BEGIN (write your solution here)
        var app = Javalin.create(config -> {
            config.bundledPlugins.enableDevLogging();
        });
        return app.get("/welcome", ctx -> ctx.result("Welcome to Hexlet!"));
        // END
    }

    public static void main(String[] args) {
        Javalin app = getApp();
        app.start("0.0.0.0", 8080);
    }
}
