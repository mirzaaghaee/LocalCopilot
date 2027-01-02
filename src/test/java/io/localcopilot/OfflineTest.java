package io.localcopilot;

import com.github.javaparser.StaticJavaParser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OfflineTest {
    @Test
    void localDependencies(@Autowired JdbcTemplate db) throws Exception {
        assertEquals(1, db.queryForObject("select 1", Integer.class));
        assertTrue(StaticJavaParser.parse("class Sample {}").getClassByName("Sample").isPresent());
        Class.forName("com.agentclientprotocol.sdk.agent.transport.StdioAcpAgentTransport");
        Class.forName("org.springframework.security.kerberos.web.authentication.SpnegoAuthenticationProcessingFilter");
    }

    @Test
    void noAccessByDefault(@Autowired MockMvc mvc) throws Exception {
        for (String path : new String[]{"/admin", "/chat", "/actuator/prometheus"}) {
            mvc.perform(get(path)).andExpect(status().isForbidden());
        }
    }
}
