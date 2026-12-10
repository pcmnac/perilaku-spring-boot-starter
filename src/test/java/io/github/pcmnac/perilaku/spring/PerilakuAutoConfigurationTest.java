package io.github.pcmnac.perilaku.spring;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.github.pcmnac.perilaku.BehaviorException;
import io.github.pcmnac.perilaku.BehaviorRegistry;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.ExpressOrder;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.Order;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.Pricing;
import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.TaxTable;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class PerilakuAutoConfigurationTest {

  private static final String FIXTURES = "io.github.pcmnac.perilaku.spring.fixtures";

  @Configuration(proxyBeanMethods = false)
  static class Beans {
    @Bean
    TaxTable taxTable() {
      return new TaxTable();
    }
  }

  @AutoConfigurationPackage(basePackages = FIXTURES)
  @Configuration(proxyBeanMethods = false)
  static class AppPackages {}

  private final ApplicationContextRunner runner =
      new ApplicationContextRunner()
          .withConfiguration(AutoConfigurations.of(PerilakuAutoConfiguration.class))
          .withUserConfiguration(Beans.class);

  @Test
  void scansTheConfiguredPackagesAndBuildsBehaviorsWithSpring() {
    runner
        .withPropertyValues("perilaku.base-packages=" + FIXTURES)
        .run(context -> {
          BehaviorRegistry registry = context.getBean(BehaviorRegistry.class);
          // constructor takes the domain object, @Autowired field gets the bean
          assertThat(registry.get(new Order(1000), Pricing.class).totalCents()).isEqualTo(1100);
          // Spring picks the constructor (TaxTable), the domain object goes in the @Domain field
          assertThat(registry.get(new ExpressOrder(1000), Pricing.class).totalCents())
              .isEqualTo(2600);
        });
  }

  @Test
  void usesTheApplicationPackagesWhenNoneAreConfigured() {
    runner
        .withUserConfiguration(AppPackages.class)
        .run(context ->
            assertThat(
                    context
                        .getBean(BehaviorRegistry.class)
                        .get(new Order(100), Pricing.class)
                        .totalCents())
                .isEqualTo(110));
  }

  @Test
  void withNothingToScanTheRegistryIsEmpty() {
    runner.run(context ->
        assertThatThrownBy(
                () -> context.getBean(BehaviorRegistry.class).get(new Order(1), Pricing.class))
            .isInstanceOf(BehaviorException.class));
  }

  @Test
  void canBeSwitchedOff() {
    runner
        .withPropertyValues("perilaku.enabled=false")
        .run(context -> assertThat(context).doesNotHaveBean(BehaviorRegistry.class));
  }

  @Test
  void backsOffWhenTheApplicationDefinesItsOwnRegistry() {
    BehaviorRegistry own =
        new BehaviorRegistry(type -> type.getDeclaredConstructor().newInstance());
    runner
        .withBean(BehaviorRegistry.class, () -> own)
        .run(context -> assertThat(context.getBean(BehaviorRegistry.class)).isSameAs(own));
  }
}
