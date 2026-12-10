package io.github.pcmnac.perilaku.spring;

import io.github.pcmnac.perilaku.provider.InstanceProvider;
import java.lang.reflect.Constructor;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;

/**
 * Builds behavior instances with Spring: constructor and {@code @Autowired}/{@code @Value}
 * injection of other beans. The instances are not Spring beans (no registration, no destroy
 * callbacks): a behavior is created per call and belongs to its caller.
 */
public class SpringInstanceProvider implements InstanceProvider {

  private final AutowireCapableBeanFactory beanFactory;

  public SpringInstanceProvider(AutowireCapableBeanFactory beanFactory) {
    this.beanFactory = beanFactory;
  }

  @Override
  public Object get(Class<?> type) {
    return beanFactory.createBean(type);
  }

  /**
   * A constructor that takes only the domain object is used when there is one (the rest is then
   * injected into fields); otherwise Spring picks the constructor and the domain object goes into
   * the {@code @Domain} fields.
   */
  @Override
  public Object get(Class<?> type, Object domainObject) throws Exception {
    for (Constructor<?> constructor : type.getConstructors()) {
      if (constructor.getParameterCount() == 1
          && constructor.getParameterTypes()[0].isInstance(domainObject)) {
        Object instance = constructor.newInstance(domainObject);
        beanFactory.autowireBean(instance);
        return instance;
      }
    }
    return get(type);
  }
}
