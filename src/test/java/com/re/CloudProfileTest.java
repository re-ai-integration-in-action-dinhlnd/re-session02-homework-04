package com.re;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@ActiveProfiles("cloud")
@TestPropertySource(properties = {
    "OPENROUTER_API_KEY=sk-or-v1-mock-test-key"
})
class CloudProfileTest {

    @Test
    void contextLoads() {
    }

}
