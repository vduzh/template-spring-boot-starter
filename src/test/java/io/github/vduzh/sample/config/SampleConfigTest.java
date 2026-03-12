package io.github.vduzh.sample.config;

import io.github.vduzh.sample.annotation.EnableSample;
import io.github.vduzh.sample.autoconfigure.SampleAutoConfiguration;
import io.github.vduzh.sample.service.SampleService;
import io.github.vduzh.sample.service.impl.DefaultSampleService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

class SampleConfigTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(SampleAutoConfiguration.class));

    @EnableSample
    @Configuration
    static class EnabledConfig {
    }

    @Test
    void sampleServiceBeanIsCreatedWhenEnabled() {
        // given
        var runner = contextRunner.withUserConfiguration(EnabledConfig.class);

        // when / then
        runner.run(context -> {
            assertThat(context).hasSingleBean(SampleService.class);
            assertThat(context.getBean(SampleService.class)).isInstanceOf(DefaultSampleService.class);
            assertThat(context.getBean(SampleService.class).greet("World")).isEqualTo("Hello, World!");
        });
    }

    @Test
    void sampleServiceUsesCustomGreeting() {
        // given
        var runner = contextRunner
                .withUserConfiguration(EnabledConfig.class)
                .withPropertyValues("sample.greeting=Hi");

        // when / then
        runner.run(context -> assertThat(context.getBean(SampleService.class).greet("World"))
                .isEqualTo("Hi, World!"));
    }

    @Test
    void noSampleServiceWithoutEnableAnnotation() {
        // given
        var runner = contextRunner;

        // when / then
        runner.run(context -> assertThat(context).doesNotHaveBean(SampleService.class));
    }
}
