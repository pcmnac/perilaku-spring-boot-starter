package io.github.pcmnac.perilaku.spring;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;

/** Settings under the {@code perilaku} prefix. */
@ConfigurationProperties(prefix = "perilaku")
public class PerilakuProperties {

  /** Whether the auto-configuration is active. */
  private boolean enabled = true;

  /**
   * Packages scanned for {@code @BehaviorOf} classes. When empty, the packages of the application
   * (the ones of {@code @SpringBootApplication}) are scanned.
   */
  private List<String> basePackages = new ArrayList<>();

  public boolean isEnabled() {
    return enabled;
  }

  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
  }

  public List<String> getBasePackages() {
    return List.copyOf(basePackages);
  }

  public void setBasePackages(List<String> basePackages) {
    this.basePackages = new ArrayList<>(basePackages);
  }
}
