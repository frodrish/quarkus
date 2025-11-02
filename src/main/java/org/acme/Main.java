package org.acme;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    Important important;

    public static void main(String... args) {
        if (args.length > 0) {
            System.setProperty("quarkus.rest.disable-hello", "true");
            System.setProperty("quarkus.live-reload.enabled","false");
        }
        Quarkus.run(Main.class, args);
        Quarkus.waitForExit();
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println(important.important());
        return 0;
    }
}
