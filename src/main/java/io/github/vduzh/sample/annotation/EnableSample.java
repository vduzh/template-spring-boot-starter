package io.github.vduzh.sample.annotation;

import io.github.vduzh.sample.config.SampleConfig;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * Enables the Sample starter support.
 *
 * <p>Place this annotation on a {@code @Configuration} class to activate the starter.
 * It imports {@link SampleConfig} which registers the
 * {@link io.github.vduzh.sample.service.SampleService} bean.
 *
 * <pre>
 * &#064;Configuration
 * &#064;EnableSample
 * public class MyAppConfig {
 * }
 * </pre>
 *
 * <p>The auto-configuration ({@link io.github.vduzh.sample.autoconfigure.SampleAutoConfiguration})
 * is conditional on this annotation being present — without it the starter stays inactive.
 *
 * @see SampleConfig
 * @see io.github.vduzh.sample.autoconfigure.SampleAutoConfiguration
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(SampleConfig.class)
public @interface EnableSample {
}
