package org.example.configserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.cloud.config.server.git.uri=file:///${java.io.tmpdir}/does-not-matter",
        "spring.cloud.config.server.git.clone-on-start=false"
})
class ConfigserverApplicationTests {

    @Test
    void contextLoads() {
    }
}
