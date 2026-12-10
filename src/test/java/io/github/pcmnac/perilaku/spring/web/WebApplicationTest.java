package io.github.pcmnac.perilaku.spring.web;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * A real servlet application on a random port: a request reaches a controller that uses a behavior.
 */
class WebApplicationTest {

  @Test
  void aControllerAnswersThroughABehaviorBuiltWithSpring() throws Exception {
    try (ConfigurableApplicationContext context =
        SpringApplication.run(WebApp.class, "--server.port=0", "--server.address=127.0.0.1")) {
      String port = context.getEnvironment().getProperty("local.server.port");
      HttpResponse<String> response =
          HttpClient.newHttpClient()
              .send(
                  HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + "/welcome/Ana"))
                      .build(),
                  HttpResponse.BodyHandlers.ofString());

      assertThat(response.statusCode()).isEqualTo(200);
      assertThat(response.body()).isEqualTo("Hello, Ana");
    }
  }
}
