package ch.bbw.web;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests für die CORS-Konfiguration {@link WebConfig} (Sprint 6).
 *
 * <p>
 * Simuliert die Preflight-Anfrage (OPTIONS), die der Browser schickt, bevor das
 * Frontend vom Vite-Dev-Server (http://localhost:5173) das Backend aufruft.
 * Der MockMvc wird aus dem echten Spring-Kontext gebaut, damit die
 * {@code WebMvcConfigurer}-Konfiguration wirklich angewendet wird.
 * </p>
 *
 * @author Louis Engel
 * @version 1.0
 */
@SpringBootTest
public class WebConfigTests {

    private static final String FRONTEND_ORIGIN = "http://localhost:5173";

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    /**
     * Baut vor jedem Test einen MockMvc aus dem Spring-Kontext.
     */
    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    /**
     * Eine Preflight-Anfrage vom Vite-Frontend wird erlaubt.
     *
     * @throws Exception wenn MockMvc die Anfrage nicht ausführen kann
     */
    @Test
    @DisplayName("preflight from localhost:5173 is allowed")
    public void testPreflightFromFrontendIsAllowed() throws Exception {
        mockMvc.perform(options("/accounts/S-1000/balance")
                        .header(HttpHeaders.ORIGIN, FRONTEND_ORIGIN)
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, FRONTEND_ORIGIN));
    }

    /**
     * Eine Preflight-Anfrage von einer fremden Herkunft wird abgelehnt.
     *
     * @throws Exception wenn MockMvc die Anfrage nicht ausführen kann
     */
    @Test
    @DisplayName("preflight from an unknown origin is rejected")
    public void testPreflightFromUnknownOriginIsRejected() throws Exception {
        mockMvc.perform(options("/accounts/S-1000/balance")
                        .header(HttpHeaders.ORIGIN, "http://evil.example")
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST"))
                .andExpect(status().isForbidden());
    }
}
