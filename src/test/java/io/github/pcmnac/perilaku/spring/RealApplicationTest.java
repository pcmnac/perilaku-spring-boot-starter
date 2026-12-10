package io.github.pcmnac.perilaku.spring;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.pcmnac.perilaku.BehaviorRegistry;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.Order;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.Pricing;
import io.github.pcmnac.perilaku.spring.fixtures.SampleApp;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Starts a real Spring Boot application, so the auto-configuration is found through its imports
 * file.
 */
class RealApplicationTest {

  @Test
  void theStarterIsPickedUpByAnApplicationWithoutAnyConfiguration() {
    try (ConfigurableApplicationContext context =
        SpringApplication.run(SampleApp.class, "--spring.main.web-application-type=none")) {
      BehaviorRegistry registry = context.getBean(BehaviorRegistry.class);

      assertThat(registry.get(new Order(1000), Pricing.class).totalCents()).isEqualTo(1100);
    }
  }
}
