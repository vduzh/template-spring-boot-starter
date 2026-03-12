package io.github.vduzh.sample.service;

import lombok.AllArgsConstructor;

/**
 * Greeting service provided by the Sample starter.
 *
 * <p>Formats the greeting as {@code "<greeting>, <name>!"} where the greeting
 * prefix is configured via {@link io.github.vduzh.sample.autoconfigure.SampleProperties}.
 *
 * @see io.github.vduzh.sample.autoconfigure.SampleProperties
 */
@AllArgsConstructor
public class SampleService {
    private final String greeting;

    /**
     * Produces a greeting for the given name.
     *
     * @param name the name to greet
     * @return the formatted greeting string
     */
    public String greet(String name) {
        return greeting + ", " + name + "!";
    }
}
