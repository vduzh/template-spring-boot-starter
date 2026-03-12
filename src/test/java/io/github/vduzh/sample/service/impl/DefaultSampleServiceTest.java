package io.github.vduzh.sample.service.impl;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DefaultSampleServiceTest {

    @Test
    void greetShouldReturnGreetingWithName() {
        // given
        var service = new DefaultSampleService("Hello");

        // when
        var result = service.greet("World");

        // then
        assertThat(result).isEqualTo("Hello, World!");
    }

    @Test
    void greetShouldUseCustomGreeting() {
        // given
        var service = new DefaultSampleService("Hi");

        // when
        var result = service.greet("Alice");

        // then
        assertThat(result).isEqualTo("Hi, Alice!");
    }
}
