package io.github.pcmnac.perilaku.spring.web;

import io.github.pcmnac.perilaku.BehaviorRegistry;
import io.github.pcmnac.perilaku.annotation.Behavior;
import io.github.pcmnac.perilaku.annotation.BehaviorOf;
import io.github.pcmnac.perilaku.annotation.Domain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/** A tiny web application whose controller asks a behavior for the answer. */
@SpringBootConfiguration
@EnableAutoConfiguration
public class WebApp {

  public record Customer(String name) {}

  @Behavior
  public interface Welcome {
    String message();
  }

  public static class Greeter {
    public String greeting() {
      return "Hello";
    }
  }

  @BehaviorOf(Customer.class)
  public static class FriendlyWelcome implements Welcome {
    @Autowired private Greeter greeter;
    @Domain private Customer customer;

    @Override
    public String message() {
      return greeter.greeting() + ", " + customer.name();
    }
  }

  @Bean
  Greeter greeter() {
    return new Greeter();
  }

  @RestController
  static class WelcomeController {
    private final BehaviorRegistry registry;

    WelcomeController(BehaviorRegistry registry) {
      this.registry = registry;
    }

    @GetMapping("/welcome/{name}")
    String welcome(@PathVariable("name") String name) {
      return registry.get(new Customer(name), Welcome.class).message();
    }
  }
}
