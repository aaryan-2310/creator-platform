package com.example.creatorplatform.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@TestPropertySource(properties = "spring.flyway.enabled=false")
class SubscriptionRepositoryTest {

  @Autowired private SubscriptionRepository repository;

  @Test
  void repositoryLoads_andIsEmptyInitially() {
    assertThat(repository.count()).isZero();
  }
}
