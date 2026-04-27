package ru.cahr;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;

import static org.assertj.core.api.Assertions.assertThat;

@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class MigrationIT extends BaseIT {
    @Autowired
    DataSource dataSource;

    private boolean tableExists(String tableName) throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            ResultSet rs = conn.getMetaData().getTables(null, "public", tableName, new String[]{"TABLE"});
            return rs.next();
        }
    }

    private long countRows(String tableName) throws Exception {
        try (Connection conn = dataSource.getConnection();
             var stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tableName);
            rs.next();
            return rs.getLong(1);
        }
    }

    private boolean columnExists(String table, String column) throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            ResultSet rs = conn.getMetaData().getColumns(null, "public", table, column);
            return rs.next();
        }
    }

    @Test
    void table_users_exists() throws Exception {
        assertThat(tableExists("users")).isTrue();
    }

    @Test
    void table_details_exists() throws Exception {
        assertThat(tableExists("details")).isTrue();
    }

    @Test
    void table_car_models_exists() throws Exception {
        assertThat(tableExists("car_models")).isTrue();
    }

    @Test
    void table_car_model_compatible_details_exists() throws Exception {
        assertThat(tableExists("car_model_compatible_details")).isTrue();
    }

    @Test
    void table_cars_exists() throws Exception {
        assertThat(tableExists("cars")).isTrue();
    }

    @Test
    void table_car_details_exists() throws Exception {
        assertThat(tableExists("car_details")).isTrue();
    }

    @Test
    void table_cars_in_stock_exists() throws Exception {
        assertThat(tableExists("cars_in_stock")).isTrue();
    }

    @Test
    void table_test_drives_exists() throws Exception {
        assertThat(tableExists("test_drives")).isTrue();
    }

    @Test
    void table_in_stock_car_purchase_orders_exists() throws Exception {
        assertThat(tableExists("in_stock_car_purchase_orders")).isTrue();
    }

    @Test
    void table_configured_car_purchase_orders_exists() throws Exception {
        assertThat(tableExists("configured_car_purchase_orders")).isTrue();
    }

    @Test
    void liquibase_databasechangelog_table_exists() throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            ResultSet rs = conn.getMetaData().getTables(null, null, "databasechangelog", new String[]{"TABLE"});
            assertThat(rs.next()).isTrue();
        }
    }

    @Test
    void seed_users_count_is_0() throws Exception {
        assertThat(countRows("users")).isEqualTo(0);
    }

    @Test
    void seed_details_count_is_7() throws Exception {
        assertThat(countRows("details")).isEqualTo(7);
    }

    @Test
    void seed_car_models_count_is_3() throws Exception {
        assertThat(countRows("car_models")).isEqualTo(3);
    }

    @Test
    void seed_cars_count_is_3() throws Exception {
        assertThat(countRows("cars")).isEqualTo(3);
    }

    @Test
    void seed_cars_in_stock_count_is_2() throws Exception {
        assertThat(countRows("cars_in_stock")).isEqualTo(2);
    }

    @Test
    void users_has_column_keycloak_id() throws Exception {
        assertThat(columnExists("users", "keycloak_id")).isTrue();
    }

    @Test
    void cars_has_column_is_available_on_test_drive() throws Exception {
        assertThat(columnExists("cars", "is_available_on_test_drive")).isTrue();
    }

    @Test
    void cars_has_column_engine_fuel() throws Exception {
        assertThat(columnExists("cars", "engine_fuel")).isTrue();
    }

    @Test
    void orders_in_stock_has_column_state() throws Exception {
        assertThat(columnExists("in_stock_car_purchase_orders", "state")).isTrue();
    }

    @Test
    void orders_configured_has_column_state() throws Exception {
        assertThat(columnExists("configured_car_purchase_orders", "state")).isTrue();
    }
}