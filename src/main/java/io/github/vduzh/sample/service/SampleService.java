package io.github.vduzh.sample.service;

/**
 * Core service interface for generating greetings.
 *
 * <p>Consumers of the starter inject this bean to produce greeting messages.
 * The default implementation is provided by
 * {@link io.github.vduzh.sample.service.impl.DefaultSampleService DefaultSampleService}.
 *
 * @see io.github.vduzh.sample.service.impl.DefaultSampleService
 */
public interface SampleService {

    /**
     * Produces a greeting for the given name.
     *
     * @param name the name to greet
     * @return the formatted greeting string
     */
    String greet(String name);
}
