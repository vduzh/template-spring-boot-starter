package io.github.vduzh.sample.config;

import io.github.vduzh.sample.autoconfigure.SampleProperties;
import io.github.vduzh.sample.service.impl.DefaultSampleService;
import io.github.vduzh.sample.service.SampleService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Core configuration imported by {@link io.github.vduzh.sample.annotation.EnableSample @EnableSample}.
 *
 * <p>Registers the {@link SampleService} bean backed by
 * {@link DefaultSampleService} with the greeting prefix
 * from {@link SampleProperties}.
 *
 * <p><b>Note:</b> This starter does not use {@code @ComponentScan}. All beans are
 * created explicitly via {@code @Bean} methods to avoid polluting the component scan
 * of the host application.
 *
 * @see io.github.vduzh.sample.annotation.EnableSample
 */
@Configuration
public class SampleConfig {

    /**
     * Creates the {@link SampleService} bean.
     *
     * @param properties configuration properties providing the greeting prefix
     * @return a new {@link DefaultSampleService} instance
     */
    @Bean
    public SampleService sampleService(SampleProperties properties) {
        return new DefaultSampleService(properties.getGreeting());
    }
}
