package ru.cahr;

import dasniko.testcontainers.keycloak.KeycloakContainer;
import org.junit.jupiter.api.BeforeAll;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Testcontainers
@SpringBootTest
public abstract class BaseIT {
    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16-alpine");

    @Container
    static final KeycloakContainer keycloak =
            new KeycloakContainer("quay.io/keycloak/keycloak:25.0")
                    .withRealmImportFile("realm-export.json");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.security.oauth2.resourceserver.jwt.issuer-uri",
                () -> keycloak.getAuthServerUrl() + "/realms/car_dealership");
        registry.add("keycloak.server-url", keycloak::getAuthServerUrl);
        registry.add("keycloak.realm", () -> "car_dealership");
        registry.add("keycloak.admin-username", () -> "admin");
        registry.add("keycloak.admin-password", () -> "admin");
    }

    @BeforeAll
    static void setupKeycloakUsers() {
        createTestUser("user", "user", "USER");
        createTestUser("manager", "manager", "MANAGER");
        createTestUser("warehouse", "warehouse", "WAREHOUSE_ADMIN");
        createTestUser("admin", "admin", "ADMIN");
    }

    protected static String getToken(String username, String password) throws Exception {
        String tokenUrl = keycloak.getAuthServerUrl()
                + "/realms/car_dealership/protocol/openid-connect/token";

        String body = "grant_type=password"
                + "&client_id=car-dealership-backend"
                + "&username=" + username
                + "&password=" + password;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(tokenUrl))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        var json = new com.fasterxml.jackson.databind.ObjectMapper()
                .readTree(response.body());

        return json.get("access_token").asText();
    }

    private static void createTestUser(String username, String password, String role) {
        Keycloak adminClient = keycloak.getKeycloakAdminClient();

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(password);
        credential.setTemporary(false);

        UserRepresentation user = new UserRepresentation();
        user.setUsername(username);
        user.setEnabled(true);
        user.setEmailVerified(true);
        user.setEmail(username + "@test.com");
        user.setFirstName(username);
        user.setLastName(username);
        user.setCredentials(List.of(credential));

        var response = adminClient.realm("car_dealership").users().create(user);
        String userId = response.getLocation().getPath().replaceAll(".*/", "");

        var roleRep = adminClient.realm("car_dealership").roles().get(role).toRepresentation();
        adminClient.realm("car_dealership").users().get(userId).roles().realmLevel()
                .add(List.of(roleRep));
    }
}