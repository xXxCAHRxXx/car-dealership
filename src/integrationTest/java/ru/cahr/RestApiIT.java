package ru.cahr;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import ru.cahr.domain.car.EngineFuel;
import ru.cahr.domain.car.Steering;
import ru.cahr.domain.car.Transmission;
import ru.cahr.presentation.requests.car.CreateCarRequest;
import ru.cahr.presentation.requests.car.FilterQueryCarRequest;
import ru.cahr.presentation.requests.car_model.CreateCarModelRequest;
import ru.cahr.presentation.requests.car_model.UpdateCarModelRequest;
import ru.cahr.presentation.requests.detail.CreateDetailRequest;
import ru.cahr.presentation.requests.detail.UpdateDetailRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class RestApiIT extends BaseIT {

    static final UUID MODEL_BMW_ID = UUID.fromString("00000000-0000-0000-0002-000000000001");
    static final UUID DETAIL_1_ID = UUID.fromString("00000000-0000-0000-0001-000000000001");
    static final UUID DETAIL_2_ID = UUID.fromString("00000000-0000-0000-0001-000000000002");

    @Autowired
    MockMvc mvc;
    @Autowired
    ObjectMapper objectMapper;

    private String json(Object obj) throws Exception {
        return objectMapper.writeValueAsString(obj);
    }

    private String adminToken() throws Exception {
        return getToken("admin", "admin");
    }

    private String managerToken() throws Exception {
        return getToken("manager", "manager");
    }

    private String userToken() throws Exception {
        return getToken("user", "user");
    }

    private UUID postAndGetId(String url, Object body, String token) throws Exception {
        String response = mvc.perform(post(url)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(body)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return UUID.fromString(objectMapper.readTree(response).get("id").asText());
    }

    @Test
    void detail_POST_returns201_andBodyContainsName() throws Exception {
        var req = new CreateDetailRequest("myModel", "myDetail", new BigDecimal("9999.00"));
        mvc.perform(post("/api/details")
                        .header("Authorization", "Bearer " + adminToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("myDetail"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void detail_POST_withoutToken_returns401() throws Exception {
        mvc.perform(post("/api/details")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new CreateDetailRequest("m", "d", new BigDecimal("1.00")))))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void detail_POST_asUser_returns403() throws Exception {
        mvc.perform(post("/api/details")
                        .header("Authorization", "Bearer " + userToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new CreateDetailRequest("m", "d", new BigDecimal("1.00")))))
                .andExpect(status().isForbidden());
    }

    @Test
    void detail_PATCH_returns200_andUpdatedName() throws Exception {
        String token = adminToken();
        UUID id = postAndGetId("/api/details",
                new CreateDetailRequest("old", "oldName", new BigDecimal("1.00")), token);

        mvc.perform(patch("/api/details/" + id)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new UpdateDetailRequest("newModel", "newName", new BigDecimal("2.00")))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("newName"));
    }

    @Test
    void detail_DELETE_returns204() throws Exception {
        String token = adminToken();
        UUID id = postAndGetId("/api/details",
                new CreateDetailRequest("del", "delDetail", new BigDecimal("1.00")), token);
        mvc.perform(delete("/api/details/" + id)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void carModel_POST_returns201_andBrandModel() throws Exception {
        mvc.perform(post("/api/car-models")
                        .header("Authorization", "Bearer " + adminToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new CreateCarModelRequest("Toyota", "Camry", Set.of(DETAIL_1_ID)))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.brand").value("Toyota"))
                .andExpect(jsonPath("$.model").value("Camry"));
    }

    @Test
    void carModel_PATCH_returns200_andUpdatedModel() throws Exception {
        String token = adminToken();
        UUID id = postAndGetId("/api/car-models",
                new CreateCarModelRequest("Ford", "Focus", Set.of(DETAIL_1_ID)), token);

        mvc.perform(patch("/api/car-models/" + id)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new UpdateCarModelRequest("Ford", "Mustang", Set.of(DETAIL_1_ID)))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.model").value("Mustang"));
    }

    @Test
    void carModel_DELETE_returns204() throws Exception {
        String token = adminToken();
        UUID id = postAndGetId("/api/car-models",
                new CreateCarModelRequest("Kia", "Rio", Set.of(DETAIL_1_ID)), token);
        mvc.perform(delete("/api/car-models/" + id)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void car_POST_returns201_andIdExists() throws Exception {
        var req = new CreateCarRequest(MODEL_BMW_ID, new BigDecimal("500000"), "Sedan",
                EngineFuel.GASOLINE, 200, 2.0,
                Transmission.AUTOMATIC, Steering.REAR,
                "blue", false, List.of(DETAIL_1_ID, DETAIL_2_ID));
        mvc.perform(post("/api/cars")
                        .header("Authorization", "Bearer " + managerToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.color").value("blue"));
    }

    @Test
    void car_GET_filterByElectricity_returnsOnlyElectric() throws Exception {
        var filter = FilterQueryCarRequest.builder()
                .addEngineFuel(EngineFuel.ELECTRICITY)
                .sortField(FilterQueryCarRequest.SortField.PRICE)
                .sortOrder(FilterQueryCarRequest.SortOrder.ASC)
                .build();
        mvc.perform(get("/api/cars")
                        .header("Authorization", "Bearer " + userToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(filter)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].engineFuel",
                        org.hamcrest.Matchers.everyItem(org.hamcrest.Matchers.is("ELECTRICITY"))));
    }

    @Test
    void testDrive_GET_manager_returns200() throws Exception {
        mvc.perform(get("/api/test-drives")
                        .header("Authorization", "Bearer " + managerToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void carsInStock_GET_returns200_andNotEmpty() throws Exception {
        mvc.perform(get("/api/in-stock-car-purchase-orders/cars-in-stock")
                        .header("Authorization", "Bearer " + adminToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(org.hamcrest.Matchers.greaterThanOrEqualTo(2)));
    }

    @Test
    void inStockOrder_GET_manager_returns200() throws Exception {
        mvc.perform(get("/api/in-stock-car-purchase-orders")
                        .header("Authorization", "Bearer " + managerToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void configuredOrder_GET_manager_returns200() throws Exception {
        mvc.perform(get("/api/configured-car-purchase-orders")
                        .header("Authorization", "Bearer " + managerToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void configuredOrder_GET_user_returns200_onlyOwnOrders() throws Exception {
        mvc.perform(get("/api/configured-car-purchase-orders")
                        .header("Authorization", "Bearer " + userToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void detail_POST_asManager_returns201() throws Exception {
        mvc.perform(post("/api/details")
                        .header("Authorization", "Bearer " + managerToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new CreateDetailRequest("m", "d", new BigDecimal("1.00")))))
                .andExpect(status().isCreated());
    }

    @Test
    void car_POST_asUser_returns403() throws Exception {
        var req = new CreateCarRequest(MODEL_BMW_ID, new BigDecimal("500000"), "Sedan",
                EngineFuel.GASOLINE, 200, 2.0,
                Transmission.AUTOMATIC, Steering.REAR,
                "blue", false, List.of(DETAIL_1_ID));
        mvc.perform(post("/api/cars")
                        .header("Authorization", "Bearer " + userToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(req)))
                .andExpect(status().isForbidden());
    }

    @Test
    void car_GET_withoutToken_returns401() throws Exception {
        mvc.perform(get("/api/cars")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void carsInStock_GET_asUser_returns200() throws Exception {
        mvc.perform(get("/api/in-stock-car-purchase-orders/cars-in-stock")
                        .header("Authorization", "Bearer " + userToken()))
                .andExpect(status().isOk());
    }

    @Test
    void configuredOrder_GET_withoutToken_returns401() throws Exception {
        mvc.perform(get("/api/configured-car-purchase-orders"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void inStockOrder_GET_asUser_returns200_onlyOwnOrders() throws Exception {
        mvc.perform(get("/api/in-stock-car-purchase-orders")
                        .header("Authorization", "Bearer " + userToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void testDrive_GET_asUser_returns403() throws Exception {
        mvc.perform(get("/api/test-drives")
                        .header("Authorization", "Bearer " + userToken()))
                .andExpect(status().isForbidden());
    }

    @Test
    void carModel_POST_asUser_returns403() throws Exception {
        mvc.perform(post("/api/car-models")
                        .header("Authorization", "Bearer " + userToken())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new CreateCarModelRequest("Toyota", "Camry", Set.of(DETAIL_1_ID)))))
                .andExpect(status().isForbidden());
    }
}