package io.github.pcmnac.perilaku.spring;

import io.github.pcmnac.perilaku.BehaviorRegistry;
import io.github.pcmnac.perilaku.annotation.BehaviorOf;
import io.github.pcmnac.perilaku.provider.InstanceProvider;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigurationPackages;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.util.ClassUtils;

/**
 * Creates a {@link BehaviorRegistry} backed by Spring autowiring and fills it with the
 * {@code @BehaviorOf} classes found in the application packages (or in {@code
 * perilaku.base-packages}), plus any {@code BehaviorModule} found through {@code ServiceLoader}.
 */
@AutoConfiguration
@ConditionalOnClass(BehaviorRegistry.class)
@ConditionalOnProperty(prefix = "perilaku", name = "enabled", matchIfMissing = true)
@EnableConfigurationProperties(PerilakuProperties.class)
public class PerilakuAutoConfiguration {

  @Bean
  @ConditionalOnMissingBean(InstanceProvider.class)
  InstanceProvider perilakuInstanceProvider(AutowireCapableBeanFactory beanFactory) {
    return new SpringInstanceProvider(beanFactory);
  }

  @Bean
  @ConditionalOnMissingBean
  BehaviorRegistry behaviorRegistry(
      InstanceProvider provider, PerilakuProperties properties, BeanFactory beanFactory) {
    BehaviorRegistry registry = new BehaviorRegistry(provider);
    registry.registerModules();

    List<String> packages = new ArrayList<>(properties.getBasePackages());
    if (packages.isEmpty() && AutoConfigurationPackages.has(beanFactory)) {
      packages.addAll(AutoConfigurationPackages.get(beanFactory));
    }
    registry.registerAll(scan(packages, ClassUtils.getDefaultClassLoader()));
    return registry;
  }

  private static Class<?>[] scan(List<String> packages, ClassLoader classLoader) {
    ClassPathScanningCandidateComponentProvider scanner =
        new ClassPathScanningCandidateComponentProvider(false);
    scanner.addIncludeFilter(new AnnotationTypeFilter(BehaviorOf.class));
    List<Class<?>> found = new ArrayList<>();
    for (String basePackage : packages) {
      for (BeanDefinition candidate : scanner.findCandidateComponents(basePackage)) {
        try {
          found.add(ClassUtils.forName(candidate.getBeanClassName(), classLoader));
        } catch (ClassNotFoundException | LinkageError e) {
          throw new IllegalStateException(
              "Cannot load behavior class " + candidate.getBeanClassName(), e);
        }
      }
    }
    return found.toArray(Class<?>[]::new);
  }
}
