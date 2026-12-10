package io.github.pcmnac.perilaku.spring.fixtures;

import io.github.pcmnac.perilaku.spring.fixtures.Fixtures.TaxTable;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * A minimal application: its package becomes the scan root through
 * {@code @EnableAutoConfiguration}.
 */
@SpringBootConfiguration
@EnableAutoConfiguration
public class SampleApp {
  @Bean
  TaxTable taxTable() {
    return new TaxTable();
  }
}
