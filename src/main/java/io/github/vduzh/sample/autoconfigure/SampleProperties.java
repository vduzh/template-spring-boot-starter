package io.github.vduzh.sample.autoconfigure;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for the Sample starter.
 *
 * <p>All properties are bound under the {@code sample.*} prefix.
 *
 * <pre>
 * sample:
 *   greeting: Hi   # default: "Hello"
 * </pre>
 *
 * @see SampleAutoConfiguration
 */
@ConfigurationProperties(prefix = "sample")
@Data
public class SampleProperties {

    /** Greeting prefix used by {@link io.github.vduzh.sample.service.SampleService}. Defaults to {@code "Hello"}. */
    private String greeting = "Hello";
}
