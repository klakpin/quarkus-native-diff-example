package org.example;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.SecureRandom;

@QuarkusMain
public class Main implements QuarkusApplication {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private static final SecureRandom random = new SecureRandom();

    @Override
    public int run(String... args) {
        log.info("Random number: {}", random.nextInt());
        return 0;
    }
}