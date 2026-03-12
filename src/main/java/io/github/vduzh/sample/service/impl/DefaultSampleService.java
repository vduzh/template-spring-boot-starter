package io.github.vduzh.sample.service.impl;

import io.github.vduzh.sample.service.SampleService;
import lombok.AllArgsConstructor;

/**
 * Default {@link SampleService} implementation.
 *
 * <p>Formats the greeting as {@code "<greeting>, <name>!"} where the greeting
 * prefix is supplied at construction time from {@link io.github.vduzh.sample.autoconfigure.SampleProperties}.
 *
 * @see SampleService
 */
@AllArgsConstructor
public class DefaultSampleService implements SampleService {
    private final String greeting;

    @Override
    public String greet(String name) {
        return greeting + ", " + name + "!";
    }
}
