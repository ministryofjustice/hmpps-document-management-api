package uk.gov.justice.digital.hmpps.hmppsdocumentmanagementapi.integration

import org.junit.jupiter.api.Test
import org.springframework.http.MediaType

class SwaggerDocsTest : IntegrationTestBase() {

  @Test
  fun `OpenAPI docs are accessible without authentication`() {
    webTestClient.get()
      .uri("/v3/api-docs")
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .jsonPath("$.openapi").isNotEmpty
      .jsonPath("$.paths").isNotEmpty
  }

  @Test
  fun `Swagger UI is accessible without authentication`() {
    webTestClient.get()
      .uri("/swagger-ui/index.html")
      .exchange()
      .expectStatus().isOk
      .expectBody(String::class.java)
      .value { org.assertj.core.api.Assertions.assertThat(it).contains("swagger-ui") }
  }

  @Test
  fun `Swagger UI config is accessible and points at the API docs`() {
    webTestClient.get()
      .uri("/v3/api-docs/swagger-config")
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .jsonPath("$.url").isNotEmpty
  }
}
