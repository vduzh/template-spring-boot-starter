package io.github.vduzh.sample.autoconfigure;

import io.github.vduzh.sample.annotation.EnableSample;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Spring Boot auto-configuration for the Sample starter.
 *
 * <p>This class is registered via
 * {@code META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports}
 * and activates <b>only</b> when a {@code @Configuration} class annotated with
 * {@link EnableSample @EnableSample} is present in the application context.
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Binds {@link SampleProperties} so that {@code sample.*} properties are available</li>
 * </ul>
 *
 * @see EnableSample
 * @see SampleProperties
 */
@AutoConfiguration
@ConditionalOnBean(annotation = EnableSample.class)
@EnableConfigurationProperties(SampleProperties.class)
public class SampleAutoConfiguration {
}
